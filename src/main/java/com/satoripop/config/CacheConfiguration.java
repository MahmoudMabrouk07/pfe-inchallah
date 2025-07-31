package com.satoripop.config;

import java.time.Duration;
import org.ehcache.config.builders.*;
import org.ehcache.jsr107.Eh107Configuration;
import org.hibernate.cache.jcache.ConfigSettings;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.autoconfigure.cache.JCacheManagerCustomizer;
import org.springframework.boot.autoconfigure.orm.jpa.HibernatePropertiesCustomizer;
import org.springframework.boot.info.BuildProperties;
import org.springframework.boot.info.GitProperties;
import org.springframework.cache.annotation.EnableCaching;
import org.springframework.cache.interceptor.KeyGenerator;
import org.springframework.context.annotation.*;
import tech.jhipster.config.JHipsterProperties;
import tech.jhipster.config.cache.PrefixedKeyGenerator;

@Configuration
@EnableCaching
public class CacheConfiguration {

    private GitProperties gitProperties;
    private BuildProperties buildProperties;
    private final javax.cache.configuration.Configuration<Object, Object> jcacheConfiguration;

    public CacheConfiguration(JHipsterProperties jHipsterProperties) {
        JHipsterProperties.Cache.Ehcache ehcache = jHipsterProperties.getCache().getEhcache();

        jcacheConfiguration = Eh107Configuration.fromEhcacheCacheConfiguration(
            CacheConfigurationBuilder.newCacheConfigurationBuilder(
                Object.class,
                Object.class,
                ResourcePoolsBuilder.heap(ehcache.getMaxEntries())
            )
                .withExpiry(ExpiryPolicyBuilder.timeToLiveExpiration(Duration.ofSeconds(ehcache.getTimeToLiveSeconds())))
                .build()
        );
    }

    @Bean
    public HibernatePropertiesCustomizer hibernatePropertiesCustomizer(javax.cache.CacheManager cacheManager) {
        return hibernateProperties -> hibernateProperties.put(ConfigSettings.CACHE_MANAGER, cacheManager);
    }

    @Bean
    public JCacheManagerCustomizer cacheManagerCustomizer() {
        return cm -> {
            createCache(cm, com.satoripop.repository.UserRepository.USERS_BY_LOGIN_CACHE);
            createCache(cm, com.satoripop.repository.UserRepository.USERS_BY_EMAIL_CACHE);
            createCache(cm, com.satoripop.domain.User.class.getName());
            createCache(cm, com.satoripop.domain.Authority.class.getName());
            createCache(cm, com.satoripop.domain.User.class.getName() + ".authorities");
            createCache(cm, com.satoripop.domain.Organization.class.getName());
            createCache(cm, com.satoripop.domain.Organization.class.getName() + ".customers");
            createCache(cm, com.satoripop.domain.Organization.class.getName() + ".agents");
            createCache(cm, com.satoripop.domain.Organization.class.getName() + ".administrators");
            createCache(cm, com.satoripop.domain.Customer.class.getName());
            createCache(cm, com.satoripop.domain.Customer.class.getName() + ".claimNotifications");
            createCache(cm, com.satoripop.domain.Customer.class.getName() + ".claims");
            createCache(cm, com.satoripop.domain.Agent.class.getName());
            createCache(cm, com.satoripop.domain.Agent.class.getName() + ".claimNotifications");
            createCache(cm, com.satoripop.domain.Agent.class.getName() + ".claims");
            createCache(cm, com.satoripop.domain.Administrator.class.getName());
            createCache(cm, com.satoripop.domain.Administrator.class.getName() + ".claimNotifications");
            createCache(cm, com.satoripop.domain.Administrator.class.getName() + ".claims");
            createCache(cm, com.satoripop.domain.ClaimNotification.class.getName());
            createCache(cm, com.satoripop.domain.ClaimNotification.class.getName() + ".notificationChannelTemplates");
            createCache(cm, com.satoripop.domain.NotificationChannelTemplate.class.getName());
            createCache(cm, com.satoripop.domain.NotificationChannel.class.getName());
            createCache(cm, com.satoripop.domain.NotificationChannel.class.getName() + ".notificationChannelTemplates");
            createCache(cm, com.satoripop.domain.TemplateNotification.class.getName());
            createCache(cm, com.satoripop.domain.TemplateNotification.class.getName() + ".notificationChannels");
            createCache(cm, com.satoripop.domain.TemplateNotification.class.getName() + ".notificationChannelTemplates");
            createCache(cm, com.satoripop.domain.Claim.class.getName());
            createCache(cm, com.satoripop.domain.Claim.class.getName() + ".documents");
            createCache(cm, com.satoripop.domain.Claim.class.getName() + ".claimNotifications");
            createCache(cm, com.satoripop.domain.Claim.class.getName() + ".workflowInstances");
            createCache(cm, com.satoripop.domain.Document.class.getName());
            createCache(cm, com.satoripop.domain.ClaimHistory.class.getName());
            createCache(cm, com.satoripop.domain.WorkflowInstance.class.getName());
            createCache(cm, com.satoripop.domain.WorkflowInstance.class.getName() + ".tasks");
            createCache(cm, com.satoripop.domain.WorkflowInstance.class.getName() + ".gates");
            createCache(cm, com.satoripop.domain.Gate.class.getName());
            createCache(cm, com.satoripop.domain.Task.class.getName());
            createCache(cm, com.satoripop.domain.ModelAI.class.getName());
            createCache(cm, com.satoripop.domain.ModelAI.class.getName() + ".fraudDetections");
            createCache(cm, com.satoripop.domain.ModelAI.class.getName() + ".claims");
            createCache(cm, com.satoripop.domain.FraudDetection.class.getName());
            createCache(cm, com.satoripop.domain.ClaimTemplate.class.getName());
            createCache(cm, com.satoripop.domain.ClaimTemplate.class.getName() + ".fieldTemplates");
            createCache(cm, com.satoripop.domain.FieldTemplate.class.getName());
            // jhipster-needle-ehcache-add-entry
        };
    }

    private void createCache(javax.cache.CacheManager cm, String cacheName) {
        javax.cache.Cache<Object, Object> cache = cm.getCache(cacheName);
        if (cache != null) {
            cache.clear();
        } else {
            cm.createCache(cacheName, jcacheConfiguration);
        }
    }

    @Autowired(required = false)
    public void setGitProperties(GitProperties gitProperties) {
        this.gitProperties = gitProperties;
    }

    @Autowired(required = false)
    public void setBuildProperties(BuildProperties buildProperties) {
        this.buildProperties = buildProperties;
    }

    @Bean
    public KeyGenerator keyGenerator() {
        return new PrefixedKeyGenerator(this.gitProperties, this.buildProperties);
    }
}

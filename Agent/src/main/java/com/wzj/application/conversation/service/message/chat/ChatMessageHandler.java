package com.wzj.application.conversation.service.message.chat;

import com.wzj.application.billing.service.BillingService;
import com.wzj.application.conversation.service.ChatSessionManager;
import com.wzj.application.conversation.service.message.AbstractMessageHandler;
import com.wzj.application.conversation.service.message.builtin.BuiltInToolRegistry;
import com.wzj.domain.conversation.service.MessageDomainService;
import com.wzj.domain.conversation.service.SessionDomainService;
import com.wzj.domain.llm.service.HighAvailabilityDomainService;
import com.wzj.domain.llm.service.LLMDomainService;
import com.wzj.domain.user.service.AccountDomainService;
import com.wzj.domain.user.service.UserSettingsDomainService;
import com.wzj.infrastructure.llm.LLMServiceFactory;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

/** 标准消息处理器 */
@Component(value = "chatMessageHandler")
public class ChatMessageHandler extends AbstractMessageHandler {

    private static final Logger logger = LoggerFactory.getLogger(ChatMessageHandler.class);

    public ChatMessageHandler(LLMServiceFactory llmServiceFactory, MessageDomainService messageDomainService,
            HighAvailabilityDomainService highAvailabilityDomainService, SessionDomainService sessionDomainService,
            UserSettingsDomainService userSettingsDomainService, LLMDomainService llmDomainService,
            BuiltInToolRegistry builtInToolRegistry, BillingService billingService,
            AccountDomainService accountDomainService, ChatSessionManager chatSessionManager) {
        super(llmServiceFactory, messageDomainService, highAvailabilityDomainService, sessionDomainService,
                userSettingsDomainService, llmDomainService, builtInToolRegistry, billingService, accountDomainService,
                chatSessionManager);
    }
}
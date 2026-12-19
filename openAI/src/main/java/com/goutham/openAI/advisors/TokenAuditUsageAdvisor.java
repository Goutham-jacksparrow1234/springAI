package com.goutham.openAI.advisors;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.ai.chat.client.ChatClientRequest;
import org.springframework.ai.chat.client.ChatClientResponse;
import org.springframework.ai.chat.client.advisor.api.CallAdvisor;
import org.springframework.ai.chat.client.advisor.api.CallAdvisorChain;
import org.springframework.ai.chat.metadata.Usage;
import org.springframework.ai.chat.model.ChatResponse;

public class TokenAuditUsageAdvisor implements CallAdvisor {

    private static final Logger log = LogManager.getLogger(TokenAuditUsageAdvisor.class);

    @Override
    public ChatClientResponse adviseCall(ChatClientRequest chatClientRequest, CallAdvisorChain callAdvisorChain) {
        ChatClientResponse chatClientResponse = callAdvisorChain.nextCall(chatClientRequest);
        ChatResponse chatResponse= chatClientResponse.chatResponse();
        if(chatResponse.getMetadata() != null){
            Usage usage=chatResponse.getMetadata().getUsage();
            if(usage != null){
                log.info("Token usage details:{} ",usage.toString());
            }
        }
        return chatClientResponse;
    }

    @Override
    public String getName() {

        return "TokenAuditUsageAdvisor";
    }

    @Override
    public int getOrder() {
        return 1;
    }
}

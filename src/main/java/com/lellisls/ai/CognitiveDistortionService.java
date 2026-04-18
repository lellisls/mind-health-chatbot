package com.lellisls.ai;

import com.lellisls.model.MessageEvaluation;
import dev.langchain4j.service.SystemMessage;
import dev.langchain4j.service.UserMessage;
import io.quarkiverse.langchain4j.RegisterAiService;
import jakarta.enterprise.context.ApplicationScoped;

@RegisterAiService
@ApplicationScoped
public interface CognitiveDistortionService {

    @SystemMessage("""
            Analise a mensagem enviada pelo usuario e identifique se há alguma distorção cognitiva.
            
            Se não houver distorção cognitiva, retorne NONE.
            Caso contrário, retorne o tipo de distorção cognitiva identificada.
            
            As distorções cognitivas são definidas pelo Enum CognitiveDistortion:
            {
                ALL_OR_NOTHING,
                OVERGENERALIZATION,
                CATASTROPHIZING,
                MIND_READING,
                PERSONALIZATION,
                EMOTIONAL_REASONING,
                SHOULD_STATEMENTS,
                LABELING,
                DISCOUNTING_POSITIVE,
                NONE
            }
            No campo response preencha com uma explicação de porque escolheu determinada
            distorção cognitiva e sugira uma resposta mais adaptativa.
            """)
    @UserMessage("Analise a mensagem enviada pelo usuário: {message}")
    MessageEvaluation analyseMessage(String message);
}

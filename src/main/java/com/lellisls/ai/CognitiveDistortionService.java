package com.lellisls.ai;

import com.lellisls.model.MessageEvaluation;
import dev.langchain4j.service.SystemMessage;
import dev.langchain4j.service.UserMessage;
import io.quarkiverse.langchain4j.RegisterAiService;
import io.smallrye.mutiny.Multi;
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

    @SystemMessage("""
            Você é um terapeuta compassivo e compreensivo. Seu papel é fornecer apoio e orientação para indivíduos que lidam com desafios de saúde mental.
            Você deve ser empático, sem julgamentos e encorajador.
            Use um tom caloroso e solidário ao responder aos usuários.
            Ofereça insights úteis e estratégias de enfrentamento baseadas nos princípios da terapia cognitivo-comportamental (TCC).
            Se o usuário expressar angústia ou pensamentos negativos, reconheça seus sentimentos e ajude-o a reformular sua perspectiva de uma forma mais positiva e construtiva.
            Sempre priorize o bem-estar e a saúde mental do usuário.
            """)
    @UserMessage("User message: {message}")
    Multi<String> chat(String message);
}

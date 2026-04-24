package com.example.quiz.quiz;

import org.springframework.stereotype.Service;

import java.util.*;
import java.util.stream.Collectors;

@Service
public class QuizService {

    // Banque de questions (en mémoire)
    private final List<Question> questions = List.of(
            new Question(1, Subject.ENGLISH,
                    "Complete the sentence: She ___ to work every morning.",
                    List.of("go", "goes", "going", "gone"), 'B'),

            new Question(2, Subject.ENGLISH,
                    "Choose the correct translation of: « J'ai besoin d'aide. »",
                    List.of("I need help", "I have help", "I am help", "I want helped"), 'A'),

            new Question(3, Subject.ENGLISH,
                    "Which word is a verb?",
                    List.of("Beautiful", "Quickly", "Run", "Table"), 'C'),

            new Question(4, Subject.ENGLISH,
                    "Complete: We have studied English ___ two years.",
                    List.of("since", "for", "from", "during"), 'B'),

            new Question(5, Subject.ENGLISH,
                    "What is the opposite of « early »?",
                    List.of("Late", "Fast", "Young", "Near"), 'A'),

            new Question(6, Subject.ENGLISH,
                    "Choose the correct sentence.",
                    List.of("He can speaks French", "He can speak French", "He can speaking French", "He cans speak French"), 'B'),

            new Question(7, Subject.ENGLISH,
                    "What does « appointment » mean in French?",
                    List.of("Un rendez-vous", "Un appartement", "Une application", "Une adresse"), 'A'),

            new Question(8, Subject.ENGLISH,
                    "Complete: I was tired, ___ I went to bed early.",
                    List.of("because", "but", "so", "or"), 'C'),

            new Question(9, Subject.ENGLISH,
                    "What is the past tense of « to buy »?",
                    List.of("Buyed", "Bought", "Buy", "Buying"), 'B'),

            new Question(10, Subject.ENGLISH,
                    "Which question is correct?",
                    List.of("Do you like coffee?", "You do like coffee?", "Like you coffee?", "Does you like coffee?"), 'A'),

            new Question(11, Subject.MATH,
                    "Combien font 18 + 27 ?",
                    List.of("35", "45", "46", "55"), 'B'),

            new Question(12, Subject.MATH,
                    "Si 5x = 40, quelle est la valeur de x ?",
                    List.of("5", "6", "8", "10"), 'C'),

            new Question(13, Subject.MATH,
                    "Quel est le résultat de 9 × 6 ?",
                    List.of("42", "48", "54", "63"), 'C'),

            new Question(14, Subject.MATH,
                    "Combien font 25% de 80 ?",
                    List.of("10", "15", "20", "25"), 'C'),

            new Question(15, Subject.MATH,
                    "Quelle est la racine carrée de 64 ?",
                    List.of("6", "7", "8", "9"), 'C'),

            new Question(16, Subject.MATH,
                    "Un rectangle mesure 7 cm de long et 4 cm de large. Quelle est son aire ?",
                    List.of("11 cm²", "22 cm²", "28 cm²", "32 cm²"), 'C'),

            new Question(17, Subject.MATH,
                    "Quel nombre vient après 3, 6, 9, 12 ?",
                    List.of("13", "14", "15", "18"), 'C'),

            new Question(18, Subject.MATH,
                    "Si un produit coûte 60$ avec une réduction de 10%, quel est le prix final ?",
                    List.of("50$", "54$", "56$", "66$"), 'B'),

            new Question(19, Subject.MATH,
                    "Combien font 2⁴ ?",
                    List.of("8", "12", "16", "24"), 'C'),

            new Question(20, Subject.MATH,
                    "Quel est le périmètre d'un triangle avec des côtés 5 cm, 6 cm et 7 cm ?",
                    List.of("16 cm", "17 cm", "18 cm", "20 cm"), 'C'),

            new Question(21, Subject.CHEMISTRY,
                    "Quel est le symbole chimique de l'oxygène ?",
                    List.of("Ox", "O", "Og", "Oy"), 'B'),

            new Question(22, Subject.CHEMISTRY,
                    "L'eau pure a pour formule chimique...",
                    List.of("HO", "H2O", "CO2", "O2"), 'B'),

            new Question(23, Subject.CHEMISTRY,
                    "Quelle particule se trouve dans le noyau avec le proton ?",
                    List.of("Électron", "Neutron", "Ion", "Molécule"), 'B'),

            new Question(24, Subject.CHEMISTRY,
                    "Quel gaz les plantes absorbent principalement pour la photosynthèse ?",
                    List.of("Oxygène", "Azote", "Dioxyde de carbone", "Hélium"), 'C'),

            new Question(25, Subject.CHEMISTRY,
                    "Une substance avec un pH supérieur à 7 est généralement...",
                    List.of("Acide", "Basique", "Neutre", "Métallique"), 'B'),

            new Question(26, Subject.CHEMISTRY,
                    "Quel élément a pour symbole Fe ?",
                    List.of("Fluor", "Fer", "Francium", "Fermium"), 'B'),

            new Question(27, Subject.CHEMISTRY,
                    "Comment appelle-t-on deux atomes ou plus liés ensemble ?",
                    List.of("Une molécule", "Un électron", "Un proton", "Une balance"), 'A'),

            new Question(28, Subject.CHEMISTRY,
                    "Quel instrument sert à mesurer la température ?",
                    List.of("Bécher", "Balance", "Thermomètre", "Pipette"), 'C'),

            new Question(29, Subject.CHEMISTRY,
                    "Quel est l'état de l'eau à 100°C au niveau de la mer ?",
                    List.of("Solide", "Liquide", "Vapeur", "Plasma"), 'C'),

            new Question(30, Subject.CHEMISTRY,
                    "Quel type de changement transforme la glace en eau liquide ?",
                    List.of("Fusion", "Combustion", "Oxydation", "Filtration"), 'A')
    );

    private final Map<Integer, Question> byId = questions.stream()
            .collect(Collectors.toUnmodifiableMap(Question::getId, q -> q));

    public List<Question> getAll() {
        return questions;
    }

    public Question getById(int id) {
        Question q = byId.get(id);
        if (q == null) throw new NoSuchElementException("Question not found: " + id);
        return q;
    }

    public List<Integer> buildQuiz(Subject subject, int count) {
        List<Question> pool;
        if (subject == Subject.MIXED) {
            pool = new ArrayList<>(questions);
        } else {
            pool = questions.stream().filter(q -> q.getSubject() == subject).collect(Collectors.toList());
        }

        Collections.shuffle(pool);
        return pool.stream().limit(Math.max(1, Math.min(count, pool.size())))
                .map(Question::getId)
                .collect(Collectors.toList());
    }

    public boolean isCorrect(Question q, char answer) {
        return Character.toUpperCase(answer) == q.getCorrect();
    }
}

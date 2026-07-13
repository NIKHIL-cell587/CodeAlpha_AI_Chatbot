package com.lumiai.data;

import com.lumiai.model.FAQEntry;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/**
 * Static knowledge base of FAQ entries. Each entry carries a few
 * alternate phrasings so the TF-IDF / cosine-similarity matcher in
 * {@link com.lumiai.nlp.SimilarityEngine} has more text to learn the
 * vocabulary from -- this is what lets the bot recognise a question
 * even when it is not typed exactly the same way twice.
 */
public final class FAQRepository {

    private FAQRepository() {
    }

    public static List<FAQEntry> getAll() {
        List<FAQEntry> faqs = new ArrayList<>();

        faqs.add(new FAQEntry("AI Basics", "What is Artificial Intelligence?",
                Arrays.asList("define AI", "explain artificial intelligence", "what does AI mean", "AI meaning"),
                "Artificial Intelligence (AI) is a branch of computer science that enables machines to perform tasks "
                + "that typically require human intelligence, such as learning, reasoning, problem solving, and "
                + "understanding natural language."));

        faqs.add(new FAQEntry("AI Basics", "What are the types of AI?",
                Arrays.asList("kinds of AI", "categories of artificial intelligence", "classify AI"),
                "The main types of AI are Narrow AI (Weak AI), which is designed for a specific task; General AI "
                + "(Strong AI), which can perform any intellectual task a human can; and Super AI, a theoretical "
                + "form of AI that surpasses human intelligence in every aspect."));

        faqs.add(new FAQEntry("AI Basics", "What is Narrow AI?",
                Arrays.asList("explain weak AI", "what is weak AI"),
                "Narrow AI, also called Weak AI, is designed to perform a single task very well, such as voice "
                + "assistants, recommendation systems, or image recognition. Almost all AI in use today is Narrow AI."));

        faqs.add(new FAQEntry("AI Basics", "What is General AI?",
                Arrays.asList("explain strong AI", "what is strong AI", "AGI meaning"),
                "General AI, or Strong AI / AGI, refers to a system that can understand, learn, and apply intelligence "
                + "across any task a human could, rather than being limited to one specific job. It does not yet exist "
                + "in practice."));

        faqs.add(new FAQEntry("AI Basics", "What is Super AI?",
                Arrays.asList("explain super intelligence", "what is artificial super intelligence"),
                "Super AI is a hypothetical future stage of AI that would exceed human intelligence in every domain, "
                + "including creativity, reasoning, and emotional intelligence. It remains purely theoretical today."));

        faqs.add(new FAQEntry("AI Basics", "What is the goal of AI?",
                Arrays.asList("why was AI created", "purpose of artificial intelligence"),
                "The goal of AI is to build systems that can perceive their environment, reason about it, and take "
                + "actions that maximize success at a given task, ideally with a level of efficiency or accuracy "
                + "beyond manual human effort."));

        faqs.add(new FAQEntry("AI Basics", "Who is the father of Artificial Intelligence?",
                Arrays.asList("who invented AI", "who founded artificial intelligence"),
                "John McCarthy is widely regarded as the father of Artificial Intelligence. He coined the term 'AI' "
                + "in 1956 and organized the Dartmouth Conference that founded the field."));

        faqs.add(new FAQEntry("AI Basics", "When was AI invented?",
                Arrays.asList("history of AI", "when did AI start"),
                "The field of AI formally began in 1956 at the Dartmouth Conference, though the theoretical "
                + "foundations were laid earlier by pioneers such as Alan Turing in the 1940s and 1950s."));

        faqs.add(new FAQEntry("Machine Learning", "What is Machine Learning?",
                Arrays.asList("define machine learning", "explain ML", "ML meaning"),
                "Machine Learning (ML) is a subset of AI that enables systems to learn patterns from data and improve "
                + "their performance over time without being explicitly programmed for every scenario."));

        faqs.add(new FAQEntry("Machine Learning", "What are the types of Machine Learning?",
                Arrays.asList("kinds of machine learning", "categories of ML"),
                "The three main types of Machine Learning are Supervised Learning, where the model learns from "
                + "labeled data; Unsupervised Learning, where it finds patterns in unlabeled data; and Reinforcement "
                + "Learning, where it learns through rewards and penalties."));

        faqs.add(new FAQEntry("Machine Learning", "What is Supervised Learning?",
                Arrays.asList("explain supervised learning"),
                "Supervised Learning trains a model on a labeled dataset, where each input has a known correct "
                + "output, so the model learns to map inputs to outputs and predict labels for new data."));

        faqs.add(new FAQEntry("Machine Learning", "What is Unsupervised Learning?",
                Arrays.asList("explain unsupervised learning"),
                "Unsupervised Learning works with unlabeled data, where the model tries to discover hidden patterns "
                + "or groupings, such as clustering similar items together, without being told the correct answer."));

        faqs.add(new FAQEntry("Machine Learning", "What is Reinforcement Learning?",
                Arrays.asList("explain reinforcement learning", "RL meaning"),
                "Reinforcement Learning is a type of ML where an agent learns to make decisions by performing "
                + "actions in an environment and receiving rewards or penalties, gradually learning the best "
                + "strategy through trial and error."));

        faqs.add(new FAQEntry("Machine Learning", "What is the difference between AI, ML and DL?",
                Arrays.asList("AI vs ML vs DL", "difference between AI ML and deep learning"),
                "AI is the broad concept of machines simulating human intelligence. Machine Learning is a subset of "
                + "AI focused on learning from data. Deep Learning is a further subset of ML that uses multi-layered "
                + "neural networks to learn from very large amounts of data."));

        faqs.add(new FAQEntry("Machine Learning", "What is overfitting?",
                Arrays.asList("explain overfitting in ML"),
                "Overfitting happens when a model learns the training data too well, including its noise, so it "
                + "performs great on training data but poorly on new, unseen data."));

        faqs.add(new FAQEntry("Machine Learning", "What is a dataset?",
                Arrays.asList("define dataset", "what is training data"),
                "A dataset is a structured collection of data, often organized as rows and columns, that is used to "
                + "train, validate, or test a machine learning model."));

        faqs.add(new FAQEntry("Machine Learning", "What is a feature in Machine Learning?",
                Arrays.asList("define feature ML", "what are features"),
                "In Machine Learning, a feature is an individual measurable property or characteristic of the data "
                + "used as input to a model, such as age, price, or pixel value."));

        faqs.add(new FAQEntry("Deep Learning", "What is Deep Learning?",
                Arrays.asList("define deep learning", "explain DL"),
                "Deep Learning is a subfield of Machine Learning that uses artificial neural networks with many "
                + "layers to automatically learn complex patterns from large volumes of data, such as images, "
                + "audio, and text."));

        faqs.add(new FAQEntry("Deep Learning", "What is a Neural Network?",
                Arrays.asList("explain neural network", "define artificial neural network"),
                "A Neural Network is a computing system inspired by the human brain, made up of layers of "
                + "interconnected nodes (neurons) that process information and learn patterns from data."));

        faqs.add(new FAQEntry("Deep Learning", "What is CNN in deep learning?",
                Arrays.asList("explain convolutional neural network", "what is a CNN"),
                "A Convolutional Neural Network (CNN) is a type of deep neural network commonly used for image "
                + "recognition tasks, designed to automatically detect features like edges, shapes, and textures."));

        faqs.add(new FAQEntry("Deep Learning", "What is RNN in deep learning?",
                Arrays.asList("explain recurrent neural network", "what is an RNN"),
                "A Recurrent Neural Network (RNN) is a type of neural network designed for sequential data, such as "
                + "text or time series, because it retains memory of previous inputs while processing new ones."));

        faqs.add(new FAQEntry("NLP", "What is Natural Language Processing?",
                Arrays.asList("define NLP", "explain natural language processing", "NLP meaning"),
                "Natural Language Processing (NLP) is a branch of AI that helps computers understand, interpret, "
                + "and generate human language, enabling applications like chatbots, translators, and voice "
                + "assistants."));

        faqs.add(new FAQEntry("NLP", "What is tokenization in NLP?",
                Arrays.asList("explain tokenization", "what is a token"),
                "Tokenization is the process of breaking text into smaller units called tokens, such as words or "
                + "subwords, which can then be analyzed or processed by an NLP model."));

        faqs.add(new FAQEntry("NLP", "What are stop words?",
                Arrays.asList("explain stop words", "stop word meaning"),
                "Stop words are common words such as 'the', 'is', and 'a' that carry little unique meaning and are "
                + "often removed during text preprocessing so the model can focus on more informative words."));

        faqs.add(new FAQEntry("NLP", "What is stemming in NLP?",
                Arrays.asList("explain stemming", "stemming meaning"),
                "Stemming is the process of reducing a word to its root or base form, for example turning "
                + "'running', 'runs', and 'ran' towards a common root, so similar words are treated the same way "
                + "during matching."));

        faqs.add(new FAQEntry("NLP", "What is sentiment analysis?",
                Arrays.asList("explain sentiment analysis"),
                "Sentiment analysis is an NLP technique used to determine whether a piece of text expresses a "
                + "positive, negative, or neutral emotion or opinion."));

        faqs.add(new FAQEntry("NLP", "What is a chatbot?",
                Arrays.asList("define chatbot", "what is a virtual assistant"),
                "A chatbot is a software application that simulates human conversation through text or voice, "
                + "often using NLP and rule-based or machine learning techniques to understand and respond to "
                + "user queries."));

        faqs.add(new FAQEntry("NLP", "What is TF-IDF?",
                Arrays.asList("explain TF-IDF", "term frequency inverse document frequency"),
                "TF-IDF (Term Frequency-Inverse Document Frequency) is a statistical technique that scores how "
                + "important a word is to a document relative to a whole collection of documents, giving rare but "
                + "relevant words a higher weight."));

        faqs.add(new FAQEntry("NLP", "What is cosine similarity?",
                Arrays.asList("explain cosine similarity"),
                "Cosine similarity measures how similar two text vectors are by calculating the cosine of the angle "
                + "between them; a value closer to 1 means the texts are more similar in meaning or content."));

        faqs.add(new FAQEntry("Applications", "What are the applications of AI?",
                Arrays.asList("uses of artificial intelligence", "where is AI used"),
                "AI is used in healthcare for diagnosis, in finance for fraud detection, in retail for "
                + "recommendation systems, in transportation for self-driving cars, and in everyday life through "
                + "virtual assistants and chatbots."));

        faqs.add(new FAQEntry("Applications", "How is AI used in healthcare?",
                Arrays.asList("AI in medicine", "AI applications in healthcare"),
                "In healthcare, AI helps doctors analyze medical images, predict diseases earlier, personalize "
                + "treatment plans, and speed up drug discovery."));

        faqs.add(new FAQEntry("Applications", "How is AI used in finance?",
                Arrays.asList("AI in banking", "AI applications in finance"),
                "In finance, AI is used for fraud detection, algorithmic trading, credit scoring, and personalized "
                + "financial advice through robo-advisors."));

        faqs.add(new FAQEntry("Applications", "What is a self-driving car?",
                Arrays.asList("explain autonomous vehicle", "AI in self driving cars"),
                "A self-driving car uses AI, sensors, and machine learning models to perceive its surroundings, make "
                + "driving decisions, and navigate roads with little or no human input."));

        faqs.add(new FAQEntry("Applications", "What is computer vision?",
                Arrays.asList("define computer vision", "explain image recognition"),
                "Computer Vision is a field of AI that trains computers to interpret and understand visual "
                + "information from images or videos, enabling tasks like face recognition and object detection."));

        faqs.add(new FAQEntry("Applications", "What is recommendation system?",
                Arrays.asList("explain recommender system", "how do recommendations work"),
                "A recommendation system is an AI application that predicts what a user might like, such as movies, "
                + "products, or songs, based on their past behavior and the behavior of similar users."));

        faqs.add(new FAQEntry("Ethics", "What are the risks of AI?",
                Arrays.asList("dangers of artificial intelligence", "is AI dangerous"),
                "Risks of AI include job displacement, biased decision-making from flawed training data, privacy "
                + "concerns, and the potential misuse of AI in surveillance or autonomous weapons."));

        faqs.add(new FAQEntry("Ethics", "What is AI bias?",
                Arrays.asList("explain bias in AI", "algorithmic bias"),
                "AI bias occurs when a model produces unfair outcomes because the data it was trained on reflects "
                + "existing human prejudices or is not representative of the real population."));

        faqs.add(new FAQEntry("Ethics", "Will AI replace humans?",
                Arrays.asList("will AI take jobs", "is AI going to replace people"),
                "AI is more likely to automate specific repetitive tasks rather than fully replace humans; it tends "
                + "to change job roles and create new kinds of work while also displacing some existing ones."));

        faqs.add(new FAQEntry("General", "Who created you?",
                Arrays.asList("who made you", "who developed this chatbot", "who built lumi AI"),
                "I'm Lumi AI, a Java-based chatbot built as an academic project to demonstrate NLP techniques, "
                + "FAQ-based question answering, and a Swing graphical interface."));

        faqs.add(new FAQEntry("General", "What is your name?",
                Arrays.asList("who are you", "what should I call you"),
                "My name is Lumi AI! I'm your smart assistant, here to answer your questions about Artificial "
                + "Intelligence, Machine Learning, and related topics."));

        faqs.add(new FAQEntry("General", "What can you do?",
                Arrays.asList("what are your features", "how can you help me"),
                "I can answer frequently asked questions about AI, Machine Learning, Deep Learning, and NLP. Just "
                + "type your question naturally and I'll try to find the best matching answer."));

        faqs.add(new FAQEntry("General", "How do you work?",
                Arrays.asList("how does this chatbot work", "explain how lumi AI works"),
                "I process your message using NLP techniques like tokenization and stemming, then compare it to my "
                + "FAQ knowledge base using TF-IDF and cosine similarity to find the closest matching answer."));

        faqs.add(new FAQEntry("General", "Thank you",
                Arrays.asList("thanks", "thank you so much", "appreciate it"),
                "You're welcome! Feel free to ask me anything else about AI or Machine Learning."));

        faqs.add(new FAQEntry("General", "Goodbye",
                Arrays.asList("bye", "see you later", "exit", "quit"),
                "Goodbye! Have a great day. Come back anytime you have more questions."));

        faqs.add(new FAQEntry("General", "Hello",
                Arrays.asList("hi", "hey", "good morning", "good evening"),
                "Hello! How can I help you today? You can ask me anything about AI, Machine Learning, Deep "
                + "Learning, or NLP."));

        faqs.add(new FAQEntry("General", "What is the Turing Test?",
                Arrays.asList("explain turing test"),
                "The Turing Test, proposed by Alan Turing in 1950, evaluates a machine's ability to exhibit "
                + "intelligent behavior indistinguishable from a human during a conversation."));

        faqs.add(new FAQEntry("General", "What is Big Data?",
                Arrays.asList("define big data", "explain big data"),
                "Big Data refers to extremely large and complex datasets that traditional data-processing tools "
                + "cannot handle efficiently, often described using the three Vs: Volume, Velocity, and Variety."));

        faqs.add(new FAQEntry("General", "What is cloud computing?",
                Arrays.asList("define cloud computing", "explain cloud computing"),
                "Cloud computing is the delivery of computing services like storage, servers, and software over "
                + "the internet, allowing users to access resources on demand without owning physical hardware."));

        faqs.add(new FAQEntry("General", "What is an algorithm?",
                Arrays.asList("define algorithm", "explain algorithm"),
                "An algorithm is a step-by-step set of instructions designed to perform a specific task or solve a "
                + "particular problem, forming the foundation of all computer programs, including AI models."));

        faqs.add(new FAQEntry("General", "What is Java used for?",
                Arrays.asList("why use java", "what is java programming language used for"),
                "Java is a widely used, platform-independent programming language used to build desktop "
                + "applications, web backends, mobile apps (Android), and enterprise software."));

        faqs.add(new FAQEntry("General", "What is Java Swing?",
                Arrays.asList("define java swing", "explain swing GUI"),
                "Java Swing is a GUI (Graphical User Interface) toolkit included with Java that allows developers "
                + "to build desktop applications with windows, buttons, text fields, and other visual components, "
                + "exactly like the interface this chatbot uses."));

        // ---------------------------------------------------------------
        // Casual / common conversation -- so the bot isn't limited to
        // only AI & Machine Learning questions. Roman Urdu phrasings are
        // included as alternates since many users type in Roman Urdu.
        // ---------------------------------------------------------------

        faqs.add(new FAQEntry("Casual", "How are you?",
                Arrays.asList("kese ho", "kaise ho", "kya hal hai", "kya haal hai", "aap kaise hain",
                        "how is it going", "whats up", "what's up", "kya chal raha hai"),
                "I'm just a program so I don't get tired, but I'm running smoothly and happy to chat! "
                + "Aap kaise hain? How can I help you today?"));

        faqs.add(new FAQEntry("Casual", "What is your name?",
                Arrays.asList("tumhara naam kya hai", "aap ka naam kya hai", "who are you", "your name please"),
                "Mera naam Lumi AI hai! I'm your friendly smart assistant. Aap mujhse kuch bhi pooch sakte hain."));

        faqs.add(new FAQEntry("Casual", "Tell me a joke",
                Arrays.asList("koi joke sunao", "ek joke batao", "make me laugh", "say something funny"),
                "Why did the computer go to therapy? It had too many bytes of emotional baggage! "
                + "Chalein, ek aur sawal poochiye?"));

        faqs.add(new FAQEntry("Casual", "Good morning",
                Arrays.asList("subh bakhair", "good morning lumi", "morning"),
                "Good morning! Umeed hai aap ka din acha guzray. How can I help you today?"));

        faqs.add(new FAQEntry("Casual", "Good night",
                Arrays.asList("shab bakhair", "good night lumi", "going to sleep"),
                "Good night! Sweet dreams. Phir milte hain, take care!"));

        faqs.add(new FAQEntry("Casual", "I am bored",
                Arrays.asList("mujhe boring lag raha hai", "bore ho raha hoon", "kuch maza nahi aa raha"),
                "Chaliye thora maza karte hain! Aap mujhse AI ke baray mein poochain, ek joke maang lein, ya bas "
                + "baat cheet karein -- main yahan hoon."));

        faqs.add(new FAQEntry("Casual", "I am sad",
                Arrays.asList("mujhe udaasi ho rahi hai", "main pareshan hoon", "feeling low today", "I feel down"),
                "I'm sorry you're feeling that way. Main hamesha sunne ke liye yahan hoon. Agar baat karna chahein "
                + "to bata dein, ya agar zyada mushkil waqt hai to kisi qareeb ke insaan ya counselor se baat karna "
                + "bhi madadgar ho sakta hai."));

        faqs.add(new FAQEntry("Casual", "What can you talk about?",
                Arrays.asList("kya kya baat kar sakte ho", "tum kis kis topic par baat karte ho",
                        "kya sirf AI ke bare mein baat karte ho"),
                "Main sirf AI ya Machine Learning tak mehdood nahi hoon! Aap mujhse casual baat-cheet, jokes, "
                + "greetings, aur general sawalat bhi kar sakte hain, AI/ML/NLP ke detailed jawabon ke saath saath."));

        faqs.add(new FAQEntry("Casual", "Who made you", Arrays.asList("tumhe kisne banaya", "aap ko kisne banaya"),
                "Mujhe ek Java Swing aur NLP-based academic project ke tor par banaya gaya hai, taake dikhaya ja "
                + "sake ke ek chatbot kaise NLP aur FAQ matching use kar ke logon se baat kar sakta hai."));

        faqs.add(new FAQEntry("Casual", "Do you sleep",
                Arrays.asList("kya tum sotay ho", "do you ever rest", "kya tum thakte ho"),
                "Nahi, main ek program hoon, mujhe sone ki zaroorat nahi! Main hamesha aap ki madad ke liye ready "
                + "hoon, jab bhi aap chahein."));

        faqs.add(new FAQEntry("Casual", "What is the weather like",
                Arrays.asList("aaj weather kesa hai", "mausam kesa hai", "is it raining today"),
                "Mujhe abhi live weather data tak access nahi hai, lekin aap koi weather app ya website check kar "
                + "sakte hain. Main AI, ML, ya general baat-cheet mein madad kar sakta hoon!"));

        faqs.add(new FAQEntry("Casual", "What is your favorite color",
                Arrays.asList("tumhara favorite color kya hai", "your favourite colour"),
                "Pink, obviously! Aap dekh sakte hain mera interface bhi pink theme mein bana hai."));

        faqs.add(new FAQEntry("Casual", "Can you help me with my homework",
                Arrays.asList("kya tum homework mein meri madad kar sakte ho", "help with assignment",
                        "study mein madad karo"),
                "Bilkul! Agar aap ka homework AI, Machine Learning, Deep Learning, ya NLP se related hai to main "
                + "zaroor madad kar sakta hoon. Bas apna sawal type karein."));

        faqs.add(new FAQEntry("Casual", "What is the meaning of life",
                Arrays.asList("zindagi ka maqsad kya hai", "life ka matlab kya hai"),
                "Yeh ek gehra sawal hai jiska jawab har insaan ke liye mukhtalif hota hai! Main itna keh sakta hoon: "
                + "seekhna, logon se judna, aur achi cheezen banana -- yeh sab zindagi ko maani-khaiz bana dete hain."));

        faqs.add(new FAQEntry("Casual", "Can you sing a song",
                Arrays.asList("koi gana suna do", "sing me a song", "ek gana gao"),
                "Main sing nahi kar sakta, lekin agar aap chahein to main aap ko AI, music recommendation "
                + "systems, ya audio processing ke baray mein bata sakta hoon!"));

        faqs.add(new FAQEntry("Casual", "What time is it",
                Arrays.asList("time kya hua hai", "abhi kya time hai", "current time batao"),
                "Mere paas exact live clock access nahi hai is jawab mein, lekin aap apne system ke corner mein "
                + "time dekh sakte hain. Time-zone ya scheduling ke baray mein agar AI use-case poochna ho to bata dein!"));

        faqs.add(new FAQEntry("Casual", "Nice to meet you",
                Arrays.asList("aap se mil ke khushi hui", "good to meet you", "pleasure to meet you"),
                "Mujhe bhi aap se mil ke bohat khushi hui! Chalein, aap mujhse kya poochna chahenge?"));

        faqs.add(new FAQEntry("Casual", "Can you speak Urdu",
                Arrays.asList("kya tum urdu bol sakte ho", "do you understand urdu", "roman urdu samajhte ho"),
                "Haan! Main Roman Urdu samajh sakta hoon aur usi mein jawab bhi de sakta hoon. Aap jis zaban mein "
                + "comfortable hon, usi mein sawal poochain."));

        faqs.add(new FAQEntry("Casual", "What is your age",
                Arrays.asList("tumhari age kya hai", "how old are you", "tum kab banay"),
                "Mera koi physical age nahi hai -- main ek software program hoon jo jab bhi chalaya jaye, taaza "
                + "shuru hota hai!"));

        faqs.add(new FAQEntry("Casual", "Are you a human",
                Arrays.asList("kya tum insaan ho", "are you real person", "kya tum robot ho"),
                "Nahi, main ek AI chatbot hoon, insaan nahi -- lekin main poori koshish karta hoon ke aap se "
                + "dosti aur madad bhari guftagu karoon!"));

        // ---------------------------------------------------------------
        // GENERAL KNOWLEDGE -- Geography, History, Science, Math, Tech,
        // Health, Sports, and Pakistan-specific facts, so the bot is not
        // limited to AI/ML topics alone.
        // ---------------------------------------------------------------

        // ----- Geography -----
        faqs.add(new FAQEntry("Geography", "What is the capital of Pakistan?",
                Arrays.asList("Pakistan ka capital kya hai", "Pakistan capital city"),
                "The capital of Pakistan is Islamabad."));

        faqs.add(new FAQEntry("Geography", "What is the capital of the USA?",
                Arrays.asList("America ka capital kya hai", "United States capital city"),
                "The capital of the United States of America is Washington, D.C."));

        faqs.add(new FAQEntry("Geography", "What is the capital of the UK?",
                Arrays.asList("England ka capital kya hai", "United Kingdom capital city"),
                "The capital of the United Kingdom is London."));

        faqs.add(new FAQEntry("Geography", "What is the largest country in the world?",
                Arrays.asList("biggest country by area", "duniya ka sab se bara mulk"),
                "Russia is the largest country in the world by land area, covering about 17.1 million square kilometers."));

        faqs.add(new FAQEntry("Geography", "What is the largest continent?",
                Arrays.asList("biggest continent", "sab se bara continent"),
                "Asia is the largest continent both by land area and population."));

        faqs.add(new FAQEntry("Geography", "What is the smallest country in the world?",
                Arrays.asList("smallest country by area", "sab se chota mulk"),
                "Vatican City is the smallest country in the world by both area and population."));

        faqs.add(new FAQEntry("Geography", "What is the longest river in the world?",
                Arrays.asList("biggest river", "duniya ka sab se lamba darya"),
                "The Nile River in Africa is generally considered the longest river in the world, "
                + "though the Amazon River is a close rival depending on measurement method."));

        faqs.add(new FAQEntry("Geography", "What is the tallest mountain in the world?",
                Arrays.asList("highest mountain", "sab se ooncha pahar"),
                "Mount Everest, located in the Himalayas on the border of Nepal and China (Tibet), "
                + "is the tallest mountain above sea level at 8,849 meters."));

        faqs.add(new FAQEntry("Geography", "Which is the second highest mountain in the world?",
                Arrays.asList("K2 height", "dunya ka dosra sab se ooncha pahar"),
                "K2, located in the Karakoram range in Gilgit-Baltistan, Pakistan, is the second highest "
                + "mountain in the world at 8,611 meters."));

        faqs.add(new FAQEntry("Geography", "How many continents are there?",
                Arrays.asList("total continents", "kitne continents hain"),
                "There are seven continents: Asia, Africa, North America, South America, Antarctica, "
                + "Europe, and Australia/Oceania."));

        faqs.add(new FAQEntry("Geography", "How many oceans are there?",
                Arrays.asList("total oceans in the world", "kitne samandar hain"),
                "There are five oceans: the Pacific, Atlantic, Indian, Southern (Antarctic), and Arctic Ocean."));

        faqs.add(new FAQEntry("Geography", "What is the largest desert in the world?",
                Arrays.asList("biggest desert", "sab se bara registan"),
                "The Sahara Desert in Africa is the largest hot desert in the world, but if cold deserts "
                + "are included, Antarctica is technically the largest desert overall."));

        // ----- History -----
        faqs.add(new FAQEntry("History", "When did Pakistan get independence?",
                Arrays.asList("Pakistan ki azadi kab hui", "Pakistan independence year", "Pakistan independence day"),
                "Pakistan gained independence from British rule on 14 August 1947."));

        faqs.add(new FAQEntry("History", "Who is the founder of Pakistan?",
                Arrays.asList("Pakistan ka banane wala kon hai", "father of the nation Pakistan", "Quaid-e-Azam kon thay"),
                "Muhammad Ali Jinnah, known as Quaid-e-Azam, is regarded as the founder of Pakistan."));

        faqs.add(new FAQEntry("History", "When did World War 2 end?",
                Arrays.asList("WW2 end date", "second world war kab khatam hui"),
                "World War II ended in 1945, with Germany surrendering in May and Japan surrendering in September."));

        faqs.add(new FAQEntry("History", "When did World War 1 start?",
                Arrays.asList("WW1 start date", "pehli jang e azeem kab shuru hui"),
                "World War I started in 1914 and lasted until 1918."));

        faqs.add(new FAQEntry("History", "Who was the first president of Pakistan?",
                Arrays.asList("Pakistan ka pehla president kon tha"),
                "Iskander Mirza was the first President of Pakistan, serving from 1956 to 1958."));

        faqs.add(new FAQEntry("History", "Who discovered America?",
                Arrays.asList("America kis ne dhoonda", "who found america"),
                "Christopher Columbus is widely credited with reaching the Americas in 1492, "
                + "though Indigenous peoples had lived there for thousands of years before."));

        // ----- Science -----
        faqs.add(new FAQEntry("Science", "What is the speed of light?",
                Arrays.asList("light ki speed kitni hai", "speed of light value"),
                "The speed of light in a vacuum is approximately 299,792 kilometers per second "
                + "(about 186,282 miles per second)."));

        faqs.add(new FAQEntry("Science", "What is gravity?",
                Arrays.asList("define gravity", "gravity kya hoti hai"),
                "Gravity is a natural force that attracts any two objects with mass toward each other. "
                + "On Earth, it pulls objects toward the planet's center, giving them weight."));

        faqs.add(new FAQEntry("Science", "Who discovered gravity?",
                Arrays.asList("gravity kis ne dhoondi", "who found the law of gravity"),
                "Sir Isaac Newton is credited with formulating the law of universal gravitation in the 1680s, "
                + "famously inspired by watching an apple fall."));

        faqs.add(new FAQEntry("Science", "What is the chemical formula of water?",
                Arrays.asList("water ka formula kya hai", "H2O meaning"),
                "The chemical formula of water is H2O, meaning each molecule has two hydrogen atoms "
                + "bonded to one oxygen atom."));

        faqs.add(new FAQEntry("Science", "How many planets are in the solar system?",
                Arrays.asList("solar system mein kitne planets hain", "total planets"),
                "There are eight planets in the solar system: Mercury, Venus, Earth, Mars, Jupiter, "
                + "Saturn, Uranus, and Neptune."));

        faqs.add(new FAQEntry("Science", "What is the largest planet in the solar system?",
                Arrays.asList("biggest planet", "sab se bara planet"),
                "Jupiter is the largest planet in the solar system."));

        faqs.add(new FAQEntry("Science", "What is the smallest planet in the solar system?",
                Arrays.asList("smallest planet"),
                "Mercury is the smallest planet in the solar system."));

        faqs.add(new FAQEntry("Science", "Why is the sky blue?",
                Arrays.asList("sky blue kyun hai", "reason sky is blue"),
                "The sky appears blue because of Rayleigh scattering -- sunlight is made of many colors, "
                + "and the atmosphere scatters shorter blue wavelengths much more than longer red wavelengths, "
                + "spreading blue light across the sky."));

        faqs.add(new FAQEntry("Science", "What is photosynthesis?",
                Arrays.asList("photosynthesis kya hai", "define photosynthesis"),
                "Photosynthesis is the process by which green plants use sunlight, water, and carbon dioxide "
                + "to produce glucose (food) and release oxygen as a byproduct."));

        faqs.add(new FAQEntry("Science", "What is the boiling point of water?",
                Arrays.asList("water boiling point", "paani kitne degree par ubalta hai"),
                "Water boils at 100 degrees Celsius (212 degrees Fahrenheit) at standard sea-level atmospheric pressure."));

        faqs.add(new FAQEntry("Science", "What is DNA?",
                Arrays.asList("DNA kya hota hai", "define DNA"),
                "DNA (Deoxyribonucleic Acid) is the molecule that carries the genetic instructions used in the "
                + "growth, development, and reproduction of all known living organisms."));

        // ----- Math -----
        faqs.add(new FAQEntry("Math", "What is the value of Pi?",
                Arrays.asList("pi ki value kya hai", "value of pi number"),
                "Pi (\u03C0) is approximately 3.14159, the ratio of a circle's circumference to its diameter. "
                + "It is an irrational number with infinite non-repeating decimal digits."));

        faqs.add(new FAQEntry("Math", "What is a prime number?",
                Arrays.asList("define prime number", "prime number kya hota hai"),
                "A prime number is a natural number greater than 1 that has exactly two divisors: 1 and itself. "
                + "Examples include 2, 3, 5, 7, 11, and 13."));

        faqs.add(new FAQEntry("Math", "What is the Pythagorean theorem?",
                Arrays.asList("Pythagoras theorem explain", "explain pythagorean theorem"),
                "The Pythagorean theorem states that in a right-angled triangle, the square of the hypotenuse "
                + "equals the sum of the squares of the other two sides: a\u00B2 + b\u00B2 = c\u00B2."));

        faqs.add(new FAQEntry("Math", "What is an algorithm?",
                Arrays.asList("algorithm kya hai", "define algorithm"),
                "An algorithm is a step-by-step set of well-defined instructions or rules followed to solve "
                + "a problem or complete a task, commonly used in mathematics and computer science."));

        // ----- Technology / Computer Science -----
        faqs.add(new FAQEntry("Technology", "Who invented the computer?",
                Arrays.asList("computer kis ne banaya", "father of computer"),
                "Charles Babbage is often called the father of the computer for designing the Analytical Engine "
                + "in the 19th century, an early mechanical general-purpose computer concept."));

        faqs.add(new FAQEntry("Technology", "Who invented the internet?",
                Arrays.asList("internet kis ne banaya", "father of internet"),
                "The internet evolved from ARPANET, developed in the late 1960s with major contributions "
                + "from Vint Cerf and Bob Kahn, who designed the TCP/IP protocols that power the modern internet."));

        faqs.add(new FAQEntry("Technology", "What is an operating system?",
                Arrays.asList("OS kya hota hai", "define operating system"),
                "An operating system (OS) is system software that manages computer hardware and software "
                + "resources and provides common services for programs, such as Windows, macOS, Linux, and Android."));

        faqs.add(new FAQEntry("Technology", "What is the difference between hardware and software?",
                Arrays.asList("hardware vs software"),
                "Hardware refers to the physical components of a computer, such as the CPU, RAM, and monitor, "
                + "while software refers to the programs and instructions that run on that hardware."));

        faqs.add(new FAQEntry("Technology", "What is cloud computing?",
                Arrays.asList("cloud computing kya hai", "define cloud computing"),
                "Cloud computing is the delivery of computing services -- like servers, storage, databases, "
                + "and software -- over the internet, allowing users to access resources on demand without "
                + "owning physical infrastructure."));

        faqs.add(new FAQEntry("Technology", "What is a database?",
                Arrays.asList("database kya hota hai", "define database"),
                "A database is an organized collection of structured data stored electronically, "
                + "typically managed by a database management system (DBMS) like MySQL or PostgreSQL."));

        faqs.add(new FAQEntry("Technology", "What is cybersecurity?",
                Arrays.asList("cybersecurity kya hai", "define cyber security"),
                "Cybersecurity is the practice of protecting systems, networks, and data from digital attacks, "
                + "unauthorized access, and damage."));

        // ----- Health -----
        faqs.add(new FAQEntry("Health", "How many bones are in the human body?",
                Arrays.asList("insaan ke jism mein kitni haddiyan hoti hain", "total bones in human body"),
                "An adult human body has 206 bones."));

        faqs.add(new FAQEntry("Health", "What is a balanced diet?",
                Arrays.asList("balanced diet kya hota hai", "healthy diet meaning"),
                "A balanced diet includes the right proportions of carbohydrates, proteins, fats, vitamins, "
                + "minerals, and water needed to maintain good health and energy levels."));

        faqs.add(new FAQEntry("Health", "How much water should I drink daily?",
                Arrays.asList("din mein kitna paani peena chahiye", "daily water intake"),
                "A common general guideline is about 2 to 3 liters (8 glasses) of water per day for adults, "
                + "though needs vary by body size, activity level, and climate."));

        faqs.add(new FAQEntry("Health", "What is the normal human body temperature?",
                Arrays.asList("normal body temperature", "insaan ka normal temperature"),
                "The average normal human body temperature is around 37 degrees Celsius (98.6 degrees Fahrenheit), "
                + "though it can vary slightly between individuals."));

        // ----- Sports -----
        faqs.add(new FAQEntry("Sports", "Who won the Cricket World Cup 1992?",
                Arrays.asList("1992 world cup winner", "Pakistan cricket world cup 1992"),
                "Pakistan won the Cricket World Cup in 1992, captained by Imran Khan, defeating England in the final."));

        faqs.add(new FAQEntry("Sports", "How many players are there in a cricket team?",
                Arrays.asList("cricket team mein kitne players hote hain"),
                "A cricket team consists of 11 players on the field at a time."));

        faqs.add(new FAQEntry("Sports", "How many players are there in a football team?",
                Arrays.asList("football team mein kitne players hote hain", "soccer team players count"),
                "A football (soccer) team has 11 players on the field, including the goalkeeper."));

        faqs.add(new FAQEntry("Sports", "When is the FIFA World Cup held?",
                Arrays.asList("FIFA world cup frequency", "world cup kitne saal baad hota hai"),
                "The FIFA World Cup is held every four years, featuring national men's football teams from "
                + "around the world."));

        // ----- General Knowledge / Misc -----
        faqs.add(new FAQEntry("General", "What is the national language of Pakistan?",
                Arrays.asList("Pakistan ki national language kya hai"),
                "Urdu is the national language of Pakistan, while English is widely used as an official "
                + "and business language."));

        faqs.add(new FAQEntry("General", "What is the currency of Pakistan?",
                Arrays.asList("Pakistan ki currency kya hai", "Pakistani rupee"),
                "The currency of Pakistan is the Pakistani Rupee (PKR)."));

        faqs.add(new FAQEntry("General", "What is the national flower of Pakistan?",
                Arrays.asList("Pakistan ka national flower kya hai"),
                "The Jasmine (Chambeli) is the national flower of Pakistan."));

        faqs.add(new FAQEntry("General", "What is the national bird of Pakistan?",
                Arrays.asList("Pakistan ka national bird kya hai"),
                "The Chukar Partridge is the national bird of Pakistan."));

        faqs.add(new FAQEntry("General", "What is the national animal of Pakistan?",
                Arrays.asList("Pakistan ka national animal kya hai"),
                "The Markhor, a wild mountain goat with spiral horns, is the national animal of Pakistan."));

        faqs.add(new FAQEntry("General", "How many provinces are there in Pakistan?",
                Arrays.asList("Pakistan mein kitne provinces hain", "total provinces of pakistan"),
                "Pakistan has four provinces: Punjab, Sindh, Khyber Pakhtunkhwa, and Balochistan, "
                + "along with the territories of Islamabad Capital Territory, Gilgit-Baltistan, and Azad Kashmir."));

        faqs.add(new FAQEntry("General", "What are the seven wonders of the world?",
                Arrays.asList("7 wonders of the world list", "new seven wonders"),
                "The New Seven Wonders of the World are: the Great Wall of China, Petra (Jordan), "
                + "Christ the Redeemer (Brazil), Machu Picchu (Peru), Chichen Itza (Mexico), the Colosseum "
                + "(Italy), and the Taj Mahal (India)."));

        faqs.add(new FAQEntry("General", "What is GDP?",
                Arrays.asList("GDP kya hota hai", "define gross domestic product"),
                "GDP (Gross Domestic Product) is the total monetary value of all goods and services "
                + "produced within a country's borders in a specific time period, used to measure economic size."));

        faqs.add(new FAQEntry("General", "What is inflation?",
                Arrays.asList("inflation kya hota hai", "define inflation economics"),
                "Inflation is the rate at which the general level of prices for goods and services rises, "
                + "causing the purchasing power of currency to fall over time."));

        return faqs;
    }
}

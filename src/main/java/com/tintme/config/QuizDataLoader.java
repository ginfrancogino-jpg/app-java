package com.tintme.config;

import com.tintme.model.tintmeQuestion;
import com.tintme.model.tintmeQuestion.QuestionCategory;
import com.tintme.repository.tintmeQuestionRepositoryApp;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.context.event.ApplicationReadyEvent;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Component;

/**
 * Popola il database con domande quiz per:
 * 1. Materie scolastiche (tutti gli indirizzi)
 * 2. Rispetto reciproco e convivenza sociale
 */
@Component
public class QuizDataLoader {

    @Autowired
    private tintmeQuestionRepositoryApp questionRepository;

    @EventListener(ApplicationReadyEvent.class)
    public void loadData() {
        try {
            if (questionRepository.count() == 0) {
                loadScolasticQuestions();
                loadSocialeQuestions();
                System.out.println("✅ Caricate " + questionRepository.count() + " domande quiz nel database!");
            }
        } catch (Exception e) {
            System.err.println("⚠️ Errore durante il caricamento delle domande: " + e.getMessage());
        }
    }

    /**
     * Carica domande SCOLASTICHE per tutte le materie
     */
    private void loadScolasticQuestions() {
        // MATEMATICA (10 XP)
        questionRepository.save(new tintmeQuestion(
            "Quanto fa 7 × 8?",
            "54", "56", "58", "52",
            2, QuestionCategory.SCOLASTICA, "Matematica", 10, "FACILE"
        ));
        questionRepository.save(new tintmeQuestion(
            "Qual è l'area di un quadrato con lato 5 cm?",
            "20 cm²", "25 cm²", "30 cm²", "15 cm²",
            2, QuestionCategory.SCOLASTICA, "Matematica", 10, "FACILE"
        ));
        questionRepository.save(new tintmeQuestion(
            "Quanto fa √144?",
            "10", "11", "12", "13",
            3, QuestionCategory.SCOLASTICA, "Matematica", 10, "MEDIA"
        ));
        questionRepository.save(new tintmeQuestion(
            "Quanto vale π (pi greco) approssimato?",
            "3.12", "3.14", "3.16", "3.18",
            2, QuestionCategory.SCOLASTICA, "Matematica", 10, "FACILE"
        ));
        questionRepository.save(new tintmeQuestion(
            "Quale di questi è un numero primo?",
            "15", "21", "17", "18",
            3, QuestionCategory.SCOLASTICA, "Matematica", 15, "MEDIA"
        ));

        // ITALIANO (10 XP)
        questionRepository.save(new tintmeQuestion(
            "Chi ha scritto 'La Divina Commedia'?",
            "Petrarca", "Dante Alighieri", "Boccaccio", "Manzoni",
            2, QuestionCategory.SCOLASTICA, "Italiano", 10, "FACILE"
        ));
        questionRepository.save(new tintmeQuestion(
            "Qual è il participio passato di 'leggere'?",
            "leggiuto", "legguto", "letto", "leggito",
            3, QuestionCategory.SCOLASTICA, "Italiano", 10, "FACILE"
        ));
        questionRepository.save(new tintmeQuestion(
            "Cosa sono i 'Promessi Sposi'?",
            "Una poesia", "Un romanzo storico", "Un dramma teatrale", "Un saggio",
            2, QuestionCategory.SCOLASTICA, "Italiano", 10, "FACILE"
        ));
        questionRepository.save(new tintmeQuestion(
            "Qual è il contrario di 'veloce'?",
            "rapido", "lento", "agile", "svelto",
            2, QuestionCategory.SCOLASTICA, "Italiano", 10, "FACILE"
        ));
        questionRepository.save(new tintmeQuestion(
            "In quale epoca è vissuto Dante?",
            "Rinascimento", "Medioevo", "Barocco", "Illuminismo",
            2, QuestionCategory.SCOLASTICA, "Italiano", 15, "MEDIA"
        ));

        // STORIA (12 XP)
        questionRepository.save(new tintmeQuestion(
            "In che anno è stata scoperta l'America?",
            "1492", "1500", "1450", "1520",
            1, QuestionCategory.SCOLASTICA, "Storia", 12, "FACILE"
        ));
        questionRepository.save(new tintmeQuestion(
            "Chi era Giulio Cesare?",
            "Un filosofo greco", "Un imperatore romano", "Un condottiero egizio", "Un re francese",
            2, QuestionCategory.SCOLASTICA, "Storia", 12, "FACILE"
        ));
        questionRepository.save(new tintmeQuestion(
            "Quando è iniziata la Seconda Guerra Mondiale?",
            "1935", "1939", "1941", "1945",
            2, QuestionCategory.SCOLASTICA, "Storia", 12, "MEDIA"
        ));
        questionRepository.save(new tintmeQuestion(
            "Chi era il primo presidente degli USA?",
            "Abraham Lincoln", "George Washington", "Thomas Jefferson", "John Adams",
            2, QuestionCategory.SCOLASTICA, "Storia", 12, "MEDIA"
        ));
        questionRepository.save(new tintmeQuestion(
            "In che anno cadde il Muro di Berlino?",
            "1987", "1988", "1989", "1990",
            3, QuestionCategory.SCOLASTICA, "Storia", 15, "MEDIA"
        ));

        // SCIENZE (10 XP)
        questionRepository.save(new tintmeQuestion(
            "Qual è il pianeta più vicino al Sole?",
            "Venere", "Mercurio", "Marte", "Terra",
            2, QuestionCategory.SCOLASTICA, "Scienze", 10, "FACILE"
        ));
        questionRepository.save(new tintmeQuestion(
            "Qual è la formula chimica dell'acqua?",
            "H2O", "CO2", "O2", "NaCl",
            1, QuestionCategory.SCOLASTICA, "Scienze", 10, "FACILE"
        ));
        questionRepository.save(new tintmeQuestion(
            "Quanti cromosomi ha l'essere umano?",
            "23", "44", "46", "48",
            3, QuestionCategory.SCOLASTICA, "Scienze", 12, "MEDIA"
        ));
        questionRepository.save(new tintmeQuestion(
            "Cosa produce la fotosintesi clorofilliana?",
            "Anidride carbonica", "Ossigeno", "Azoto", "Idrogeno",
            2, QuestionCategory.SCOLASTICA, "Scienze", 10, "FACILE"
        ));
        questionRepository.save(new tintmeQuestion(
            "Qual è l'organo più grande del corpo umano?",
            "Fegato", "Cervello", "Pelle", "Cuore",
            3, QuestionCategory.SCOLASTICA, "Scienze", 10, "MEDIA"
        ));

        // INGLESE (10 XP)
        questionRepository.save(new tintmeQuestion(
            "Come si dice 'ciao' in inglese?",
            "Goodbye", "Hello", "Thanks", "Please",
            2, QuestionCategory.SCOLASTICA, "Inglese", 10, "FACILE"
        ));
        questionRepository.save(new tintmeQuestion(
            "Qual è il passato di 'go'?",
            "goed", "went", "gone", "goed",
            2, QuestionCategory.SCOLASTICA, "Inglese", 10, "FACILE"
        ));
        questionRepository.save(new tintmeQuestion(
            "Cosa significa 'book' in italiano?",
            "Prenotare", "Libro", "Libreria", "Leggere",
            2, QuestionCategory.SCOLASTICA, "Inglese", 10, "FACILE"
        ));
        questionRepository.save(new tintmeQuestion(
            "Come si forma il Present Continuous?",
            "to be + -ing", "to have + past participle", "will + verb", "verb + -ed",
            1, QuestionCategory.SCOLASTICA, "Inglese", 12, "MEDIA"
        ));
        questionRepository.save(new tintmeQuestion(
            "Qual è il plurale di 'child'?",
            "childs", "children", "childes", "child",
            2, QuestionCategory.SCOLASTICA, "Inglese", 10, "MEDIA"
        ));

        // GEOGRAFIA (10 XP)
        questionRepository.save(new tintmeQuestion(
            "Qual è la capitale dell'Italia?",
            "Milano", "Roma", "Napoli", "Firenze",
            2, QuestionCategory.SCOLASTICA, "Geografia", 10, "FACILE"
        ));
        questionRepository.save(new tintmeQuestion(
            "Qual è il fiume più lungo d'Italia?",
            "Tevere", "Arno", "Po", "Adige",
            3, QuestionCategory.SCOLASTICA, "Geografia", 10, "FACILE"
        ));
        questionRepository.save(new tintmeQuestion(
            "Qual è il continente più grande?",
            "Africa", "America", "Asia", "Europa",
            3, QuestionCategory.SCOLASTICA, "Geografia", 10, "FACILE"
        ));
        questionRepository.save(new tintmeQuestion(
            "Quanti oceani ci sono sulla Terra?",
            "3", "4", "5", "6",
            3, QuestionCategory.SCOLASTICA, "Geografia", 10, "MEDIA"
        ));
        questionRepository.save(new tintmeQuestion(
            "Qual è la montagna più alta del mondo?",
            "Monte Bianco", "K2", "Everest", "Kilimanjaro",
            3, QuestionCategory.SCOLASTICA, "Geografia", 12, "FACILE"
        ));

        // FISICA (15 XP - più difficile)
        questionRepository.save(new tintmeQuestion(
            "Qual è la velocità della luce nel vuoto?",
            "200.000 km/s", "300.000 km/s", "400.000 km/s", "500.000 km/s",
            2, QuestionCategory.SCOLASTICA, "Fisica", 15, "MEDIA"
        ));
        questionRepository.save(new tintmeQuestion(
            "Chi ha formulato la teoria della relatività?",
            "Newton", "Einstein", "Galileo", "Tesla",
            2, QuestionCategory.SCOLASTICA, "Fisica", 15, "FACILE"
        ));
        questionRepository.save(new tintmeQuestion(
            "Qual è l'unità di misura della forza?",
            "Watt", "Joule", "Newton", "Pascal",
            3, QuestionCategory.SCOLASTICA, "Fisica", 15, "MEDIA"
        ));
        questionRepository.save(new tintmeQuestion(
            "Cosa afferma la prima legge di Newton?",
            "Azione e reazione", "Inerzia", "F=ma", "Gravità universale",
            2, QuestionCategory.SCOLASTICA, "Fisica", 15, "DIFFICILE"
        ));
        questionRepository.save(new tintmeQuestion(
            "Qual è la formula dell'energia cinetica?",
            "mgh", "½mv²", "F×d", "P×V",
            2, QuestionCategory.SCOLASTICA, "Fisica", 15, "DIFFICILE"
        ));

        // CHIMICA (15 XP)
        questionRepository.save(new tintmeQuestion(
            "Qual è il simbolo chimico dell'oro?",
            "Au", "Ag", "Fe", "Cu",
            1, QuestionCategory.SCOLASTICA, "Chimica", 15, "FACILE"
        ));
        questionRepository.save(new tintmeQuestion(
            "Quanti elementi ci sono nella tavola periodica (circa)?",
            "92", "100", "118", "150",
            3, QuestionCategory.SCOLASTICA, "Chimica", 15, "MEDIA"
        ));
        questionRepository.save(new tintmeQuestion(
            "Cosa indica il pH?",
            "Temperatura", "Acidità/basicità", "Densità", "Velocità di reazione",
            2, QuestionCategory.SCOLASTICA, "Chimica", 15, "MEDIA"
        ));
        questionRepository.save(new tintmeQuestion(
            "Qual è il gas più abbondante nell'atmosfera?",
            "Ossigeno", "Azoto", "Anidride carbonica", "Idrogeno",
            2, QuestionCategory.SCOLASTICA, "Chimica", 15, "FACILE"
        ));
        questionRepository.save(new tintmeQuestion(
            "Cosa rappresenta NaCl?",
            "Sale da cucina", "Acido cloridrico", "Sodio puro", "Cloro gassoso",
            1, QuestionCategory.SCOLASTICA, "Chimica", 15, "FACILE"
        ));

        // FILOSOFIA (15 XP)
        questionRepository.save(new tintmeQuestion(
            "Chi era Socrate?",
            "Un matematico", "Un filosofo greco", "Un imperatore", "Un poeta",
            2, QuestionCategory.SCOLASTICA, "Filosofia", 15, "FACILE"
        ));
        questionRepository.save(new tintmeQuestion(
            "Cosa significa 'cogito ergo sum'?",
            "Vedo quindi esisto", "Penso quindi sono", "Dubito quindi sono", "Parlo quindi esisto",
            2, QuestionCategory.SCOLASTICA, "Filosofia", 15, "MEDIA"
        ));
        questionRepository.save(new tintmeQuestion(
            "Chi ha scritto 'La Repubblica'?",
            "Aristotele", "Platone", "Socrate", "Epicuro",
            2, QuestionCategory.SCOLASTICA, "Filosofia", 15, "MEDIA"
        ));
        questionRepository.save(new tintmeQuestion(
            "Cosa studia l'etica?",
            "La conoscenza", "Il bene e il male", "L'essere", "La bellezza",
            2, QuestionCategory.SCOLASTICA, "Filosofia", 15, "FACILE"
        ));
        questionRepository.save(new tintmeQuestion(
            "Chi ha fondato lo stoicismo?",
            "Zenone", "Platone", "Epicuro", "Aristotele",
            1, QuestionCategory.SCOLASTICA, "Filosofia", 15, "DIFFICILE"
        ));

        // ARTE (12 XP)
        questionRepository.save(new tintmeQuestion(
            "Chi ha dipinto la Gioconda?",
            "Michelangelo", "Leonardo da Vinci", "Raffaello", "Caravaggio",
            2, QuestionCategory.SCOLASTICA, "Arte", 12, "FACILE"
        ));
        questionRepository.save(new tintmeQuestion(
            "In quale città si trova la Cappella Sistina?",
            "Roma", "Firenze", "Venezia", "Milano",
            1, QuestionCategory.SCOLASTICA, "Arte", 12, "FACILE"
        ));
        questionRepository.save(new tintmeQuestion(
            "Chi ha scolpito il David?",
            "Donatello", "Bernini", "Michelangelo", "Canova",
            3, QuestionCategory.SCOLASTICA, "Arte", 12, "FACILE"
        ));
        questionRepository.save(new tintmeQuestion(
            "Quale movimento artistico rappresenta Monet?",
            "Cubismo", "Impressionismo", "Futurismo", "Surrealismo",
            2, QuestionCategory.SCOLASTICA, "Arte", 12, "MEDIA"
        ));
        questionRepository.save(new tintmeQuestion(
            "Chi ha dipinto 'Guernica'?",
            "Dalì", "Picasso", "Kandinsky", "Matisse",
            2, QuestionCategory.SCOLASTICA, "Arte", 12, "MEDIA"
        ));
    }

    /**
     * Carica domande SOCIALI su rispetto, convivenza e educazione civica
     */
    private void loadSocialeQuestions() {
        // RISPETTO RECIPROCO (10 XP)
        questionRepository.save(new tintmeQuestion(
            "Qual è il modo migliore per iniziare una conversazione?",
            "Criticare l'altro", "Salutare con rispetto", "Ignorare la persona", "Urlare",
            2, QuestionCategory.SOCIALE, "Rispetto", 10, "FACILE"
        ));
        questionRepository.save(new tintmeQuestion(
            "Cosa significa 'rispetto reciproco'?",
            "Rispettare solo chi ci piace", "Rispettare tutti in modo uguale", "Rispettare solo gli adulti", "Non rispettare nessuno",
            2, QuestionCategory.SOCIALE, "Rispetto", 10, "FACILE"
        ));
        questionRepository.save(new tintmeQuestion(
            "Come ti comporti quando qualcuno ha un'opinione diversa?",
            "Lo insulto", "Ascolto con rispetto", "Lo ignoro", "Mi arrabbio",
            2, QuestionCategory.SOCIALE, "Rispetto", 10, "FACILE"
        ));
        questionRepository.save(new tintmeQuestion(
            "Cosa fai se vedi un atto di bullismo?",
            "Rido", "Intervengo o chiedo aiuto", "Guardo senza fare nulla", "Partecipo",
            2, QuestionCategory.SOCIALE, "Rispetto", 15, "MEDIA"
        ));
        questionRepository.save(new tintmeQuestion(
            "Qual è un segno di maturità emotiva?",
            "Urlare quando sei arrabbiato", "Gestire le emozioni con calma", "Insultare gli altri", "Essere sempre d'accordo",
            2, QuestionCategory.SOCIALE, "Rispetto", 12, "MEDIA"
        ));

        // CONVIVENZA CIVILE (12 XP)
        questionRepository.save(new tintmeQuestion(
            "Cosa significa vivere in società?",
            "Fare solo ciò che voglio", "Rispettare regole comuni", "Ignorare gli altri", "Competere sempre",
            2, QuestionCategory.SOCIALE, "Convivenza", 12, "FACILE"
        ));
        questionRepository.save(new tintmeQuestion(
            "Qual è un dovere del cittadino?",
            "Pagare le tasse", "Evitare le responsabilità", "Ignorare le leggi", "Non votare",
            1, QuestionCategory.SOCIALE, "Convivenza", 12, "FACILE"
        ));
        questionRepository.save(new tintmeQuestion(
            "Come si chiama il rispetto delle regole comuni?",
            "Anarchia", "Legalità", "Libertà assoluta", "Individualismo",
            2, QuestionCategory.SOCIALE, "Convivenza", 12, "FACILE"
        ));
        questionRepository.save(new tintmeQuestion(
            "Cosa fai se vedi qualcuno in difficoltà?",
            "Lo ignoro", "Offro il mio aiuto", "Rido di lui", "Scappo",
            2, QuestionCategory.SOCIALE, "Convivenza", 10, "FACILE"
        ));
        questionRepository.save(new tintmeQuestion(
            "Qual è il principio base della democrazia?",
            "Il potere di uno solo", "La partecipazione di tutti", "L'assenza di regole", "La forza fisica",
            2, QuestionCategory.SOCIALE, "Convivenza", 15, "MEDIA"
        ));

        // EDUCAZIONE CIVICA (15 XP)
        questionRepository.save(new tintmeQuestion(
            "Cosa sono i diritti umani?",
            "Privilegi dei ricchi", "Diritti di tutti gli esseri umani", "Solo per cittadini italiani", "Non esistono",
            2, QuestionCategory.SOCIALE, "Educazione Civica", 15, "FACILE"
        ));
        questionRepository.save(new tintmeQuestion(
            "A che età si può votare in Italia?",
            "16 anni", "18 anni", "21 anni", "25 anni",
            2, QuestionCategory.SOCIALE, "Educazione Civica", 15, "FACILE"
        ));
        questionRepository.save(new tintmeQuestion(
            "Cosa garantisce la Costituzione italiana?",
            "Solo doveri", "Diritti e doveri", "Solo ai cittadini", "Nessuna garanzia",
            2, QuestionCategory.SOCIALE, "Educazione Civica", 15, "MEDIA"
        ));
        questionRepository.save(new tintmeQuestion(
            "Cosa significa 'sviluppo sostenibile'?",
            "Sviluppo illimitato", "Sviluppo che rispetta l'ambiente", "Solo crescita economica", "Nessun sviluppo",
            2, QuestionCategory.SOCIALE, "Educazione Civica", 15, "MEDIA"
        ));
        questionRepository.save(new tintmeQuestion(
            "Qual è un comportamento ecologico?",
            "Sprecare acqua", "Fare la raccolta differenziata", "Buttare rifiuti per terra", "Usare solo plastica",
            2, QuestionCategory.SOCIALE, "Educazione Civica", 12, "FACILE"
        ));

        // TOLLERANZA E INCLUSIONE (12 XP)
        questionRepository.save(new tintmeQuestion(
            "Cosa significa 'tolleranza'?",
            "Accettare solo chi è uguale a me", "Rispettare le diversità", "Ignorare gli altri", "Essere indifferenti",
            2, QuestionCategory.SOCIALE, "Tolleranza", 12, "FACILE"
        ));
        questionRepository.save(new tintmeQuestion(
            "Come ti comporti con una persona di cultura diversa?",
            "La evito", "Cerco di conoscerla", "La giudico", "La escludo",
            2, QuestionCategory.SOCIALE, "Tolleranza", 12, "FACILE"
        ));
        questionRepository.save(new tintmeQuestion(
            "Cosa significa 'inclusione sociale'?",
            "Escludere chi è diverso", "Accogliere tutti nel gruppo", "Formare gruppi chiusi", "Discriminare",
            2, QuestionCategory.SOCIALE, "Tolleranza", 12, "FACILE"
        ));
        questionRepository.save(new tintmeQuestion(
            "Qual è un esempio di discriminazione?",
            "Rispettare tutti", "Escludere per colore della pelle", "Aiutare i deboli", "Ascoltare opinioni diverse",
            2, QuestionCategory.SOCIALE, "Tolleranza", 15, "MEDIA"
        ));
        questionRepository.save(new tintmeQuestion(
            "Come si costruisce una società inclusiva?",
            "Escludendo le minoranze", "Valorizzando le diversità", "Creando muri", "Imponendo una sola cultura",
            2, QuestionCategory.SOCIALE, "Tolleranza", 15, "MEDIA"
        ));

        // COMUNICAZIONE EFFICACE (10 XP)
        questionRepository.save(new tintmeQuestion(
            "Qual è la base di una buona comunicazione?",
            "Urlare", "Ascoltare attivamente", "Interrompere sempre", "Ignorare l'altro",
            2, QuestionCategory.SOCIALE, "Comunicazione", 10, "FACILE"
        ));
        questionRepository.save(new tintmeQuestion(
            "Come gestisci un conflitto?",
            "Con violenza", "Con il dialogo", "Ignorandolo", "Vendicandoti",
            2, QuestionCategory.SOCIALE, "Comunicazione", 12, "FACILE"
        ));
        questionRepository.save(new tintmeQuestion(
            "Cosa significa 'empatia'?",
            "Non provare emozioni", "Comprendere i sentimenti altrui", "Pensare solo a sé", "Essere indifferenti",
            2, QuestionCategory.SOCIALE, "Comunicazione", 10, "FACILE"
        ));
        questionRepository.save(new tintmeQuestion(
            "Quando dovresti chiedere scusa?",
            "Mai", "Quando sbagli", "Solo se costretto", "Raramente",
            2, QuestionCategory.SOCIALE, "Comunicazione", 10, "FACILE"
        ));
        questionRepository.save(new tintmeQuestion(
            "Come esprimi un disaccordo in modo costruttivo?",
            "Urlando", "Con calma e rispetto", "Offendendo", "Ignorando",
            2, QuestionCategory.SOCIALE, "Comunicazione", 12, "MEDIA"
        ));

        // RESPONSABILITÀ PERSONALE (12 XP)
        questionRepository.save(new tintmeQuestion(
            "Cosa significa essere responsabili?",
            "Fare ciò che voglio", "Assumersi le conseguenze delle proprie azioni", "Dare sempre colpa agli altri", "Evitare i problemi",
            2, QuestionCategory.SOCIALE, "Responsabilità", 12, "FACILE"
        ));
        questionRepository.save(new tintmeQuestion(
            "Qual è un comportamento responsabile a scuola?",
            "Copiare sempre", "Studiare regolarmente", "Marinare le lezioni", "Disturbare",
            2, QuestionCategory.SOCIALE, "Responsabilità", 12, "FACILE"
        ));
        questionRepository.save(new tintmeQuestion(
            "Come dimostri maturità?",
            "Piangendo per tutto", "Affrontando i problemi", "Scappando dalle difficoltà", "Mentendo sempre",
            2, QuestionCategory.SOCIALE, "Responsabilità", 12, "FACILE"
        ));
        questionRepository.save(new tintmeQuestion(
            "Cosa fai se commetti un errore?",
            "Lo nascondo", "Lo ammetto e cerco di riparare", "Do la colpa ad altri", "Nego tutto",
            2, QuestionCategory.SOCIALE, "Responsabilità", 12, "MEDIA"
        ));
        questionRepository.save(new tintmeQuestion(
            "Qual è un esempio di comportamento irresponsabile?",
            "Mantenere le promesse", "Ignorare gli impegni presi", "Aiutare gli altri", "Studiare con costanza",
            2, QuestionCategory.SOCIALE, "Responsabilità", 12, "FACILE"
        ));
    }
}

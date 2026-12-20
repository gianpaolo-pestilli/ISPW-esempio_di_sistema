package verbalizzazione.dao;

import verbalizzazione.config.Configurazione;

public class DAOFactory {

    private static DAOFactory instance = null;

    protected ProfessoreDAO professoreDAO;
    protected StudenteDAO studenteDAO;
    protected CorsoDAO corsoDAO;
    protected VotoDAO votoDAO;
    protected VerbaleEsameDAO verbaleEsameDAO;

    protected DAOFactory() {
        this.professoreDAO = null;
        this.studenteDAO = null;
        this.corsoDAO = null;
        this.votoDAO = null;
        this.verbaleEsameDAO = null;
    }

    public static synchronized DAOFactory getInstance() {
        if (instance == null) {
            switch (Configurazione.getInstance().persistenzaScelta()) {
                case FS -> instance = new DAOFactoryFS();
                case DEMO -> instance = new DAOFactory();
            }
        }
        return instance;
    }

    public ProfessoreDAO creaProfessoreDAO() {
        if (this.professoreDAO == null) {
            this.professoreDAO = new ProfessoreDAO();
        }
        return this.professoreDAO;
    }

    public StudenteDAO creaStudenteDAO() {
        if (this.studenteDAO == null) {
            this.studenteDAO = new StudenteDAO();
        }
        return this.studenteDAO;
    }

    public CorsoDAO creaCorsoDAO() {
        if (this.corsoDAO == null) {
            this.corsoDAO = new CorsoDAO();
        }
        return this.corsoDAO;
    }

    public VotoDAO creaVotoDAO() {
        if (this.votoDAO == null) {
            this.votoDAO = new VotoDAO();
        }
        return this.votoDAO;
    }

    public VerbaleEsameDAO creaVerbaleEsameDAO() {
        if (this.verbaleEsameDAO == null) {
            this.verbaleEsameDAO = new VerbaleEsameDAO();
        }
        return this.verbaleEsameDAO;
    }
}

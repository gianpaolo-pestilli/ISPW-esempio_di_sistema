package verbalizzazione.dao;

public class DAOFactoryFS extends DAOFactory {

    protected DAOFactoryFS() {
        super();
    }

    @Override
    public ProfessoreDAO creaProfessoreDAO() {
        if (this.professoreDAO == null) {
            this.professoreDAO = new ProfessoreDAOFS();
        }
        return this.professoreDAO;
    }

    @Override
    public StudenteDAO creaStudenteDAO() {
        if (this.studenteDAO == null) {
            this.studenteDAO = new StudenteDAOFS();
        }
        return this.studenteDAO;
    }

    @Override
    public CorsoDAO creaCorsoDAO() {
        if (this.corsoDAO == null) {
            this.corsoDAO = new CorsoDAOFS();
        }
        return this.corsoDAO;
    }

    @Override
    public VotoDAO creaVotoDAO() {
        if (this.votoDAO == null) {
            this.votoDAO = new VotoDAOFS();
        }
        return this.votoDAO;
    }

    @Override
    public VerbaleEsameDAO creaVerbaleEsameDAO() {
        if (this.verbaleEsameDAO == null) {
            this.verbaleEsameDAO = new VerbaleEsameDAOFS();
        }
        return this.verbaleEsameDAO;
    }
}

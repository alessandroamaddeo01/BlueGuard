package it.unipv.sfw.dao;

import java.util.List;
import it.unipv.sfw.model.CentraleOperativa;

public interface CentraleDAO {
	List<CentraleOperativa> caricaCentrali();
}
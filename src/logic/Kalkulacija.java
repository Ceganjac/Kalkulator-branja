package logic;

import domen.Branje;

public class Kalkulacija {

	public static Branje obradiBranje(Branje pocBranje) {

		float tara = pocBranje.getUlaz() * pocBranje.getMasaGajbice();
		float neto = pocBranje.getBruto() - tara;
		float iznos = neto * pocBranje.getCena();
		
		Branje rezBranje = new Branje();
		rezBranje.setTara(tara);
		rezBranje.setNeto(neto);
		rezBranje.setIznos(iznos);

		return rezBranje;
	}

}

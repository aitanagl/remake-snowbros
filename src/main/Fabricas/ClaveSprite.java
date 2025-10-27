package Fabricas;

import CapaLogica.Direccion;
import CapaLogica.Estados.EstadoEntidad;

public final class ClaveSprite {
	private final Direccion direccion;
	private final EstadoEntidad estado;

	public ClaveSprite(Direccion direccion, EstadoEntidad estado) {
		this.direccion = direccion;
		this.estado = estado;
	}

	public Direccion direccion() {
		return direccion;
	}

	public EstadoEntidad estado() {
		return estado;
	}

}
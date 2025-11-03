package Fabricas;

import CapaLogica.ClaveSkinEntidad;
import CapaLogica.Direccion;

public final class PairClaveSprite {
	private final Direccion direccion;
	private final ClaveSkinEntidad estado;

	public PairClaveSprite(Direccion direccion, ClaveSkinEntidad estado) {
		this.direccion = direccion;
		this.estado = estado;
	}

	public Direccion direccion() {
		return direccion;
	}

	public ClaveSkinEntidad estado() {
		return estado;
	}

	@Override
	public boolean equals(Object o) {
		if (this == o) return true;
		if (!(o instanceof PairClaveSprite)) return false;
		PairClaveSprite other = (PairClaveSprite) o;
		return java.util.Objects.equals(direccion, other.direccion)
				&& java.util.Objects.equals(estado, other.estado);
	}

	@Override
	public int hashCode() {
		return java.util.Objects.hash(direccion, estado);
	}

	@Override
	public String toString() {
		return "PairClaveSprite[direccion=" + direccion + ", estado=" + estado + "]";
	}
}
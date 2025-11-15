package org.itstep.mystat.java_8.wastebasket;

import java.util.Objects;

public class CoupleIntegers implements Comparable<CoupleIntegers> {

	private int x;
	private int y;

	public CoupleIntegers(int x, int y) {
		this.x = x;
		this.y = y;
	}

	public int getX() {
		return x;
	}

	public void setX(int x) {
		this.x = x;
	}

	public int getY() {
		return y;
	}

	public void setY(int y) {
		this.y = y;
	}

	@Override
	public int compareTo(CoupleIntegers o) {
		return (x != o.x) ? x - o.x : y - o.y;
	}

	@Override
	public String toString() {
		return "[x=" + x + ", y=" + y + "]";
	}

	@Override
	public int hashCode() {
		return Objects.hash(x, y);
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		CoupleIntegers other = (CoupleIntegers) obj;
		return x == other.x && y == other.y;
	}

}

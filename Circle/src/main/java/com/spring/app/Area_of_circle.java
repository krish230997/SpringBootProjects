package com.spring.app;

public class Area_of_circle {
	private int r=10;
	private double pi,a;
	public int getR() {
		return r;
	}
	public void setR(int r) {
		this.r = r;
	}
	public double getPi() {
		return pi;
	}
	public void setPi(double pi) {
		this.pi = pi;
	}
	public double getA() {
		return a;
	}
	public void setA(double a) {
		this.a = a;
	}
	@Override
	public String toString() {
		return "Area_of_circle [r=" + r + ", pi=" + pi + ", a=" + a + "]";
	}
	
}

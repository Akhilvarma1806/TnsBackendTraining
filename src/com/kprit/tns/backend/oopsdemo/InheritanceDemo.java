package com.kprit.tns.backend.oopsdemo;


	class Kprit{
		public void Kprt(){
			System.out.println("kprit is affliated to jntu");
			
		}
		public void kprc() {
			System.out.println("kprc is affliated to ou");
		}
	}
	class Branch extends Kprit{
		public void cse() {
			System.out.println("computer science depatment");
		}
		public void csd() {
			System.out.println("data science depatment");
		}
	}
	class Student extends Branch{
		public void name() {
			System.out.println("Akhil");
		}
		public void roll() {
			System.out.println("22RA1A6701");
		}
	}



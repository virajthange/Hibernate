package com.crud;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.EntityTransaction;
import javax.persistence.Persistence;

import com.entities.Battery;
import com.entities.Mobile;

public class Save {
	public static void main(String[] args) {

		EntityManagerFactory emf = Persistence.createEntityManagerFactory("dev");
		EntityManager em = emf.createEntityManager();
		EntityTransaction et = em.getTransaction();
		

		Mobile mob = new Mobile(1, 3000, "A6", "Samsung");
		Battery bat1 = new Battery(11, 3000, "Samsung");
		mob.setBat(bat1);
		
		
		et.begin();
		em.persist(mob);
		em.persist(bat1);
		et.commit();				
	}

}
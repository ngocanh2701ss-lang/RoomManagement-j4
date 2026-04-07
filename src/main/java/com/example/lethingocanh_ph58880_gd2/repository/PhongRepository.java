package com.example.lethingocanh_ph58880_gd2.repository;

import com.example.lethingocanh_ph58880_gd2.entity.Phong;
import com.example.lethingocanh_ph58880_gd2.util.HibernateConfigBuoi9;
import org.hibernate.Query;
import org.hibernate.Session;

import java.util.List;

public class PhongRepository {
    private Session session = null;

    public PhongRepository(){
        session = HibernateConfigBuoi9.getFACTORY().openSession();
    }
    public List<Phong> getAll(){
        return session.createQuery("FROM Phong p").list();
    }
    public Phong getById(Integer id){
        return session.find(Phong.class, id);
    }

    public void themPhong(Phong p){
        try {
            session.getTransaction().begin();
            session.save(p);
            session.getTransaction().commit();
        } catch (Exception e) {
            e.printStackTrace();
            session.getTransaction().rollback();
        }
    }
    public void suaPhong(Phong p){
        try {
            session.getTransaction().begin();
            session.merge(p);
            session.getTransaction().commit();
        } catch (Exception e) {
            e.printStackTrace();
            session.getTransaction().rollback();
        }
    }   public void xoaPhong(Integer id){
        try {
            session.getTransaction().begin();
            session.delete(this.getById(id));
            session.getTransaction().commit();
        } catch (Exception e) {
            e.printStackTrace();
            session.getTransaction().rollback();
        }
    }
    public List<Phong> phanTrang(int page, int pageSize){
        Query query = session.createQuery("FROM Phong p");
        query.setFirstResult(page * pageSize);
        query.setMaxResults(pageSize);
        return query.list();
    }
}

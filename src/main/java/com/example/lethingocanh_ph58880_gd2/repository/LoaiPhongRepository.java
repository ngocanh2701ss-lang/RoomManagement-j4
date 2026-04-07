package com.example.lethingocanh_ph58880_gd2.repository;

import com.example.lethingocanh_ph58880_gd2.entity.LoaiPhong;
import com.example.lethingocanh_ph58880_gd2.util.HibernateConfigBuoi9;
import org.hibernate.Session;

import java.util.List;

public class LoaiPhongRepository {
    private Session session = null;

    public LoaiPhongRepository(){
        session = HibernateConfigBuoi9.getFACTORY().openSession();
    }
    public List<LoaiPhong> getAll(){
        return session.createQuery("FROM LoaiPhong lp").list();
    }
    public LoaiPhong getById(Integer id){
        return session.find(LoaiPhong.class, id);
    }

    public void themLoaiPhong(LoaiPhong lp){
        try {
            session.getTransaction().begin();
            session.save(lp);
            session.getTransaction().commit();
        } catch (Exception e) {
            e.printStackTrace();
            session.getTransaction().rollback();
        }
    }
    public void suaLoaiPhong(LoaiPhong lp){
        try {
            session.getTransaction().begin();
            session.merge(lp);
            session.getTransaction().commit();
        } catch (Exception e) {
            e.printStackTrace();
            session.getTransaction().rollback();
        }
    }   public void xoaLoaiPhong(Integer id){
        try {
            session.getTransaction().begin();
            session.delete(this.getById(id));
            session.getTransaction().commit();
        } catch (Exception e) {
            e.printStackTrace();
            session.getTransaction().rollback();
        }
    }
}

package com.example.lethingocanh_ph58880_gd2.util;

import com.example.lethingocanh_ph58880_gd2.entity.LoaiPhong;
import com.example.lethingocanh_ph58880_gd2.entity.Phong;
import org.hibernate.SessionFactory;
import org.hibernate.boot.registry.StandardServiceRegistryBuilder;
import org.hibernate.cfg.Configuration;
import org.hibernate.cfg.Environment;

import java.util.Properties;


public class HibernateConfigBuoi9 {
    private static final SessionFactory FACTORY;

    static {
        Configuration conf = new Configuration();

        Properties properties = new Properties();
        properties.put(Environment.DIALECT, "org.hibernate.dialect.SQLServer2016Dialect");
        properties.put(Environment.DRIVER, "com.microsoft.sqlserver.jdbc.SQLServerDriver");
        properties.put(Environment.URL, "jdbc:sqlserver://localhost:1433;databaseName=SD21101SOF3012;encrypt=true;trustServerCertificate=true;");
        properties.put(Environment.USER, "sa");
        properties.put(Environment.PASS, "123");
        properties.put(Environment.SHOW_SQL, "true");

        conf.addAnnotatedClass(Phong.class);
        conf.addAnnotatedClass(LoaiPhong.class);
//        conf.addAnnotatedClass(GiaoVien.class);
//        conf.addAnnotatedClass(MonHoc.class);
//        conf.addAnnotatedClass(SanPham.class);
        conf.setProperties(properties);
        org.hibernate.boot.registry.StandardServiceRegistry registry = new StandardServiceRegistryBuilder()
                .applySettings(conf.getProperties()).build();
        FACTORY = conf.buildSessionFactory(registry);

    }

    public static SessionFactory getFACTORY() {
        return FACTORY;
    }

    public static void main(String[] args) {
        System.out.println(getFACTORY());
    }
}

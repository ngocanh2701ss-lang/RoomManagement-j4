package com.example.lethingocanh_ph58880_gd2.controller;


import com.example.lethingocanh_ph58880_gd2.entity.LoaiPhong;
import com.example.lethingocanh_ph58880_gd2.entity.Phong;
import com.example.lethingocanh_ph58880_gd2.repository.LoaiPhongRepository;
import com.example.lethingocanh_ph58880_gd2.repository.PhongRepository;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;

@WebServlet(name = "phongController", value = {
        "/phong/hien-thi",//get
        "/phong/xoa",//get
        "/phong/phan-trang",//get
        "/phong/view-update",//get
        "/phong/them",//post
        "/phong/sua"//post
})
public class PhongController extends HttpServlet {
    PhongRepository phongRepository = new PhongRepository();
    LoaiPhongRepository loaiPhongRepository = new LoaiPhongRepository();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String uri = req.getRequestURI();
        if (uri.contains("hien-thi")) {
            hienThi(req, resp);
        } else if (uri.contains("xoa")) {
            xoa(req, resp);
        } else if (uri.contains("view-update")) {
            viewUpdate(req, resp);
        } else if (uri.contains("phan-trang")) {
            phanTrang(req, resp);
        }
    }

    private void viewUpdate(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        Integer id = Integer.valueOf(req.getParameter("id"));
        req.setAttribute("listLoaiPhong", loaiPhongRepository.getAll());
        req.setAttribute("phong", phongRepository.getById(id));
        req.getRequestDispatcher("/buoi1/view-update.jsp").forward(req, resp);
    }

    private void phanTrang(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        int page = 0;
        int pageSize = 4;
        if (req.getParameter("page") != null) {
            page = Integer.parseInt(req.getParameter("page"));
        }
        req.setAttribute("page", page);
        req.setAttribute("listPhong", phongRepository.phanTrang(page, pageSize));
        req.getRequestDispatcher("/buoi1/phan-trang.jsp").forward(req, resp);
    }

        private void xoa(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        Integer id = Integer.valueOf(req.getParameter("id"));
        phongRepository.xoaPhong(id);
            resp.sendRedirect("/phong/hien-thi");
    }

    private void hienThi(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        req.setAttribute("listPhong", phongRepository.getAll());
        req.setAttribute("listLoaiPhong", loaiPhongRepository.getAll());
        req.getRequestDispatcher("/buoi1/hien-thi.jsp").forward(req, resp);
    }
    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String uri = req.getRequestURI();
        if (uri.contains("them")) {
            them(req, resp);
        } else if (uri.contains("sua")) {
            sua(req, resp);
        }
    }

    private void sua(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        Integer id = Integer.valueOf(req.getParameter("id"));
        String tenPhong = req.getParameter("tenPhong");
        Integer giaMoiDem = Integer.valueOf(req.getParameter("giaMoiDem"));
        Boolean conTrong = Boolean.valueOf(req.getParameter("conTrong"));
        String ngayCapNhat = req.getParameter("ngayCapNhat");

        Integer loaiPhongId = Integer.valueOf(req.getParameter("loaiPhongId"));
        LoaiPhong lp = loaiPhongRepository.getById(loaiPhongId);

        Phong p = new Phong(id, tenPhong, giaMoiDem, conTrong, ngayCapNhat, lp);
        phongRepository.suaPhong(p);
//        req.setAttribute("phong", phongRepository.getById(id));
        resp.sendRedirect("/phong/hien-thi");
    }

    private void them(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        String tenPhong = req.getParameter("tenPhong");
        Integer giaMoiDem = Integer.valueOf(req.getParameter("giaMoiDem"));
        Boolean conTrong = Boolean.valueOf(req.getParameter("conTrong"));
        String ngayCapNhat = req.getParameter("ngayCapNhat");

        Integer loaiPhongId = Integer.valueOf(req.getParameter("loaiPhongId"));
        LoaiPhong lp = loaiPhongRepository.getById(loaiPhongId);

        Phong p = new Phong(null, tenPhong, giaMoiDem, conTrong, ngayCapNhat, lp);
        phongRepository.suaPhong(p);
//        req.setAttribute("phong", phongRepository.getById(id));
        resp.sendRedirect("/phong/hien-thi");
    }

}

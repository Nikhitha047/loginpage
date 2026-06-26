package org.example.gui;

import org.example.dao.UserDAO;
import org.example.model.User;

import javax.swing.*;
import java.awt.*;

public class UserForm extends JFrame {

    JLabel lblId, lblUsername, lblPassword;

    JTextField txtId, txtUsername;

    JPasswordField txtPassword;

    JButton btnInsert, btnSearch, btnUpdate, btnDelete, btnExit;

    UserDAO dao = new UserDAO();

    public UserForm() {

        setTitle("User Management System");
        setSize(450,300);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        lblId = new JLabel("ID");
        lblUsername = new JLabel("Username");
        lblPassword = new JLabel("Password");

        txtId = new JTextField();
        txtUsername = new JTextField();
        txtPassword = new JPasswordField();

        btnInsert = new JButton("Insert");
        btnSearch = new JButton("Search");
        btnUpdate = new JButton("Update");
        btnDelete = new JButton("Delete");
        btnExit = new JButton("Exit");

        setLayout(new GridLayout(5,2,10,10));

        add(lblId);
        add(txtId);

        add(lblUsername);
        add(txtUsername);

        add(lblPassword);
        add(txtPassword);

        add(btnInsert);
        add(btnSearch);

        add(btnUpdate);
        add(btnDelete);

        add(btnExit);

        // INSERT
        btnInsert.addActionListener(e -> {

            User user = new User();

            user.setUsername(txtUsername.getText());
            user.setPassword(new String(txtPassword.getPassword()));

            dao.insertUser(user);

            JOptionPane.showMessageDialog(this,"User Inserted");

        });

        // SEARCH
        btnSearch.addActionListener(e -> {

            int id = Integer.parseInt(txtId.getText());

            User user = dao.searchUser(id);

            if(user != null){

                txtUsername.setText(user.getUsername());

                txtPassword.setText(user.getPassword());

            }else{

                JOptionPane.showMessageDialog(this,"User Not Found");

            }

        });

        // UPDATE
        btnUpdate.addActionListener(e -> {

            User user = new User();

            user.setId(Integer.parseInt(txtId.getText()));

            user.setUsername(txtUsername.getText());

            user.setPassword(new String(txtPassword.getPassword()));

            dao.updateUser(user);

            JOptionPane.showMessageDialog(this,"User Updated");

        });

        // DELETE
        btnDelete.addActionListener(e -> {

            int id = Integer.parseInt(txtId.getText());

            dao.deleteUser(id);

            JOptionPane.showMessageDialog(this,"User Deleted");

        });

        // EXIT
        btnExit.addActionListener(e -> System.exit(0));

        setVisible(true);

    }

}
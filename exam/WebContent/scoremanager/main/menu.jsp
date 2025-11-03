<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8" %>
<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<c:import url="/common/base.jsp">

<c:param name="title">
    得点管理システム
</c:param>

<c:param name="content">
    <style>
        .card-container {
            display: flex;
            justify-content: center;
            gap: 20px;
            align-items: stretch;
        }
        .card {
            padding: 15px;
            border-radius: 10px;
            text-align: center;
            width: 180px;
            flex-grow: 1;
            display: flex;
            flex-direction: column;
            align-items: center;
            justify-content: center;
        }
        .card.red {
            background-color: rgba(217, 83, 79, 0.3); /* 赤色 */
        }
        .card.green {
            background-color: rgba(92, 184, 92, 0.3); /* 緑色 */
        }
        .card.purple {
            background-color: rgba(128, 0, 128, 0.3); /* 紫色 */
        }
        .card a {
            font-size: 20px;
            text-decoration: none;
        }
        .card.red a {
            margin-bottom: 10px; /* 学生管理の文字を少し上げる */
        }
        .card.purple p {
            margin-top: 5px; /* 科目管理の文字を少し上げる */
        }
    </style>

    <section class="me-4">
        <h2 class="h3 mb-3 bg-secondary bg-opacity-10 py-2 px-4">メニュー</h2>
        <div class="card-container">
            <div class="card red">
                <a href="StudentList.action">学生管理</a>
            </div>
            <div class="card green">
                <p><a>成績管理</a></p>
                <a href="TestRegist.action">成績登録</a><br>
                <a href="TestList.action">成績参照</a>
            </div>
            <div class="card purple">
                <p><a href="SubjectList.action">科目管理</a></p>
            </div>
        </div>
    </section>
</c:param>
</c:import>
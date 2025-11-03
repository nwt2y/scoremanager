<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>

<c:import url="/common/base.jsp">
    <c:param name="title">得点管理システム</c:param>
    <c:param name="scripts"></c:param>

    <c:param name="content">
        <style>
            h2.h3 {
                font-weight: bold; /* 文字を太くする */
            }
        </style>

        <section class="me-4">
            <h2 class="h3 mb-3 fw-bold bg-secondary bg-opacity-10 py-2 px-4">成績管理</h2>

            <c:if test="${not empty error}">
                <p class="error">${error}</p>
            </c:if>

            <!-- 全体を囲むコンテナ -->
            <div class="border rounded p-3">
                <form action="../../scoremanager/main/TestRegistExecute.action" method="post" class="row g-3">
                    <input type="hidden" name="schoolCd" value="${sessionScope.user.school.cd}">
                    <div class="col-md-2">
                        <label for="entYear" class="form-label">入学年度</label>
                        <select id="entYear" name="entYear" class="form-select">
                            <option value="">------</option>
                            <c:forEach var="year" begin="2021" end="2023">
                                <option value="${year}" <c:if test="${year == entYear}">selected</c:if>>${year}</option>
                            </c:forEach>
                        </select>
                    </div>
                    <div class="col-md-2">
                        <label for="classNum" class="form-label">クラス</label>
                        <select id="classNum" name="classNum" class="form-select">
                            <option value="">------</option>
                            <c:forEach var="classItem" items="${class_list}">
                                <option value="${classItem}" <c:if test="${classItem == classNum}">selected</c:if>>${classItem}</option>
                            </c:forEach>
                        </select>
                    </div>
                    <div class="col-md-4">
                        <label for="subjectCd" class="form-label">科目</label>
                        <select id="subjectCd" name="subjectCd" class="form-select">
                            <option value="">------</option>
                            <c:forEach var="subject" items="${subject_list}">
                                <option value="${subject.cd}" <c:if test="${subject.cd == subjectCd}">selected</c:if>>${subject.name}</option>
                            </c:forEach>
                        </select>
                    </div>
                    <div class="col-md-2">
                        <label for="times" class="form-label">回数</label>
                        <select id="times" name="times" class="form-select">
                            <option value="">------</option>
                            <c:forEach var="i" begin="1" end="2">
                                <option value="${i}" <c:if test="${i == times}">selected</c:if>>${i}</option>
                            </c:forEach>
                        </select>
                    </div>
                    <div class="col-auto d-flex align-items-center ms-4">
                        <button type="submit" name="action" value="search" class="btn btn-primary mt-0">検索</button>
                    </div>
                </form>
            </div> <!-- コンテナの終了 -->

            <!-- 検索結果表示エリア -->
            <div class="mt-4">
                <h3>検索結果</h3>
                <c:if test="${not empty test_list}">
                    <form action="../../scoremanager/main/TestRegistExecute.action" method="post">
                        <input type="hidden" name="action" value="update">
                        <input type="hidden" name="schoolCd" value="${schoolCd}">
                        <input type="hidden" name="classNum" value="${classNum}">
                        <input type="hidden" name="subjectCd" value="${subjectCd}">
                        <input type="hidden" name="times" value="${times}">
                        <input type="hidden" name="entYear" value="${entYear}">

                        <table class="table table-striped">
                            <thead>
                                <tr>
                                    <th>入学年度</th>
                                    <th>クラス</th>
                                    <th>学生番号</th>
                                    <th>氏名</th>
                                    <th>点数</th>
                                </tr>
                            </thead>
                            <tbody>
                                <c:forEach var="test" items="${test_list}">
                                    <tr>
                                        <td>${test.student.entYear}</td>
                                        <td>${test.classNum}</td>
                                        <td>${test.student.no}</td>
                                        <td>${test.student.name}</td>
                                        <td>
                                            <input type="number" name="score_${test.student.no}" value="${test.point}" min="0" max="100" class="form-control">
                                        </td>
                                    </tr>
                                </c:forEach>
                            </tbody>
                        </table>
                        <button type="submit" class="btn btn-success">更新</button>
                    </form>
                </c:if>
                <c:if test="${empty test_list}">
                    <p>テスト結果はありません。</p>
                </c:if>
            </div>

        </section>
    </c:param>
</c:import>
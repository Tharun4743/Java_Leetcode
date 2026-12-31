# ☕ Java_Leetcode — Data Structures & Algorithms Mastery Suite

Curated algorithmic solutions and data structures implementations in Java, SQL, and Python covering arrays, strings, linked lists, trees, backtracking, greedy algorithms, and dynamic programming.

[![Java](https://img.shields.io/badge/Language-Java-ED8B00?style=flat-square&logo=openjdk&logoColor=white)](https://openjdk.org/)
[![SQL](https://img.shields.io/badge/Database-SQL-4479A1?style=flat-square&logo=postgresql&logoColor=white)](https://leetcode.com/problemset/database/)
[![Python](https://img.shields.io/badge/Language-Python-3776AB?style=flat-square&logo=python&logoColor=white)](https://www.python.org/)
[![License](https://img.shields.io/badge/License-Proprietary-DC2626?style=flat-square)](LICENSE.md)
[![Technical Report](https://img.shields.io/badge/Docs-REPORT.pdf-0284C7?style=flat-square)](REPORT.pdf)

---

## 🖼️ Visual Preview

```mermaid
flowchart LR
    Repo["Java_Leetcode Repository"] --> ProblemDirs["67 Numbered Problem Directories"]
    Repo --> RootFiles["Root Standalone Solutions & REPORT.pdf"]
    ProblemDirs --> JavaSol["Solution.java (63 Java Files)"]
    ProblemDirs --> SqlSol["Query Solutions (3 SQL Files)"]
    ProblemDirs --> PySol["Python Solution (1 File)"]
    ProblemDirs --> Notes["Per-Problem README.md Specifications"]
```

> Each problem directory pairs the original LeetCode problem statement (`README.md`) with a clean, self-contained `Solution` implementation, complemented by an overall [Technical Report](REPORT.pdf).

---

## Existing Solutions & Critical Gaps

- **Fragmented Solution Snippets**: Typical LeetCode practice repositories store raw, unorganized source files without accompanying problem statements, constraints, or examples.
- **Lack of Pattern Grouping**: Solutions are often dumped into a flat directory without consistent problem-number indexing or separation between algorithmic Java code, SQL queries, and Python scripts.
- **Missing Reference Documentation**: Standalone code files rarely include a consolidated technical summary or per-problem specification for quick interview revision.

---

## Proposed Solution

`Java_Leetcode` organizes 67 numbered LeetCode problem directories alongside root-level standalone Java practice files and a compiled [Technical Report](REPORT.pdf). Each problem folder pairs the original problem specification (`README.md`) with a self-contained `Solution` implementation in Java, SQL, or Python, enabling direct lookup by problem number and algorithmic pattern.

---

## Technical Approach & System Architecture

```mermaid
flowchart TD
    Root["Java_Leetcode Repository"] --> Dirs["67 Numbered Problem Directories"]
    Root --> Standalone["Root Standalone Java Files"]
    Root --> Report["REPORT.pdf & LICENSE.md"]
    Dirs --> Spec["Per-Problem README.md"]
    Dirs --> JavaImpl["63 Java Solution Classes"]
    Dirs --> SqlImpl["3 SQL Query Solutions"]
    Dirs --> PyImpl["1 Python Solution"]
    JavaImpl --> Patterns["Arrays, Strings, Linked Lists, Trees, Backtracking, Greedy, DP"]
```

- **Isolated Problem Modules**: Each numbered directory (`0001-two-sum` through `1800-maximum-ascending-subarray-sum`, plus `Java/Easy/0876-middle-of-the-linked-list`) encapsulates its own `README.md` and `Solution` file so solutions remain independent and easy to review.
- **Multi-Language Coverage**: Algorithmic and data-structure problems are implemented in Java, relational database problems (`0178`, `0184`, `0620`) in SQL, and string utility practice (`0709-to-lower-case.py`) in Python.

---

## Impact

- **Structured Interview Preparation**: Provides a single, indexed reference across core DSA patterns—Two Pointers, Sliding Window, Prefix Sums, Matrix Traversal, Linked Lists, Binary Trees, Backtracking, Greedy, and Dynamic Programming.
- **Immediate Context**: Pairing every solution with its problem statement and constraints eliminates context-switching when reviewing solutions.

---

## ✨ Key Features

- **Comprehensive Algorithmic Coverage**: 63 Java implementations spanning Two Pointers, Sliding Window, Prefix Sums, Matrix Traversal, Bit Manipulation, Stack/Monotonic Stack, Backtracking (`Permutations I & II`), Greedy (`Jump Game II`, `Remove K Digits`), and Dynamic Programming.
- **Linked List & Binary Tree Structures**: Dedicated pointer and recursion solutions including `Add Two Numbers`, `Merge Two Sorted Lists`, `Linked List Cycle I & II`, `Odd Even Linked List`, `Middle of the Linked List`, `Reverse Linked List`, and `Same Tree`.
- **Per-Problem Isolated Structure**: 67 numbered problem folders (`0001-two-sum` through `1800-maximum-ascending-subarray-sum`, plus `Java/Easy/0876-middle-of-the-linked-list`) paired with problem descriptions and constraints in `README.md`.
- **Relational SQL & Multi-Language Support**: Includes SQL database solutions (`Rank Scores`, `Department Highest Salary`, `Not Boring Movies`) and Python (`To Lower Case`) alongside standalone root-level Java practice files.
- **Technical Documentation**: Includes a compiled [Technical Report](REPORT.pdf) summarizing repository structure and algorithmic coverage.

---

## 🛠️ Tech Stack

| Layer | Technology | Usage in Repository |
| :--- | :--- | :--- |
| **Primary Language** | Java (`Solution` classes) | 63 algorithmic & data-structure implementations across core DSA patterns |
| **Database Queries** | SQL | 3 relational query solutions (`0178`, `0184`, `0620`) for ranking and aggregation |
| **Scripting** | Python | String manipulation solution (`0709-to-lower-case.py`) |
| **Documentation** | Markdown & PDF | Per-problem `README.md` specifications and `REPORT.pdf` technical report |
| **Editor Metadata** | VS Code (`tasks.json`) | Workspace license notification configuration |

---

## 👤 Author & Links

<table border="0" itemscope itemtype="https://schema.org/Person">
  <tr>
    <td width="130" align="center" valign="middle">
      <img src="https://github.com/Tharun4743.png" width="105" style="border-radius: 6px;" alt="Tharunkumar K — Full Stack Developer & AI Systems Engineer at V.S.B. Engineering College" title="Tharunkumar K — V.S.B. Engineering College (VSBEC)" itemprop="image" />
    </td>
    <td>
      <h3 itemprop="name">Tharunkumar K</h3>
      <p>
        <b itemprop="jobTitle">Full-Stack Systems Engineer &amp; AI/ML Developer</b> | <b>V.S.B. Engineering College (VSBEC)</b><br/>
        🎓 <b>B.Tech in Information Technology</b> — <b>V.S.B. Engineering College, Karur</b> (Batch 2024–2028)<br/>
        💼 <b>Full-Stack Engineering Intern</b> — <b>Neura Global</b> (Certificate ID: <code>NG/SIP/2026/015</code>) · <b>Software Intern</b> — <b>Infosys Springboard</b><br/>
        🏆 <b>1st Place Winner</b> — <b>Code Thugs 2K26</b> | 🥉 <b>3rd Prize</b> — <b>Neural Minds AI/ML Hackathon</b><br/>
        🇮🇳 <b>National Finalist</b> — <b>Odoo × NMIT 2026 &amp; India Innovates 2026</b> | 🚀 <b>SIH 2025 &amp; 2026 Top 50 Nominee</b>
      </p>
      <p>
        🚀 <b>Flagship Engineering Systems:</b><br/>
        • ⚡ <b>GOAT Code Editor (GOAT-CE)</b> — Real-Time Collaborative Web IDE, WebRTC Voice Mesh &amp; AI &nbsp;<a href="https://github.com/Tharun4743/GOAT-CE"><img src="https://img.shields.io/badge/Code-181717?style=flat-square&logo=github&logoColor=white" alt="Code" /></a>&nbsp;<a href="https://goatcode-editor.onrender.com"><img src="https://img.shields.io/badge/Live_Demo-10B981?style=flat-square&logo=vercel&logoColor=white" alt="Live Demo" /></a><br/>
        • 🏛️ <b>VSBEC IT Vault (TaskManager)</b> — Institutional Task Governance, Coding Sandbox &amp; LeetCode/GitHub Sync &nbsp;<a href="https://github.com/Tharun4743/taskmanager"><img src="https://img.shields.io/badge/Code-181717?style=flat-square&logo=github&logoColor=white" alt="Code" /></a>&nbsp;<a href="https://taskmanagervsbec.vercel.app/"><img src="https://img.shields.io/badge/Live_Demo-10B981?style=flat-square&logo=vercel&logoColor=white" alt="Live Demo" /></a><br/>
        <a href="https://tharunkumark4743.netlify.app/"><img src="https://img.shields.io/badge/Portfolio-0284c7?style=flat-square&logo=googlechrome&logoColor=white" alt="Portfolio" /></a>&nbsp;
        <a href="https://github.com/Tharun4743"><img src="https://img.shields.io/badge/GitHub-181717?style=flat-square&logo=github&logoColor=white" alt="GitHub" /></a>&nbsp;
        <a href="https://www.linkedin.com/in/tharunkumark4743"><img src="https://img.shields.io/badge/LinkedIn-0A66C2?style=flat-square&logo=linkedin&logoColor=white" alt="LinkedIn" /></a>&nbsp;
        <a href="https://leetcode.com/u/Tharunkumar__K/"><img src="https://img.shields.io/badge/LeetCode-FFA116?style=flat-square&logo=leetcode&logoColor=white" alt="LeetCode" /></a>&nbsp;
        <a href="mailto:tharunkumark42007@gmail.com"><img src="https://img.shields.io/badge/Email-EA4335?style=flat-square&logo=gmail&logoColor=white" alt="Email" /></a>
      </p>
    </td>
  </tr>
</table>

---

## 🔒 License

Copyright &copy; **Tharunkumar K**. All Rights Reserved.  
Governed by the [Proprietary and Strictly Restricted Software License](LICENSE.md). See also [REPORT.pdf](REPORT.pdf).

<!--
SEO & Recruiter Metadata:
Repository: Java_Leetcode (https://github.com/Tharun4743/Java_Leetcode)
Author: Tharunkumar K | B.Tech Information Technology, V.S.B. Engineering College (VSBEC), Karur
Role Alignment: Software Development Engineer (SDE), Java Backend Engineer, Algorithms & Data Structures
Core Topics: Java, Data Structures, Algorithms, LeetCode, Arrays, Strings, Linked Lists, Binary Trees, Backtracking, Greedy, Dynamic Programming, Sliding Window, Two Pointers, Prefix Sum, SQL
-->
<!---LeetCode Topics Start-->
# LeetCode Topics
## Hash Table
| Problem Name | Difficulty |
| ------- | ------- |
| [0003-longest-substring-without-repeating-characters](https://github.com/Tharun4743/Java_Leetcode/tree/main/0003-longest-substring-without-repeating-characters/) | Medium |
| [0049-group-anagrams](https://github.com/Tharun4743/Java_Leetcode/tree/main/0049-group-anagrams/) | Medium |
| [0169-majority-element](https://github.com/Tharun4743/Java_Leetcode/tree/main/0169-majority-element/) | Easy |
| [0217-contains-duplicate](https://github.com/Tharun4743/Java_Leetcode/tree/main/0217-contains-duplicate/) | Easy |
| [0767-reorganize-string](https://github.com/Tharun4743/Java_Leetcode/tree/main/0767-reorganize-string/) | Medium |
## String
| Problem Name | Difficulty |
| ------- | ------- |
| [0003-longest-substring-without-repeating-characters](https://github.com/Tharun4743/Java_Leetcode/tree/main/0003-longest-substring-without-repeating-characters/) | Medium |
| [0049-group-anagrams](https://github.com/Tharun4743/Java_Leetcode/tree/main/0049-group-anagrams/) | Medium |
| [0767-reorganize-string](https://github.com/Tharun4743/Java_Leetcode/tree/main/0767-reorganize-string/) | Medium |
## Greedy
| Problem Name | Difficulty |
| ------- | ------- |
| [0767-reorganize-string](https://github.com/Tharun4743/Java_Leetcode/tree/main/0767-reorganize-string/) | Medium |
## Sorting
| Problem Name | Difficulty |
| ------- | ------- |
| [0049-group-anagrams](https://github.com/Tharun4743/Java_Leetcode/tree/main/0049-group-anagrams/) | Medium |
| [0169-majority-element](https://github.com/Tharun4743/Java_Leetcode/tree/main/0169-majority-element/) | Easy |
| [0217-contains-duplicate](https://github.com/Tharun4743/Java_Leetcode/tree/main/0217-contains-duplicate/) | Easy |
| [0767-reorganize-string](https://github.com/Tharun4743/Java_Leetcode/tree/main/0767-reorganize-string/) | Medium |
## Heap (Priority Queue)
| Problem Name | Difficulty |
| ------- | ------- |
| [0767-reorganize-string](https://github.com/Tharun4743/Java_Leetcode/tree/main/0767-reorganize-string/) | Medium |
## Counting
| Problem Name | Difficulty |
| ------- | ------- |
| [0169-majority-element](https://github.com/Tharun4743/Java_Leetcode/tree/main/0169-majority-element/) | Easy |
| [0767-reorganize-string](https://github.com/Tharun4743/Java_Leetcode/tree/main/0767-reorganize-string/) | Medium |
## Sliding Window
| Problem Name | Difficulty |
| ------- | ------- |
| [0003-longest-substring-without-repeating-characters](https://github.com/Tharun4743/Java_Leetcode/tree/main/0003-longest-substring-without-repeating-characters/) | Medium |
## Array
| Problem Name | Difficulty |
| ------- | ------- |
| [0049-group-anagrams](https://github.com/Tharun4743/Java_Leetcode/tree/main/0049-group-anagrams/) | Medium |
| [0167-two-sum-ii-input-array-is-sorted](https://github.com/Tharun4743/Java_Leetcode/tree/main/0167-two-sum-ii-input-array-is-sorted/) | Medium |
| [0169-majority-element](https://github.com/Tharun4743/Java_Leetcode/tree/main/0169-majority-element/) | Easy |
| [0217-contains-duplicate](https://github.com/Tharun4743/Java_Leetcode/tree/main/0217-contains-duplicate/) | Easy |
## Linked List
| Problem Name | Difficulty |
| ------- | ------- |
| [0328-odd-even-linked-list](https://github.com/Tharun4743/Java_Leetcode/tree/main/0328-odd-even-linked-list/) | Medium |
## Divide and Conquer
| Problem Name | Difficulty |
| ------- | ------- |
| [0169-majority-element](https://github.com/Tharun4743/Java_Leetcode/tree/main/0169-majority-element/) | Easy |
## Boyer–Moore Majority Vote Algorithm
| Problem Name | Difficulty |
| ------- | ------- |
| [0169-majority-element](https://github.com/Tharun4743/Java_Leetcode/tree/main/0169-majority-element/) | Easy |
## Two Pointers
| Problem Name | Difficulty |
| ------- | ------- |
| [0167-two-sum-ii-input-array-is-sorted](https://github.com/Tharun4743/Java_Leetcode/tree/main/0167-two-sum-ii-input-array-is-sorted/) | Medium |
## Binary Search
| Problem Name | Difficulty |
| ------- | ------- |
| [0167-two-sum-ii-input-array-is-sorted](https://github.com/Tharun4743/Java_Leetcode/tree/main/0167-two-sum-ii-input-array-is-sorted/) | Medium |
## Database
| Problem Name | Difficulty |
| ------- | ------- |
| [0181-employees-earning-more-than-their-managers](https://github.com/Tharun4743/Java_Leetcode/tree/main/0181-employees-earning-more-than-their-managers/) | Easy |
<!---LeetCode Topics End-->
#!/usr/bin/env python3
"""扫描顶层目录，生成 docs/INDEX.md 目录索引。

用法：
    python3 scripts/generate_index.py
"""

from __future__ import annotations

from pathlib import Path

ROOT = Path(__file__).resolve().parent.parent
OUTPUT = ROOT / "docs" / "INDEX.md"

# 与 README 模块地图一致的分组；未列出的目录归入「其他」。
GROUPS: dict[str, list[str]] = {
    "数据结构与算法": [
        "ArrayList", "LinkedList", "Stack", "Queue", "Stack-Queue", "PriorityQueue",
        "BinaryTree", "Tree", "Map-Set", "Sort", "Sliding_Window", "Advance_DataStructure",
        "HD_DS", "HD_Algorithm", "OptimizationAlgorithm", "Top_200", "codetop-rush",
        "code-rush", "top200",
    ],
    "Java 基础与进阶": [
        "Enum", "File_IO", "IO_Stream", "NetWork_Programming", "Thread", "Thread1",
        "offer-tread", "myreflect", "SingleDesign", "HD_Project", "J138", "P1",
        "Preactice", "Test2", "EE_TestDemo", "jdbc",
    ],
    "计算机基础": ["hd-os", "hd-internet", "hd-database"],
    "Web、Servlet 与前端": [
        "Hello_Servlet", "Hello_Servlet2", "MessageWall", "Message_Wall", "jq-study",
        "前端代码", "Blog_System",
    ],
    "Spring 与持久层": [
        "Maven-Demo", "SpringBoot-Demo", "SpringBoot_Demo", "SpringMVC_Demo",
        "SpringWebMVC", "Mybaits_Demo2", "MybatisPlus_Demo", "TestKnei4j", "demo1",
        "demo2", "test001", "test5", "spring-blog", "spring-book",
    ],
}


def stats(directory: Path) -> tuple[int, bool, bool]:
    """返回 (Java 文件数, 是否有 pom.xml, 是否有 README)。"""
    java = sum(1 for _ in directory.rglob("*.java"))
    return java, (directory / "pom.xml").is_file(), any(
        (directory / name).is_file() for name in ("README.md", "readme.md", "README.txt")
    )


def main() -> None:
    directories = sorted(p.name for p in ROOT.iterdir() if p.is_dir() and not p.name.startswith("."))
    grouped: set[str] = {name for names in GROUPS.values() for name in names}
    rows: list[str] = []

    for group, names in GROUPS.items():
        existing = [name for name in names if name in directories]
        if not existing:
            continue
        rows.append(f"## {group}\n")
        rows.append("| 目录 | Java 文件 | 形态 | 说明 |")
        rows.append("|---|---:|---|---|")
        for name in existing:
            java, has_pom, has_readme = stats(ROOT / name)
            form = "Maven" if has_pom else "IDEA 工程"
            note = "有独立 README" if has_readme else ""
            rows.append(f"| `{name}` | {java} | {form} | {note} |")
        rows.append("")

    others = [name for name in directories if name not in grouped]
    if others:
        rows.append("## 其他\n")
        rows.append("| 目录 | Java 文件 | 形态 |")
        rows.append("|---|---:|---|")
        for name in others:
            java, has_pom, _ = stats(ROOT / name)
            rows.append(f"| `{name}` | {java} | {'Maven' if has_pom else 'IDEA 工程'} |")
        rows.append("")

    OUTPUT.parent.mkdir(parents=True, exist_ok=True)
    OUTPUT.write_text(
        "# 目录索引\n\n"
        "> 由 `scripts/generate_index.py` 生成，请勿手工编辑。"
        "新增或移动目录后重新运行脚本。\n\n" + "\n".join(rows),
        encoding="utf-8",
    )
    print(f"已生成 {OUTPUT.relative_to(ROOT)}")


if __name__ == "__main__":
    main()

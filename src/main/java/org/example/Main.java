package org.example;

//TIP 要<b>运行</b>代码，请按 <shortcut actionId="Run"/> 或
// 点击装订区域中的 <icon src="AllIcons.Actions.Execute"/> 图标。
public class Main {
    public static void main(String[] args) {
        SimpleHashMap simpleHashMap = new SimpleHashMap();
        simpleHashMap.put("城市","北京");
        simpleHashMap.put("小吃","豆汁");
        System.out.println(simpleHashMap.get("小吃"));;
    }
}
#!/bin/bash

# 编译Java程序
javac MainImproved.java

echo "测试用例1：原始样例"
echo "5 4 2
-3 2 -1 4 0
5 3 -2 6" | java MainImproved
echo "期望输出：3"
echo ""

echo "测试用例2：包含大数值"
echo "3 3 1000000000
999999999 500000000 1
1 500000000 999999999" | java MainImproved
echo "期望输出：2"
echo ""

echo "测试用例3：全负数"
echo "3 3 -10
-5 -3 -8
-2 -7 -5" | java MainImproved
echo "期望输出：2"
echo ""

echo "测试用例4：无匹配方案"
echo "3 3 100
1 2 3
4 5 6" | java MainImproved
echo "期望输出：0"
echo ""

echo "测试用例5：单个元素"
echo "1 1 10
5
5" | java MainImproved
echo "期望输出：1"
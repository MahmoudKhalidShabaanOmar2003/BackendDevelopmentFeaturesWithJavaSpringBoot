# 05)**Different Arithmetic Operations:

### 05.1)**There Are Different Arithmetic Operations In The Java Programming Language Same Like As Mathematics:

<table align="center">
  <thead>
    <tr>
      <th>Name:</th>
      <th>Meaning:</th>
      <th>Example:</th>
      <th>Result:</th>
    </tr>
  </thead>
  <tbody>
    <tr>
      <td>+</td>
      <td>Addition</td>
      <td>34 + 1</td>
      <td>35</td>
    </tr>
    <tr>
      <td>-</td>
      <td>Subtraction</td>
      <td>34.0 - 1.0</td>
      <td>33.0</td>
    </tr>
    <tr>
      <td>*</td>
      <td>Multiplication</td>
      <td>300 * 30</td>
      <td>9000</td>
    </tr>
    <tr>
      <td>/</td>
      <td>Division</td>
      <td>1.0 / 2.0</td>
      <td>0.5</td>
    </tr>
    <tr>
      <td>%</td>
      <td>Modulus<br />
      Remainder</td>
      <td>20 % 3</td>
      <td>2</td>
    </tr>
  </tbody>
  <tfoot>
    <tr>
      <td colspan="4">
        <div align="center">
          <img src="https://github.com/MahmoudKhalidShabaanOmar2003/BackendDevelopmentFeaturesWithJavaSpringBoot/blob/main/JavaProgrammingLanguage/IntroductionToJavaProgrammingLanguage/Class5/ArithmeticOperations/5-DifferentArithmeticOperationsImages/DifferentArithmeticOperations....png" width="500" />
        </div>
      </td>
    </tr>
  </tfoot>
</table>

------------------------------------------------------------------------------------------------

### 05.2)**What Is The Precdence Of The Arithmetic Operations?

  - <p align="justify"><strong>**Precdence Of Different Arithmetic Operations: </strong>It Refers To The Order , Or Priority Of Executing , Running Different Arithmetic Operation In The Java Programming Language...</p>

  - <p align="justify"><strong>There Are Different Levels Of The Precdence Of Different Arithmetic Operations In The Java Programming Language Like:</strong></p>

    - <p align="justify"><strong>**Parentheses ():</strong> It Has The Highest Order , Or Priority Evaluation , It Is Evaluated Frist , And Finally If Parentheses Are Nested , Then The Expression Inside Inner Most Pair Evaluated Frist...</p>

    - <p align="justify"><strong>**Multiplication (*) , Division (/) , And Finally Modulus (Remainder (%)): </strong> Is Evaluated Second , If They Are Several Evaluated From Left To Right Expression...</p>

    - <p align="justify"><strong>**Addition (+) , And Subtraction (-): </strong>Is Evaluated Last , If They Are Several Evaluated From Left To Right Expression...</p>

    <div align="center">
      <img src="https://github.com/MahmoudKhalidShabaanOmar2003/BackendDevelopmentFeaturesWithJavaSpringBoot/blob/main/JavaProgrammingLanguage/IntroductionToJavaProgrammingLanguage/Class5/ArithmeticOperations/5-DifferentArithmeticOperationsImages/PrecedenceOfDifferentArithmeticOperations.png" width="500" /> 
    </div>

-----------------------------------------------------------------------------------------------

### 5.3)**Different Examples About Precedence Of Arithmetic Operations:

#### Example 1)**2 + 3 * 5 

  - At The Frist Multiplication 3 By 5 => 3 * 5 = 15...
    - Then The Equation Be: 2 + 15...
  - At The End Addition 2 To 15 => 2 + 15 = 17...
  - The Final Result Is 17...

------------------------------------------------------------

#### Example 2)**(2 + 3) * 5

  - At The Frist Addition 2 To 3 => 2 + 3 = 5...
    - Then The Equation Be: 5 * 5...
  - At The End MUltiplication 5 By 5 => 5 * 5 = 25...
  - The Final Result Is 25...

--------------------------------------------------------------

#### Example 3)**2 * 5 * 5 + 3 * 5 + 7

  - At The Frist Multiplication 2 By 5 => 2 * 5 = 10...
    - Then The Equation Be: 10 * 5 + 3 * 5 + 7...
  - At The Second Multiplication 10 By 5 => 10 * 5 = 50...
    - Then The Equation Be: 50 + 3 * 5 + 7...
  - At The Third Multiplication 3 By 5 => 3 * 5 = 15...
    - Then The Equation Be: 50 + 15 + 7...
  - At The Fourth Addition 50 To 15 => 50 + 15 = 65...
    - Then The Equation Be: 65 + 7...
  - At The End Addition 65 To 7 => 65 + 7 = 72...
  - The Final Result Is 72...

------------------------------------------------------------------

#### Example 4)**1 + ( 2 * (3 + 4))

  - At The Frist Addition 3 To 4 => 3 + 4 = 7...
    - Then The Equation Be: 1 + (2 * (7))...
  - At The Second Multiplication 2 By 7 => 2 * 7 = 14...
    - Then The Equation Be: 1 + 14...
  - At The End Addition 1 To 14 => 1 + 14 = 15...
  - The Final Result Is 15...

---------------------------------------------------------------------

#### Example 5)**(5 * 2) + (9 % 4)

  - At The Frist Multiplication 5 By 2 => 5 * 2 = 10...
    - Then The Equation Be: (10) + (9 % 4)...
  - At The Second Modulus (Remainder) 9 By 4 => 9 % 4 = 1...
    - Then The Equation Be (10) + (1)...
  - At The End Addition 10 To 1 => 10 + 1 = 11...
  - The Final Result Is 11...

------------------------------------------------------------------------

### 5.4)**Data Type Of An Arithmetic Operations:

  - <strong align="justify">05.4.1)**Data Type Of Any Arithmetic Expressions Dependence Of The Data Type Of It's Operands In Your Own Java Computer Programming Codes...</strong>

  - <strong align="justify">05.4.2)**If Operators Are + (Addition) , - (Subtraction) , * (Multiplication) , / (Division) , And % (Modulus (Remainder)) , Then The Type Of An Arithmetic Expression Is:</strong>

    - <p align="justify">05.4.2.1)**Then The Result Of An Arithmetic Expression Will Be Integer Data Type If All Operands Inside The Arithmetic Operation Are Integer Data Type...</p>

    <div align="center">
      <img src="https://github.com/MahmoudKhalidShabaanOmar2003/BackendDevelopmentFeaturesWithJavaSpringBoot/blob/main/JavaProgrammingLanguage/IntroductionToJavaProgrammingLanguage/Class5/ArithmeticOperations/5-DifferentArithmeticOperationsImages/DataTypeOfIt'sOperands%20(3).png" width="300" />
    </div>

    - <p align="justify">05.4.2.2)**Then The Result Of An Arithmetic Expression Will Be Float Data Type If At Least Only One Operand With A Float Data Type , And There Is No Any Operands With A Double Data Type In The Same Arithmetic Operation...</p>

    <div align="center">
      <img src="https://github.com/MahmoudKhalidShabaanOmar2003/BackendDevelopmentFeaturesWithJavaSpringBoot/blob/main/JavaProgrammingLanguage/IntroductionToJavaProgrammingLanguage/Class5/ArithmeticOperations/5-DifferentArithmeticOperationsImages/DataTypeOfIt'sOperands%20(2).png" width="300" />
    </div>

    - <p align="justify">05.4.2.3)**Then The Result Of An Arithmetic Expression Will Be A Double Data Type If Only One Operand Is Double Data Type Without Checking Other Data Types Of Different Operands In The Same Arithmetic Expression...</p>

    <div align="center">
      <img src="https://github.com/MahmoudKhalidShabaanOmar2003/BackendDevelopmentFeaturesWithJavaSpringBoot/blob/main/JavaProgrammingLanguage/IntroductionToJavaProgrammingLanguage/Class5/ArithmeticOperations/5-DifferentArithmeticOperationsImages/DataTypeOfIt'sOperands%20(1).png" width="300" />
    </div>
------------------------------------------------------------------------------------------------    


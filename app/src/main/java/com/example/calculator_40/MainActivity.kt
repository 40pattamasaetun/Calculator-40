package com.example.calculator_40

import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {

    private lateinit var display: TextView //แสดงผลตัวแรก
    private var current = "" //ค่าที่กำลังพิมพ์อยู่
    private var operator = "" //เครื่องหมายที่เลือก
    private var firstNumber = 0.0 //ตัวเลขแรก
    private var secondNumber = 0.0 //ตัวเลขสอง
    private var result = 0.0 //เก็บผลลัพธ์ในการคำนวณ
    private var isNewOperation = true //ใช้รีเซ็ตหน้าจอ เมื่อร่วมคำนวณใหม่
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        //เชื่อม textview เข้ากับ layout
        display = findViewById(R.id.txtDisplay)

        //ปุ่มตัวเลข1-9
        val numberButton = listOf(
            R.id.btn0,
            R.id.btn1,
            R.id.btn2,
            R.id.btn3,
            R.id.btn4,
            R.id.btn5,
            R.id.btn6,
            R.id.btn7,
            R.id.btn8,
            R.id.btn9,
        )
        //กำหนด event ให้ปุ่มทุกปุ่ม
        for (id in numberButton){
            findViewById<Button>(id).setOnClickListener {
                numberClicked((it as Button).text.toString())
            }
        }
        //เชื่อมโยงปุ่มคำนวณ
        findViewById<Button>(R.id.btnAdd).setOnClickListener { operatorClicked("+") }
        findViewById<Button>(R.id.btndel).setOnClickListener { operatorClicked("-") }
        findViewById<Button>(R.id.btnMULT).setOnClickListener { operatorClicked("*") }
        findViewById<Button>(R.id.btnDiv).setOnClickListener { operatorClicked("/") }
        findViewById<Button>(R.id.btnMod).setOnClickListener { operatorClicked("%") }


        //ปุ่มพิเศษ
        findViewById<Button>(R.id.btnPM).setOnClickListener { calculateResult() }
        findViewById<Button>(R.id.btnAC).setOnClickListener { clearAll() }
        findViewById<Button>(R.id.btnjud).setOnClickListener { addDot() }
        findViewById<Button>(R.id.btnAdddel).setOnClickListener { toogleSign() }
        findViewById<Button>(R.id.btnDel).setOnClickListener { backSpace() }
    }
    //เมื่อกดปุ่มตัวเลข
    private  fun numberClicked(value: String){
        if (isNewOperation){
            display.text = ""
            isNewOperation = false
        }
        current += value
        display.text = current
    }
    private fun operatorClicked(op: String){
        if (current.isNotEmpty()){
            firstNumber = current.toDouble()
            operator = op
            current = ""
        }
    }
    //เมื่อกดปุ่มคำนวน ช
    private fun calculateResult() {
        if (current.isNotEmpty()) {
            secondNumber = current.toDouble()
            result = when (operator) {
                "+" -> firstNumber + secondNumber
                "-" -> firstNumber - secondNumber
                "*" -> firstNumber * secondNumber
                "/" -> if (secondNumber != 0.0) firstNumber / secondNumber else Double.NaN
                "%" -> if (secondNumber != 0.0) firstNumber % secondNumber else Double.NaN
                else -> 0.0
            }
            //ถ้าหารด้วย 0
            display.text = if (result.isNaN()) "Cannot divied by zero" else result.toString()
            current = result.toString()
            isNewOperation = true
        }
    }
    //ฟังก์ชั่นของปุ่ม AC(all clear)
    private fun clearAll (){
    current = ""
    operator = ""
    firstNumber = 0.0
    secondNumber = 0.0
    result = 0.0
    display.text = "0"
    isNewOperation = true
}
//ฟังชั่นเพิ่ม dot
private fun addDot(){
    if (!current.contains(".")){
        if (current.isEmpty()) current = "0" //ถ้ายังไม่มีเลข
        current += "."
        display.text = current
    }
}
//ฟังชั่นของปุ่ม toogle sing สลับค่า
private fun toogleSign(){
    if (current.isNotEmpty() && current != "0"){
        current = if (current.startsWith("-" )){
            current.substring(1)
        }else {
            "-$current"
        }
        display.text = current

    }
}
    //ฟังชั่นปุ่มลบทีละตัว
    private fun backSpace(){
        //ถ้าจอกำลังเเสดงผลลัพธ์อยู่ จะไม่ให้ลบทีละตัว
        if(isNewOperation)return

        if(current.isNotEmpty()){
            current = current.dropLast(1)//ตัดตัวสุดท้ายออก ๅ ตัว

            if(current == "-" || current.isEmpty()) {
                display.text = "0"
            }else{
                display.text = current
            }
        }
    }
}

package com.example.logbook1 // Đảm bảo tên gói này khớp với của bạn

import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {

    // Khai báo các biến View
    private lateinit var resultTextView: TextView
    private lateinit var button0: Button
    private lateinit var button1: Button
    private lateinit var button2: Button
    private lateinit var button3: Button
    private lateinit var button4: Button
    private lateinit var button5: Button
    private lateinit var button6: Button
    private lateinit var button7: Button
    private lateinit var button8: Button
    private lateinit var button9: Button
    private lateinit var buttonAdd: Button
    private lateinit var buttonSubtract: Button
    private lateinit var buttonMultiply: Button
    private lateinit var buttonDivide: Button
    private lateinit var buttonClear: Button
    private lateinit var buttonEquals: Button


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        // Gọi hàm để kết nối và cài đặt các View
        initializeViews()
        setupClickListeners()

        // Code mặc định cho Edge-to-Edge
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }

    // Hàm này kết nối các biến với ID trong XML
    private fun initializeViews() {
        resultTextView = findViewById(R.id.textView_result)

        // Các nút số
        button0 = findViewById(R.id.btn_0)
        button1 = findViewById(R.id.btn_1)
        button2 = findViewById(R.id.btn_2)
        button3 = findViewById(R.id.btn_3)
        button4 = findViewById(R.id.btn_4)
        button5 = findViewById(R.id.btn_5)
        button6 = findViewById(R.id.btn_6)
        button7 = findViewById(R.id.btn_7)
        button8 = findViewById(R.id.btn_8)
        button9 = findViewById(R.id.btn_9)

        // Các nút toán tử
        buttonAdd = findViewById(R.id.btn_cong)
        buttonSubtract = findViewById(R.id.btn_tru)
        buttonMultiply = findViewById(R.id.btn_nhan)
        buttonDivide = findViewById(R.id.btn_chia)

        // Các nút chức năng
        buttonClear = findViewById(R.id.btn_c)
        buttonEquals = findViewById(R.id.btn_bang)
    }

    // Hàm này cài đặt sự kiện click cho các nút
    private fun setupClickListeners() {

        // Hàm trợ giúp để gán sự kiện click cho các nút số
        fun setNumberClickListener(button: Button, number: String) {
            button.setOnClickListener {
                resultTextView.append(number)
            }
        }

        setNumberClickListener(button0, "0")
        setNumberClickListener(button1, "1")
        setNumberClickListener(button2, "2")
        setNumberClickListener(button3, "3")
        setNumberClickListener(button4, "4")
        setNumberClickListener(button5, "5")
        setNumberClickListener(button6, "6")
        setNumberClickListener(button7, "7")
        setNumberClickListener(button8, "8")
        setNumberClickListener(button9, "9")

        // Hàm trợ giúp để gán sự kiện click cho các nút toán tử
        fun setOperatorClickListener(button: Button, operator: String) {
            button.setOnClickListener {
                resultTextView.append(operator)
            }
        }

        setOperatorClickListener(buttonAdd, "+")
        setOperatorClickListener(buttonSubtract, "-")
        setOperatorClickListener(buttonMultiply, "*")
        setOperatorClickListener(buttonDivide, "/")

        // Sự kiện click cho nút 'C' (Clear)
        buttonClear.setOnClickListener {
            resultTextView.text = "" // Xóa sạch nội dung
        }

        // Sự kiện click cho nút '=' (Equals)
        buttonEquals.setOnClickListener {
            // Lấy chuỗi biểu thức từ TextView
            val expression = resultTextView.text.toString()
            if (expression.isEmpty()) return@setOnClickListener

            try {
                var operator = ' '
                var operatorIndex = -1

                // Tìm toán tử (+, -, *, /)
                // Bắt đầu từ 1 để bỏ qua dấu - nếu là số âm
                for (i in 1 until expression.length) {
                    val char = expression[i]
                    if (char == '+' || char == '-' || char == '*' || char == '/') {
                        operator = char
                        operatorIndex = i
                        break
                    }
                }

                // KIỂM TRA 1: Có tìm thấy toán tử không?
                if (operatorIndex == -1) {
                    resultTextView.text = "Lỗi: Không có toán tử"
                    return@setOnClickListener
                }

                // Tách chuỗi thành 2 số
                val num1String = expression.substring(0, operatorIndex)
                val num2String = expression.substring(operatorIndex + 1)

                // KIỂM TRA 2: Định dạng có hợp lệ không? (Không có số ở 2 bên)
                if (num1String.isEmpty() || num2String.isEmpty()) {
                    resultTextView.text = "Lỗi: Định dạng không hợp lệ"
                    return@setOnClickListener
                }

                // Chuyển chuỗi thành số (Double để hỗ trợ phép chia)
                val num1 = num1String.toDouble()
                val num2 = num2String.toDouble()

                var result = 0.0

                // Thực hiện phép tính
                when (operator) {
                    '+' -> result = num1 + num2
                    '-' -> result = num1 - num2
                    '*' -> result = num1 * num2
                    '/' -> {
                        // KIỂM TRA 3: (Yêu cầu) Kiểm tra đầu vào hợp lệ (chia cho 0)
                        if (num2 == 0.0) {
                            resultTextView.text = "Lỗi: Không thể chia cho 0"
                            return@setOnClickListener
                        }
                        result = num1 / num2
                    }
                }

                // Hiển thị kết quả
                resultTextView.text = result.toString()

            } catch (e: Exception) {
                // Bắt các lỗi khác, ví dụ như "5+*3" sẽ gây ra NumberFormatException
                resultTextView.text = "Lỗi"
            }
        }
    }
}
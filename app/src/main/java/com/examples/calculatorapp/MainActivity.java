package com.examples.calculatorapp;

import android.os.Bundle;
import android.view.View;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }

    String answer = "";
    int first;
    int second;
    String oper = "";

    public void btnSelect(View view) {
        TextView txtDsp = (TextView) findViewById(R.id.Dsp);
        int btnId = view.getId();
        if (btnId == R.id.button0) {
            answer = answer + "0";
            txtDsp.append("0");
        }
        if (btnId == R.id.button1) {
            answer = answer + "1";
            txtDsp.append("1");
        }
        if (btnId == R.id.button2) {
            answer = answer + "2";
            txtDsp.append("2");
        }
        if (btnId == R.id.button3) {
            answer = answer + "3";
            txtDsp.append("3");
        }
        if (btnId == R.id.button4) {
            answer = answer + "4";
            txtDsp.append("4");
        }
        if (btnId == R.id.button5) {
            answer = answer + "5";
            txtDsp.append("5");
        }
        if (btnId == R.id.button6) {
            answer = answer + "6";
            txtDsp.append("6");
        }
        if (btnId == R.id.button7) {
            answer = answer + "7";
            txtDsp.append("7");
        }
        if (btnId == R.id.button8) {
            answer = answer + "8";
            txtDsp.append("8");
        }
        if (btnId == R.id.button9) {
            answer = answer + "9";
            txtDsp.append("9");
        }

        if (btnId == R.id.buttonPlus && oper.isEmpty()) {
            if (!answer.isEmpty()) {
                first = Integer.parseInt(answer);
            }
            oper = "+";
            txtDsp.append("+");
            answer = "";
        }
        if (btnId == R.id.buttonMinus && oper.isEmpty()) {
            if (!answer.isEmpty()) {
                first = Integer.parseInt(answer);
            }
            oper = "-";
            txtDsp.append("-");
            answer = "";
        }
        if (btnId == R.id.buttonMult && oper.isEmpty()) {
            if (!answer.isEmpty()) {
                first = Integer.parseInt(answer);
            }
            oper = "*";
            txtDsp.append("*");
            answer = "";
        }
        if (btnId == R.id.buttonDiv && oper.isEmpty()) {
            if (!answer.isEmpty()) {
                first = Integer.parseInt(answer);
            }
            oper = "/";
            txtDsp.append("/");
            answer = "";
        }

        if (btnId == R.id.buttonEqual) {
            // if user type = normally without anything in first or second then app crashes
            // if (first==0 && oper.isEmpty()){
            // return;
            // }
            if (oper.isEmpty()) {
                return;
            }
            // 12*2 then press equal good but then after click oper its crashes... means
            // only one calculation is possible not many unless pressing clear
            if (answer.isEmpty()){
                return;
            }

            second = Integer.parseInt(answer);

            if (oper.isEmpty()) {

                // print(first)
                txtDsp.setText(first + "");
                first = 0;
                second = 0;
                answer = "";

                return;

            }

            if (oper.equals("+")) {
                int mathC = first + second;
//                first = mathC;
                answer = String.valueOf(mathC);
                txtDsp.setText(String.valueOf(mathC));
            } else if (oper.equals("-")) {
                int mathC = first - second;
//                first = mathC;
                answer = String.valueOf(mathC);
                txtDsp.setText(String.valueOf(mathC));
            } else if (oper.equals("*")) {
                int mathC = first * second;
//                first = mathC;
                answer = String.valueOf(mathC);
                txtDsp.setText(String.valueOf(mathC));
            } else if (oper.equals("/")) {
                if (second == 0) {
                    txtDsp.setText("Not / by 0");
                    first = 0;
                } else {
                    int mathC = first / second;
//                    first = mathC;
                    answer = String.valueOf(mathC);
                    txtDsp.setText(String.valueOf(mathC));
                }

            }

            // first=0;
            // second=0;
            // answer="";
            // oper="";
            // return;
            first=0;
            second = 0;
            oper = "";
            return;
        }

        if (btnId == R.id.buttonClear) {
            first = 0;
            second = 0;
            answer = "";
            oper = "";
            txtDsp.setText("");
            return;
        }
        if (btnId == R.id.buttonDelChr) {
            // if (first==0){
            // answer=answer.substring(0,answer.length()-1);
            // txtDsp.setText(answer);
            // }
            // else{
            // if (!answer.equals("")){
            // answer=answer.substring(0,answer.length()-1);
            // txtDsp.setText(first+""+oper+answer);
            // }
            // else if (!oper.isEmpty()){
            // oper="";
            // txtDsp.setText(first+"");
            // }
            // }

            if (!answer.isEmpty()) {
                answer = answer.substring(0, answer.length() - 1);

                if (oper.isEmpty()) {
                    txtDsp.setText(answer);
                } else {
                    txtDsp.setText(first + oper + answer);
                }
            } else if (!oper.isEmpty()) {
                oper = "";
                answer = String.valueOf(first);
                first=0;
                txtDsp.setText(answer);
            }
            return;
        }
    }
}
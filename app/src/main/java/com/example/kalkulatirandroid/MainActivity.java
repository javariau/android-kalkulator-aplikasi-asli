package com.example.kalkulatirandroid;

import android.os.Bundle;
import android.view.View;
import android.view.WindowManager;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {
    TextView txthasil,txtangka;
    String container = " ";


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
//        getWindow().addFlags(WindowManager.LayoutParams.FLAG_FULLSCREEN); (INI untuk full screen karena udah full screen duluan makanya jadi comen aja)
        txthasil = findViewById(R.id.txthasil);
        txtangka = findViewById(R.id.txtangka);


    }

    public void nol(View view){
        container = container + "0";
        txtangka.setText(container);

    }

    public void satu(View view){
        container = container + "1";
        txtangka.setText(container);

    }
    public void dua(View view){
        container = container + "2";
        txtangka.setText(container);

    }
    public void tiga(View view){
        container = container + "3";
        txtangka.setText(container);

    }
    public void empat(View view){
        container = container + "4";
        txtangka.setText(container);

    }
    public void lima(View view){
        container = container + "5";
        txtangka.setText(container);

    }
    public void enam(View view){
        container = container + "6";
        txtangka.setText(container);

    }
    public void tujuh(View view){
        container = container + "7";
        txtangka.setText(container);

    }
    public void delapan(View view){
        container = container + "8";
        txtangka.setText(container);

    }
    public void semibilan(View view){
        container = container + "9";
        txtangka.setText(container);

    }

    public void alclear(View view){
        txthasil.setText("0");
        txtangka.setText(" ");
        container = " ";

    }

    public  void plusmin(View view){
        container = "(- "+container+")";
        txtangka.setText(container);

    }
    public void dot(View view){
        container = container + ".";
        txtangka.setText(container);
    }
    public void delet(View view){
        if(container.length() > 0){
            container = container .substring(0,container.length() - 1);
            txtangka.setText(container);
        }

    }
    public void tambah(View view){
        container = container + "+";
        txtangka.setText(container);
    }
    public void kurang(View view){
        container = container + "-";
        txtangka.setText(container);
    }
    public void kali(View view){
        container = container + "*";
        txtangka.setText(container);
    }
    public void bagi(View view){
        container = container + "/";
        txtangka.setText(container);
    }
    public void modulo(View view){
        container = container + "%";
        txtangka.setText(container);
    }

    public void samadengan(View view){
        txthasil.setText(eval(container)+" ");
        container =" ";
    }
    public static double eval(final String str) {
        return new Object() {
            int pos = -1, ch;

            void nextChar() {
                ch = (++pos < str.length()) ? str.charAt(pos) : -1;
            }

            boolean eat(int charToEat) {
                while (ch == ' ') nextChar();
                if (ch == charToEat) {
                    nextChar();
                    return true;
                }
                return false;
            }

            double parse() {
                nextChar();
                double x = parseExpression();
                if (pos < str.length()) throw new RuntimeException("Unexpected: " + (char)ch);
                return x;
            }

            // Grammar:
            // expression = term | expression `+` term | expression `-` term
            // term = factor | term `*` factor | term `/` factor
            // factor = `+` factor | `-` factor | `(` expression `)` | number
            //        | functionName `(` expression `)` | functionName factor
            //        | factor `^` factor

            double parseExpression() {
                double x = parseTerm();
                for (;;) {
                    if      (eat('+')) x += parseTerm(); // addition
                    else if (eat('-')) x -= parseTerm(); // subtraction
                    else return x;
                }
            }

            double parseTerm() {
                double x = parseFactor();
                for (;;) {
                    if      (eat('*')) x *= parseFactor(); // multiplication
                    else if (eat('/')) x /= parseFactor(); // division
                    else return x;
                }
            }

            double parseFactor() {
                if (eat('+')) return +parseFactor(); // unary plus
                if (eat('-')) return -parseFactor(); // unary minus

                double x;
                int startPos = this.pos;
                if (eat('(')) { // parentheses
                    x = parseExpression();
                    if (!eat(')')) throw new RuntimeException("Missing ')'");
                } else if ((ch >= '0' && ch <= '9') || ch == '.') { // numbers
                    while ((ch >= '0' && ch <= '9') || ch == '.') nextChar();
                    x = Double.parseDouble(str.substring(startPos, this.pos));
                } else if (ch >= 'a' && ch <= 'z') { // functions
                    while (ch >= 'a' && ch <= 'z') nextChar();
                    String func = str.substring(startPos, this.pos);
                    if (eat('(')) {
                        x = parseExpression();
                        if (!eat(')')) throw new RuntimeException("Missing ')' after argument to " + func);
                    } else {
                        x = parseFactor();
                    }
                    if (func.equals("sqrt")) x = Math.sqrt(x);
                    else if (func.equals("sin")) x = Math.sin(Math.toRadians(x));
                    else if (func.equals("cos")) x = Math.cos(Math.toRadians(x));
                    else if (func.equals("tan")) x = Math.tan(Math.toRadians(x));
                    else throw new RuntimeException("Unknown function: " + func);
                } else {
                    throw new RuntimeException("Unexpected: " + (char)ch);
                }

                if (eat('^')) x = Math.pow(x, parseFactor()); // exponentiation

                return x;
            }
        }.parse();
    }
}
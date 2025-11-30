package io.github.xesam.android.button2.example;

import android.os.Bundle;
import android.view.View;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import io.github.xesam.android.button2.Button2;

/**
 * IconButton 演示页面
 * 展示IconButton组件的各种典型配置和使用场景
 */
public class MainActivity extends AppCompatActivity {

    private Button2 mButtonDynamic;
    private boolean mIsStarIcon = true;
    private Button2 buttonHorizontalSemicircle;
    private Button2 buttonHorizontalSemicircle2;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_icon_button_demo);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        initViews();
        setupClickListeners();
    }

    private void initViews() {
        // 获取所有按钮实例
        Button2 buttonTextOnly = findViewById(R.id.button_text_only);
        Button2 buttonIconOnly = findViewById(R.id.button_icon_only);
        Button2 buttonLeftIcon = findViewById(R.id.button_left_icon);
        Button2 buttonRightIcon = findViewById(R.id.button_right_icon);
        Button2 buttonTopBottomIcon = findViewById(R.id.button_top_bottom_icon);
        Button2 buttonAllSides = findViewById(R.id.button_all_sides);
        Button2 buttonCustomStyle = findViewById(R.id.button_custom_style);
        mButtonDynamic = findViewById(R.id.button_dynamic);
        Button2 buttonCircle = findViewById(R.id.button_circle);
        Button2 buttonEmptyTextTest = findViewById(R.id.button_empty_text_test);
        Button2 buttonTouchFeedbackTest = findViewById(R.id.button_touch_feedback_test);
        buttonHorizontalSemicircle = findViewById(R.id.button_horizontal_semicircle);
        buttonHorizontalSemicircle2 = findViewById(R.id.button_horizontal_semicircle2);

        // 设置基础点击事件
        setupBasicClick(buttonTextOnly, "纯文本按钮被点击");
        setupBasicClick(buttonIconOnly, "纯图标按钮被点击");
        setupBasicClick(buttonLeftIcon, "左侧图标按钮被点击");
        setupBasicClick(buttonRightIcon, "右侧图标按钮被点击");
        setupBasicClick(buttonTopBottomIcon, "上下图标按钮被点击");
        setupBasicClick(buttonAllSides, "四边图标按钮被点击");
        setupBasicClick(buttonCustomStyle, "自定义样式按钮被点击");
        setupBasicClick(buttonCircle, "圆形按钮被点击");
        setupBasicClick(buttonEmptyTextTest, "空文本测试按钮被点击");
        setupBasicClick(buttonTouchFeedbackTest, "触摸反馈测试按钮被点击");
        setupBasicClick(buttonHorizontalSemicircle, "水平半圆角按钮被点击");
        setupBasicClick(buttonHorizontalSemicircle2, "大水平半圆角按钮被点击");
    }

    private void setupBasicClick(Button2 button, final String message) {
        button.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Toast.makeText(MainActivity.this, message, Toast.LENGTH_SHORT).show();
            }
        });
    }

    private void setupClickListeners() {
        // 动态控制按钮 - 点击切换图标
        mButtonDynamic.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (mIsStarIcon) {
                    // 切换到星形图标
                    mButtonDynamic.setIconLeft(android.R.drawable.btn_star_big_on);
                    mButtonDynamic.setText("已收藏");
                    mButtonDynamic.setButtonBackgroundColor(0xFF4CAF50); // 绿色
                    Toast.makeText(MainActivity.this, "已添加到收藏", Toast.LENGTH_SHORT).show();
                } else {
                    // 切换回原始图标
                    mButtonDynamic.setIconLeft(android.R.drawable.ic_menu_view);
                    mButtonDynamic.setText("点击切换图标");
                    mButtonDynamic.setButtonBackgroundColor(0xFF3F51B5); // 蓝色
                    Toast.makeText(MainActivity.this, "图标已恢复", Toast.LENGTH_SHORT).show();
                }
                mIsStarIcon = !mIsStarIcon;
            }
        });

        // 上下图标按钮 - 点击切换图标可见性
        Button2 buttonTopBottom = findViewById(R.id.button_top_bottom_icon);
        buttonTopBottom.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Button2 button = (Button2) v;

                // 切换顶部图标的可见性
                boolean isTopVisible = button.hasIconTop();
                button.setIconTopVisible(!isTopVisible);

                String message = isTopVisible ? "顶部图标已隐藏" : "顶部图标已显示";
                Toast.makeText(MainActivity.this, message, Toast.LENGTH_SHORT).show();
            }
        });

        // 四边图标按钮 - 点击切换所有图标颜色
        Button2 buttonAllSides = findViewById(R.id.button_all_sides);
        buttonAllSides.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Button2 button = (Button2) v;

                // 随机切换按钮颜色
                int[] colors = {
                        0xFFFF9800, // 橙色
                        0xFF4CAF50, // 绿色
                        0xFF2196F3, // 蓝色
                        0xFF9C27B0, // 紫色
                        0xFFF44336  // 红色
                };

                int randomColor = colors[(int) (Math.random() * colors.length)];
                button.setButtonBackgroundColor(randomColor);

                Toast.makeText(MainActivity.this, "按钮颜色已更改", Toast.LENGTH_SHORT).show();
            }
        });

        // 自定义样式按钮 - 点击切换边框
        Button2 buttonCustomStyle = findViewById(R.id.button_custom_style);
        buttonCustomStyle.setOnClickListener(new View.OnClickListener() {
            private boolean mHasBorder = true;

            @Override
            public void onClick(View v) {
                Button2 button = (Button2) v;

                if (mHasBorder) {
                    // 移除边框
                    button.setButtonBorderWidth(0);
                    Toast.makeText(MainActivity.this, "边框已移除", Toast.LENGTH_SHORT).show();
                } else {
                    // 添加边框
                    button.setButtonBorderWidth(20);
                    Toast.makeText(MainActivity.this, "边框已添加", Toast.LENGTH_SHORT).show();
                }

                mHasBorder = !mHasBorder;
            }
        });

        // 空文本测试按钮 - 点击切换文本状态
        Button2 buttonEmptyTextTest = findViewById(R.id.button_empty_text_test);
        buttonEmptyTextTest.setOnClickListener(new View.OnClickListener() {
            private boolean mHasText = true;

            @Override
            public void onClick(View v) {
                Button2 button = (Button2) v;

                if (mHasText) {
                    // 设置空文本，TextView应该被隐藏
                    button.setText("");
                    Toast.makeText(MainActivity.this, "文本已清空，TextView已隐藏", Toast.LENGTH_SHORT).show();
                } else {
                    // 恢复文本，TextView应该显示
                    button.setText("有文本状态");
                    Toast.makeText(MainActivity.this, "文本已恢复，TextView已显示", Toast.LENGTH_SHORT).show();
                }

                mHasText = !mHasText;
            }
        });

        // 水平半圆角按钮 - 点击切换半圆角状态
        buttonHorizontalSemicircle.setOnClickListener(new View.OnClickListener() {
            private boolean mIsSemicircleEnabled = true;

            @Override
            public void onClick(View v) {
                Button2 button = (Button2) v;

                if (mIsSemicircleEnabled) {
                    // 禁用半圆角，恢复普通圆角
                    button.setEnableHorizontalSemicircle(false);
                    button.setButtonCornerRadius(20); // 设置普通圆角
                    Toast.makeText(MainActivity.this, "半圆角已禁用，使用普通圆角", Toast.LENGTH_SHORT).show();
                } else {
                    // 启用半圆角
                    button.setEnableHorizontalSemicircle(true);
                    Toast.makeText(MainActivity.this, "半圆角已启用", Toast.LENGTH_SHORT).show();
                }

                mIsSemicircleEnabled = !mIsSemicircleEnabled;
            }
        });

        // 大水平半圆角按钮 - 点击切换高度
        buttonHorizontalSemicircle2.setOnClickListener(new View.OnClickListener() {
            private boolean mIsLargeSize = true;

            @Override
            public void onClick(View v) {
                Button2 button = (Button2) v;

                if (mIsLargeSize) {
                    // 缩小尺寸
                    button.getLayoutParams().height = 40; // 设置较小高度
                    button.requestLayout();
                    Toast.makeText(MainActivity.this, "按钮高度已减小，半圆角自动调整", Toast.LENGTH_SHORT).show();
                } else {
                    // 恢复大尺寸
                    button.getLayoutParams().height = 56; // 恢复原始高度
                    button.requestLayout();
                    Toast.makeText(MainActivity.this, "按钮高度已恢复，半圆角自动调整", Toast.LENGTH_SHORT).show();
                }

                mIsLargeSize = !mIsLargeSize;
            }
        });
    }
}
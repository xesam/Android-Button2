package io.github.xesam.android.button2;

import android.animation.ArgbEvaluator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.Gravity;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.annotation.ColorInt;
import androidx.annotation.DrawableRes;
import androidx.annotation.Nullable;
import androidx.appcompat.content.res.AppCompatResources;

/**
 * IconButton - 带图标的复合按钮组件
 * 支持在按钮的上下左右四个位置配置图标，提供丰富的自定义选项
 */
public class Button2 extends LinearLayout {
    private ImageView mIconTop;
    private ImageView mIconBottom;
    private ImageView mIconLeft;
    private ImageView mIconRight;
    private TextView mTextView;
    // 属性值
    private CharSequence mText = "";
    private int mTextColor = Color.BLACK;
    private float mTextSize = 14f;

    private Drawable mIconTopDrawable;
    private Drawable mIconBottomDrawable;
    private Drawable mIconLeftDrawable;
    private Drawable mIconRightDrawable;

    private int mIconWidth = -1;
    private int mIconHeight = -1;

    private int mIconTextSpacing = 4; // dp
    private int mIconTopSpacing = -1;
    private int mIconBottomSpacing = -1;
    private int mIconLeftSpacing = -1;
    private int mIconRightSpacing = -1;

    private int mButtonBackgroundColor = Color.TRANSPARENT;
    private int mButtonBorderColor = Color.parseColor("#FF3700B3");
    private int mButtonBorderWidth = 0; // dp
    private float mButtonCornerRadius = 4f; // dp

    private boolean mIconTopVisible = true;
    private boolean mIconBottomVisible = true;
    private boolean mIconLeftVisible = true;
    private boolean mIconRightVisible = true;

    // 触摸反馈相关属性
    private boolean mEnableTouchFeedback = true;
    private int mPressedBackgroundColor = Color.TRANSPARENT;
    private float mPressedAlpha = 0.7f;
    private float mPressedScale = 0.95f;
    private int mPressedDuration = 150; // 毫秒

    // 水平半圆角相关属性
    private boolean mEnableHorizontalSemicircle = false;

    // 阴影相关属性
    private boolean mEnableShadow = false;
    private float mShadowElevation = 0f; // dp

    // 动画相关
    private static final int ANIMATION_NONE = 0;
    private static final int ANIMATION_COLOR = 1;
    private static final int ANIMATION_ALPHA = 2;
    private static final int ANIMATION_SCALE = 3;
    private static final int ANIMATION_ALL = 4;
    private int mPressedAnimationType = ANIMATION_ALPHA; // 默认使用所有动画效果

    // 状态保存
    private int mNormalBackgroundColor;
    private float mNormalAlpha = 1.0f;
    private float mNormalScale = 1.0f;

    public Button2(Context context) {
        this(context, null);
    }

    public Button2(Context context, @Nullable AttributeSet attrs) {
        this(context, attrs, 0);
    }

    public Button2(Context context, @Nullable AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        init(context, attrs);
    }

    private void init(Context context, AttributeSet attrs) {
        // 初始化视图
        initViews(context);

        // 获取自定义属性
        if (attrs != null) {
            TypedArray a = context.obtainStyledAttributes(attrs, R.styleable.AndroidButton2_Base);

            // 文本属性
            mText = a.getText(R.styleable.AndroidButton2_Base_android_text);
            if (mText == null) mText = "";
            mTextColor = a.getColor(R.styleable.AndroidButton2_Base_android_textColor, mTextColor);
            mTextSize = a.getDimension(R.styleable.AndroidButton2_Base_android_textSize,
                    TypedValue.applyDimension(TypedValue.COMPLEX_UNIT_SP, mTextSize, getResources().getDisplayMetrics()));

            // 图标属性
            mIconTopDrawable = a.getDrawable(R.styleable.AndroidButton2_Base_icon_top);
            mIconBottomDrawable = a.getDrawable(R.styleable.AndroidButton2_Base_icon_bottom);
            mIconLeftDrawable = a.getDrawable(R.styleable.AndroidButton2_Base_icon_left);
            mIconRightDrawable = a.getDrawable(R.styleable.AndroidButton2_Base_icon_right);

            // 图标尺寸
            mIconWidth = a.getDimensionPixelSize(R.styleable.AndroidButton2_Base_icon_width, -1);
            mIconHeight = a.getDimensionPixelSize(R.styleable.AndroidButton2_Base_icon_height, -1);

            // 间距属性
            mIconTextSpacing = a.getDimensionPixelSize(R.styleable.AndroidButton2_Base_icon_text_spacing,
                    (int) TypedValue.applyDimension(TypedValue.COMPLEX_UNIT_DIP, mIconTextSpacing, getResources().getDisplayMetrics()));
            mIconTopSpacing = a.getDimensionPixelSize(R.styleable.AndroidButton2_Base_icon_top_spacing, -1);
            mIconBottomSpacing = a.getDimensionPixelSize(R.styleable.AndroidButton2_Base_icon_bottom_spacing, -1);
            mIconLeftSpacing = a.getDimensionPixelSize(R.styleable.AndroidButton2_Base_icon_left_spacing, -1);
            mIconRightSpacing = a.getDimensionPixelSize(R.styleable.AndroidButton2_Base_icon_right_spacing, -1);

            // 按钮外观
            mButtonBackgroundColor = a.getColor(R.styleable.AndroidButton2_Base_button_background_color, mButtonBackgroundColor);
            mButtonBorderColor = a.getColor(R.styleable.AndroidButton2_Base_button_border_color, mButtonBorderColor);
            mButtonBorderWidth = a.getDimensionPixelSize(R.styleable.AndroidButton2_Base_button_border_width,
                    (int) TypedValue.applyDimension(TypedValue.COMPLEX_UNIT_DIP, mButtonBorderWidth, getResources().getDisplayMetrics()));
            mButtonCornerRadius = a.getDimension(R.styleable.AndroidButton2_Base_button_corner_radius,
                    TypedValue.applyDimension(TypedValue.COMPLEX_UNIT_DIP, mButtonCornerRadius, getResources().getDisplayMetrics()));

            // 可见性
            mIconTopVisible = a.getBoolean(R.styleable.AndroidButton2_Base_icon_top_visible, mIconTopVisible);
            mIconBottomVisible = a.getBoolean(R.styleable.AndroidButton2_Base_icon_bottom_visible, mIconBottomVisible);
            mIconLeftVisible = a.getBoolean(R.styleable.AndroidButton2_Base_icon_left_visible, mIconLeftVisible);
            mIconRightVisible = a.getBoolean(R.styleable.AndroidButton2_Base_icon_right_visible, mIconRightVisible);

            // 触摸反馈属性
            mEnableTouchFeedback = a.getBoolean(R.styleable.AndroidButton2_Base_enable_touch_feedback, mEnableTouchFeedback);
            mPressedBackgroundColor = a.getColor(R.styleable.AndroidButton2_Base_pressed_background_color, mPressedBackgroundColor);
            mPressedAlpha = a.getFloat(R.styleable.AndroidButton2_Base_pressed_alpha, mPressedAlpha);
            mPressedScale = a.getFloat(R.styleable.AndroidButton2_Base_pressed_scale, mPressedScale);
            mPressedDuration = a.getInt(R.styleable.AndroidButton2_Base_pressed_duration, mPressedDuration);
            mPressedAnimationType = a.getInt(R.styleable.AndroidButton2_Base_pressed_animation_type, mPressedAnimationType);

            // 水平半圆角属性
            mEnableHorizontalSemicircle = a.getBoolean(R.styleable.AndroidButton2_Base_enable_horizontal_semicircle, mEnableHorizontalSemicircle);

            // 阴影相关属性
            mEnableShadow = a.getBoolean(R.styleable.AndroidButton2_Base_enable_shadow, mEnableShadow);
            mShadowElevation = a.getDimension(R.styleable.AndroidButton2_Base_shadow_elevation,
                    TypedValue.applyDimension(TypedValue.COMPLEX_UNIT_DIP, mShadowElevation, getResources().getDisplayMetrics()));

            a.recycle();
        }

        // 应用属性到视图
        applyAttributes();

        // 设置按钮属性
        setClickable(true);
        setFocusable(true);
        updateBackground();
        initTouchFeedback();
        updateShadow();
    }

    private void initViews(Context context) {
        // 从XML布局文件加载视图结构
        inflate(context, R.layout.android_button2_base_layout, this);
        setOrientation(VERTICAL);
        setGravity(Gravity.CENTER);

        // 获取视图引用
        mIconTop = findViewById(R.id.icon_top);
        mIconLeft = findViewById(R.id.icon_left);
        mTextView = findViewById(R.id.text_view);
        mIconRight = findViewById(R.id.icon_right);
        mIconBottom = findViewById(R.id.icon_bottom);
    }

    private void applyAttributes() {
        // 应用文本属性
        mTextView.setText(mText);
        mTextView.setTextColor(mTextColor);
        mTextView.setTextSize(TypedValue.COMPLEX_UNIT_PX, mTextSize);

        // 如果文本为空，隐藏TextView
        mTextView.setVisibility(mText == null || mText.length() == 0 ? GONE : VISIBLE);

        // 应用图标
        setIconDrawable(mIconTop, mIconTopDrawable);
        setIconDrawable(mIconBottom, mIconBottomDrawable);
        setIconDrawable(mIconLeft, mIconLeftDrawable);
        setIconDrawable(mIconRight, mIconRightDrawable);

        // 应用图标尺寸
        updateIconSize();

        // 应用可见性
        updateIconVisibility();

        // 应用间距
        updateSpacing();

        // 应用内边距
    }

    private void setIconDrawable(ImageView imageView, Drawable drawable) {
        if (drawable != null) {
            imageView.setImageDrawable(drawable);
            imageView.setVisibility(VISIBLE);
        } else {
            imageView.setVisibility(GONE);
        }
    }

    private void updateIconSize() {
        int width = mIconWidth > 0 ? mIconWidth :
                (int) TypedValue.applyDimension(TypedValue.COMPLEX_UNIT_DIP, 24, getResources().getDisplayMetrics());
        int height = mIconHeight > 0 ? mIconHeight :
                (int) TypedValue.applyDimension(TypedValue.COMPLEX_UNIT_DIP, 24, getResources().getDisplayMetrics());

        ViewGroup.LayoutParams topParams = mIconTop.getLayoutParams();
        topParams.width = width;
        topParams.height = height;
        mIconTop.setLayoutParams(topParams);

        ViewGroup.LayoutParams bottomParams = mIconBottom.getLayoutParams();
        bottomParams.width = width;
        bottomParams.height = height;
        mIconBottom.setLayoutParams(bottomParams);

        ViewGroup.LayoutParams leftParams = mIconLeft.getLayoutParams();
        leftParams.width = width;
        leftParams.height = height;
        mIconLeft.setLayoutParams(leftParams);

        ViewGroup.LayoutParams rightParams = mIconRight.getLayoutParams();
        rightParams.width = width;
        rightParams.height = height;
        mIconRight.setLayoutParams(rightParams);
    }

    private void updateIconVisibility() {
        mIconTop.setVisibility(mIconTopVisible && mIconTopDrawable != null ? VISIBLE : GONE);
        mIconBottom.setVisibility(mIconBottomVisible && mIconBottomDrawable != null ? VISIBLE : GONE);
        mIconLeft.setVisibility(mIconLeftVisible && mIconLeftDrawable != null ? VISIBLE : GONE);
        mIconRight.setVisibility(mIconRightVisible && mIconRightDrawable != null ? VISIBLE : GONE);
    }

    private void updateSpacing() {
        // 获取实际使用的间距值
        int topSpacing = mIconTopSpacing >= 0 ? mIconTopSpacing : mIconTextSpacing;
        int bottomSpacing = mIconBottomSpacing >= 0 ? mIconBottomSpacing : mIconTextSpacing;
        int leftSpacing = mIconLeftSpacing >= 0 ? mIconLeftSpacing : mIconTextSpacing;
        int rightSpacing = mIconRightSpacing >= 0 ? mIconRightSpacing : mIconTextSpacing;

        // 设置顶部图标边距
        if (mIconTop.getVisibility() == VISIBLE) {
            LinearLayout.LayoutParams topParams = (LinearLayout.LayoutParams) mIconTop.getLayoutParams();
            topParams.bottomMargin = (mTextView.getVisibility() == VISIBLE) ? topSpacing : 0;
            mIconTop.setLayoutParams(topParams);
        }

        // 设置底部图标边距
        if (mIconBottom.getVisibility() == VISIBLE) {
            LinearLayout.LayoutParams bottomParams = (LinearLayout.LayoutParams) mIconBottom.getLayoutParams();
            bottomParams.topMargin = (mTextView.getVisibility() == VISIBLE) ? bottomSpacing : 0;
            mIconBottom.setLayoutParams(bottomParams);
        }

        // 设置左侧图标边距
        if (mIconLeft.getVisibility() == VISIBLE) {
            LinearLayout.LayoutParams leftParams = (LinearLayout.LayoutParams) mIconLeft.getLayoutParams();
            leftParams.rightMargin = (mTextView.getVisibility() == VISIBLE) ? leftSpacing : 0;
            mIconLeft.setLayoutParams(leftParams);
        }

        // 设置右侧图标边距
        if (mIconRight.getVisibility() == VISIBLE) {
            LinearLayout.LayoutParams rightParams = (LinearLayout.LayoutParams) mIconRight.getLayoutParams();
            rightParams.leftMargin = (mTextView.getVisibility() == VISIBLE) ? rightSpacing : 0;
            mIconRight.setLayoutParams(rightParams);
        }
    }

    private void initTouchFeedback() {
        // 保存正常状态的背景色
        mNormalBackgroundColor = mButtonBackgroundColor;
        mNormalAlpha = getAlpha();
        mNormalScale = getScaleX();

        // 只有当触摸反馈启用时才设置触摸事件
        if (mEnableTouchFeedback) {
            setOnTouchListener(new OnTouchListener() {
                @Override
                public boolean onTouch(View v, MotionEvent event) {
                    switch (event.getAction()) {
                        case MotionEvent.ACTION_DOWN:
                            startPressAnimation();
                            break;
                        case MotionEvent.ACTION_UP:
                        case MotionEvent.ACTION_CANCEL:
                            startReleaseAnimation();
                            break;
                    }
                    return false;
                }
            });
        }
    }

    private void startPressAnimation() {
        if (!mEnableTouchFeedback) return;

        // 清除之前的动画
        clearAnimation();

        // 根据动画类型创建动画
        switch (mPressedAnimationType) {
            case ANIMATION_COLOR:
                animateColor(mNormalBackgroundColor, mPressedBackgroundColor);
                break;
            case ANIMATION_ALPHA:
                animateAlpha(mNormalAlpha, mPressedAlpha);
                break;
            case ANIMATION_SCALE:
                animateScale(mNormalScale, mPressedScale);
                break;
            case ANIMATION_ALL:
                animateColor(mNormalBackgroundColor, mPressedBackgroundColor);
                animateAlpha(mNormalAlpha, mPressedAlpha);
                animateScale(mNormalScale, mPressedScale);
                break;
        }
    }

    private void startReleaseAnimation() {
        if (!mEnableTouchFeedback) return;

        // 清除之前的动画
        clearAnimation();

        // 根据动画类型创建动画
        switch (mPressedAnimationType) {
            case ANIMATION_COLOR:
                animateColor(mPressedBackgroundColor, mNormalBackgroundColor);
                break;
            case ANIMATION_ALPHA:
                animateAlpha(mPressedAlpha, mNormalAlpha);
                break;
            case ANIMATION_SCALE:
                animateScale(mPressedScale, mNormalScale);
                break;
            case ANIMATION_ALL:
                animateColor(mPressedBackgroundColor, mNormalBackgroundColor);
                animateAlpha(mPressedAlpha, mNormalAlpha);
                animateScale(mPressedScale, mNormalScale);
                break;
        }
    }

    private void animateColor(int fromColor, int toColor) {
        if (fromColor == toColor) return;

        ValueAnimator colorAnimator = ValueAnimator.ofObject(new ArgbEvaluator(), fromColor, toColor);
        colorAnimator.setDuration(mPressedDuration);
        colorAnimator.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() {
            @Override
            public void onAnimationUpdate(ValueAnimator animation) {
                int color = (int) animation.getAnimatedValue();
                setButtonBackgroundColor(color);
            }
        });
        colorAnimator.start();
    }

    private void animateAlpha(float fromAlpha, float toAlpha) {
        if (fromAlpha == toAlpha) return;

        ValueAnimator alphaAnimator = ValueAnimator.ofFloat(fromAlpha, toAlpha);
        alphaAnimator.setDuration(mPressedDuration);
        alphaAnimator.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() {
            @Override
            public void onAnimationUpdate(ValueAnimator animation) {
                float alpha = (float) animation.getAnimatedValue();
                setAlpha(alpha);
            }
        });
        alphaAnimator.start();
    }

    private void animateScale(float fromScale, float toScale) {
        if (fromScale == toScale) return;

        ValueAnimator scaleAnimator = ValueAnimator.ofFloat(fromScale, toScale);
        scaleAnimator.setDuration(mPressedDuration);
        scaleAnimator.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() {
            @Override
            public void onAnimationUpdate(ValueAnimator animation) {
                float scale = (float) animation.getAnimatedValue();
                setScaleX(scale);
                setScaleY(scale);
            }
        });
        scaleAnimator.start();
    }

    @Override
    protected void onSizeChanged(int w, int h, int oldw, int oldh) {
        super.onSizeChanged(w, h, oldw, oldh);
        // 当尺寸发生变化且启用了水平半圆角时，重新更新背景
        if (mEnableHorizontalSemicircle && h != oldh) {
            updateBackground();
        }
    }

    private void updateBackground() {
        GradientDrawable background = new GradientDrawable();
        background.setColor(mButtonBackgroundColor);
        background.setStroke(mButtonBorderWidth, mButtonBorderColor);

        if (mEnableHorizontalSemicircle) {
            // 如果启用了水平半圆角，使用高度的一半作为圆角半径
            int height = getHeight();
            if (height > 0) {
                background.setCornerRadius(height / 2f);
            } else {
                // 如果高度还未确定，使用默认圆角半径
                background.setCornerRadius(mButtonCornerRadius);
            }
        } else {
            background.setCornerRadius(mButtonCornerRadius);
        }

        setBackground(background);
        updateShadow();
    }

    private void updateShadow() {
        if (mEnableShadow) {
            // 设置阴影高度
            setElevation(mShadowElevation);
        } else {
            // 禁用阴影
            setElevation(0);
        }
    }

    // 公共方法实现
    public void setIconTop(Drawable drawable) {
        mIconTopDrawable = drawable;
        setIconDrawable(mIconTop, drawable);
        updateIconVisibility();
        updateSpacing();
    }

    public void setIconTop(@DrawableRes int resId) {
        setIconTop(AppCompatResources.getDrawable(getContext(), resId));
    }

    public void setIconBottom(Drawable drawable) {
        mIconBottomDrawable = drawable;
        setIconDrawable(mIconBottom, drawable);
        updateIconVisibility();
        updateSpacing();
    }

    public void setIconBottom(@DrawableRes int resId) {
        setIconBottom(AppCompatResources.getDrawable(getContext(), resId));
    }

    public void setIconLeft(Drawable drawable) {
        mIconLeftDrawable = drawable;
        setIconDrawable(mIconLeft, drawable);
        updateIconVisibility();
        updateSpacing();
    }

    public void setIconLeft(@DrawableRes int resId) {
        setIconLeft(AppCompatResources.getDrawable(getContext(), resId));
    }

    public void setIconRight(Drawable drawable) {
        mIconRightDrawable = drawable;
        setIconDrawable(mIconRight, drawable);
        updateIconVisibility();
        updateSpacing();
    }

    public void setIconRight(@DrawableRes int resId) {
        setIconRight(AppCompatResources.getDrawable(getContext(), resId));
    }

    public void clearAllIcons() {
        mIconTopDrawable = null;
        mIconBottomDrawable = null;
        mIconLeftDrawable = null;
        mIconRightDrawable = null;

        mIconTop.setVisibility(GONE);
        mIconBottom.setVisibility(GONE);
        mIconLeft.setVisibility(GONE);
        mIconRight.setVisibility(GONE);
    }

    public void setIconTopVisible(boolean visible) {
        mIconTopVisible = visible;
        updateIconVisibility();
        updateSpacing();
    }

    public void setIconBottomVisible(boolean visible) {
        mIconBottomVisible = visible;
        updateIconVisibility();
        updateSpacing();
    }

    public void setIconLeftVisible(boolean visible) {
        mIconLeftVisible = visible;
        updateIconVisibility();
        updateSpacing();
    }

    public void setIconRightVisible(boolean visible) {
        mIconRightVisible = visible;
        updateIconVisibility();
        updateSpacing();
    }

    public void setIconSize(int width, int height) {
        mIconWidth = width;
        mIconHeight = height;
        updateIconSize();
        updateSpacing();
    }

    public void setIconWidth(int width) {
        mIconWidth = width;
        updateIconSize();
        updateSpacing();
    }

    public void setIconHeight(int height) {
        mIconHeight = height;
        updateIconSize();
        updateSpacing();
    }

    public void setIconTextSpacing(int spacing) {
        mIconTextSpacing = spacing;
        updateSpacing();
    }

    public void setIconTopSpacing(int spacing) {
        mIconTopSpacing = spacing;
        updateSpacing();
    }

    public void setIconBottomSpacing(int spacing) {
        mIconBottomSpacing = spacing;
        updateSpacing();
    }

    public void setIconLeftSpacing(int spacing) {
        mIconLeftSpacing = spacing;
        updateSpacing();
    }

    public void setIconRightSpacing(int spacing) {
        mIconRightSpacing = spacing;
        updateSpacing();
    }

    public void setText(CharSequence text) {
        mText = text;
        mTextView.setText(text);
        // 如果文本为空，隐藏TextView
        mTextView.setVisibility(text == null || text.length() == 0 ? GONE : VISIBLE);
        // 更新间距以反映文本可见性的变化
        updateSpacing();
    }

    public void setTextColor(@ColorInt int color) {
        mTextColor = color;
        mTextView.setTextColor(color);
    }

    public void setTextSize(float size) {
        mTextSize = size;
        mTextView.setTextSize(TypedValue.COMPLEX_UNIT_PX, size);
    }

    public void setButtonBackgroundColor(@ColorInt int color) {
        mButtonBackgroundColor = color;
        updateBackground();
    }

    public void setButtonBorderColor(@ColorInt int color) {
        mButtonBorderColor = color;
        updateBackground();
    }

    public void setButtonBorderWidth(int width) {
        mButtonBorderWidth = width;
        updateBackground();
    }

    public void setButtonCornerRadius(float radius) {
        mButtonCornerRadius = radius;
        updateBackground();
    }

    public void setEnableHorizontalSemicircle(boolean enable) {
        mEnableHorizontalSemicircle = enable;
        updateBackground();
    }

    // 触摸反馈相关设置方法
    public void setEnableTouchFeedback(boolean enable) {
        mEnableTouchFeedback = enable;
        initTouchFeedback(); // 重新初始化触摸反馈
    }

    public void setPressedBackgroundColor(int color) {
        mPressedBackgroundColor = color;
    }

    public void setPressedAlpha(float alpha) {
        mPressedAlpha = alpha;
    }

    public void setPressedScale(float scale) {
        mPressedScale = scale;
    }

    public void setPressedDuration(int duration) {
        mPressedDuration = duration;
    }

    public void setPressedAnimationType(int type) {
        mPressedAnimationType = type;
    }

    // 阴影相关设置方法
    public void setEnableShadow(boolean enable) {
        mEnableShadow = enable;
        updateShadow();
    }

    public void setShadowElevation(float elevation) {
        mShadowElevation = elevation;
        updateShadow();
    }

    public void setSpacing(int icon_text_spacing) {
        setIconTextSpacing(icon_text_spacing);
    }

    // 实用方法
    public void setOnlyText(String text) {
        clearAllIcons();
        setText(text);
    }

    public void setOnlyIcon(@DrawableRes int icon_res) {
        setText("");
        clearAllIcons();
        setIconLeft(icon_res);
    }

    public boolean hasIconTop() {
        return mIconTopDrawable != null;
    }

    public boolean hasIconBottom() {
        return mIconBottomDrawable != null;
    }

    public boolean hasIconLeft() {
        return mIconLeftDrawable != null;
    }

    public boolean hasIconRight() {
        return mIconRightDrawable != null;
    }
}
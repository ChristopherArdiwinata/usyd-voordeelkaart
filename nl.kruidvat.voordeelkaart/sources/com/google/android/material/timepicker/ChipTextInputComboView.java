package com.google.android.material.timepicker;

import android.content.Context;
import android.content.res.Configuration;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Checkable;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.core.view.ViewCompat;
import com.google.android.material.chip.Chip;
import com.google.android.material.internal.v;
import com.google.android.material.internal.z;
import com.google.android.material.textfield.TextInputLayout;
import xr.g;
import xr.i;

/* JADX INFO: loaded from: classes4.dex */
class ChipTextInputComboView extends FrameLayout implements Checkable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Chip f18521a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final TextInputLayout f18522b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final EditText f18523c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private TextWatcher f18524d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private TextView f18525e;

    private class b extends v {
        private b() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
            if (TextUtils.isEmpty(editable)) {
                ChipTextInputComboView.this.f18521a.setText(ChipTextInputComboView.this.c("00"));
                return;
            }
            String strC = ChipTextInputComboView.this.c(editable);
            Chip chip = ChipTextInputComboView.this.f18521a;
            if (TextUtils.isEmpty(strC)) {
                strC = ChipTextInputComboView.this.c("00");
            }
            chip.setText(strC);
        }
    }

    public ChipTextInputComboView(@NonNull Context context) {
        this(context, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String c(CharSequence charSequence) {
        return e.a(getResources(), charSequence);
    }

    private void d() {
        this.f18523c.setImeHintLocales(getContext().getResources().getConfiguration().getLocales());
    }

    @Override // android.widget.Checkable
    public boolean isChecked() {
        return this.f18521a.isChecked();
    }

    @Override // android.view.View
    protected void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        d();
    }

    @Override // android.widget.Checkable
    public void setChecked(boolean z11) {
        this.f18521a.setChecked(z11);
        this.f18523c.setVisibility(z11 ? 0 : 4);
        this.f18521a.setVisibility(z11 ? 8 : 0);
        if (isChecked()) {
            z.o(this.f18523c, false);
        }
    }

    public void setChipDelegate(androidx.core.view.a aVar) {
        ViewCompat.j0(this.f18521a, aVar);
    }

    public void setCursorVisible(boolean z11) {
        this.f18523c.setCursorVisible(z11);
    }

    public void setHelperText(CharSequence charSequence) {
        this.f18525e.setText(charSequence);
    }

    @Override // android.view.View
    public void setOnClickListener(View.OnClickListener onClickListener) {
        this.f18521a.setOnClickListener(onClickListener);
    }

    @Override // android.view.View
    public void setTag(int i11, Object obj) {
        this.f18521a.setTag(i11, obj);
    }

    public void setText(CharSequence charSequence) {
        String strC = c(charSequence);
        this.f18521a.setText(strC);
        if (TextUtils.isEmpty(strC)) {
            return;
        }
        this.f18523c.removeTextChangedListener(this.f18524d);
        this.f18523c.setText(strC);
        this.f18523c.addTextChangedListener(this.f18524d);
    }

    @Override // android.widget.Checkable
    public void toggle() {
        this.f18521a.toggle();
    }

    public ChipTextInputComboView(@NonNull Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public ChipTextInputComboView(@NonNull Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(context);
        Chip chip = (Chip) layoutInflaterFrom.inflate(i.f87986j, (ViewGroup) this, false);
        this.f18521a = chip;
        chip.setAccessibilityClassName("android.view.View");
        TextInputLayout textInputLayout = (TextInputLayout) layoutInflaterFrom.inflate(i.f87987k, (ViewGroup) this, false);
        this.f18522b = textInputLayout;
        EditText editText = textInputLayout.getEditText();
        this.f18523c = editText;
        editText.setVisibility(4);
        b bVar = new b();
        this.f18524d = bVar;
        editText.addTextChangedListener(bVar);
        d();
        addView(chip);
        addView(textInputLayout);
        this.f18525e = (TextView) findViewById(g.f87963p);
        editText.setId(View.generateViewId());
        this.f18525e.setLabelFor(editText.getId());
        editText.setSaveEnabled(false);
        editText.setLongClickable(false);
    }
}

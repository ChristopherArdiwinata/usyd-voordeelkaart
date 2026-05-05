package androidx.preference;

import android.R;
import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Spinner;
import androidx.annotation.NonNull;
import o9.c;

/* JADX INFO: loaded from: classes3.dex */
public class DropDownPreference extends ListPreference {
    private final Context Y1;
    private final ArrayAdapter Z1;

    /* JADX INFO: renamed from: a2, reason: collision with root package name */
    private Spinner f7844a2;

    /* JADX INFO: renamed from: b2, reason: collision with root package name */
    private final AdapterView.OnItemSelectedListener f7845b2;

    public DropDownPreference(@NonNull Context context, AttributeSet attributeSet) {
        this(context, attributeSet, c.f57010c);
    }

    private void S() {
        this.Z1.clear();
        if (L() != null) {
            for (CharSequence charSequence : L()) {
                this.Z1.add(charSequence.toString());
            }
        }
    }

    @NonNull
    protected ArrayAdapter R() {
        return new ArrayAdapter(this.Y1, R.layout.simple_spinner_dropdown_item);
    }

    @Override // androidx.preference.Preference
    protected void u() {
        super.u();
        ArrayAdapter arrayAdapter = this.Z1;
        if (arrayAdapter != null) {
            arrayAdapter.notifyDataSetChanged();
        }
    }

    @Override // androidx.preference.DialogPreference, androidx.preference.Preference
    protected void w() {
        this.f7844a2.performClick();
    }

    public DropDownPreference(@NonNull Context context, AttributeSet attributeSet, int i11) {
        this(context, attributeSet, i11, 0);
    }

    public DropDownPreference(@NonNull Context context, AttributeSet attributeSet, int i11, int i12) {
        super(context, attributeSet, i11, i12);
        this.f7845b2 = new a();
        this.Y1 = context;
        this.Z1 = R();
        S();
    }

    class a implements AdapterView.OnItemSelectedListener {
        a() {
        }

        @Override // android.widget.AdapterView.OnItemSelectedListener
        public void onItemSelected(AdapterView<?> adapterView, View view, int i11, long j11) {
            if (i11 >= 0) {
                String string = DropDownPreference.this.N()[i11].toString();
                if (string.equals(DropDownPreference.this.O()) || !DropDownPreference.this.a(string)) {
                    return;
                }
                DropDownPreference.this.Q(string);
            }
        }

        @Override // android.widget.AdapterView.OnItemSelectedListener
        public void onNothingSelected(AdapterView<?> adapterView) {
        }
    }
}

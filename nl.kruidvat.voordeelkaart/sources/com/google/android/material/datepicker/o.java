package com.google.android.material.datepicker;

import android.os.Bundle;
import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import java.util.Iterator;

/* JADX INFO: compiled from: MaterialTextInputPicker.java */
/* JADX INFO: loaded from: classes4.dex */
public final class o<S> extends t<S> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f17628b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private d<S> f17629c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private com.google.android.material.datepicker.a f17630d;

    /* JADX INFO: compiled from: MaterialTextInputPicker.java */
    class a extends s<S> {
        a() {
        }

        @Override // com.google.android.material.datepicker.s
        public void a(S s11) {
            Iterator<s<S>> it = o.this.f17656a.iterator();
            while (it.hasNext()) {
                it.next().a(s11);
            }
        }
    }

    @NonNull
    static <T> o<T> v(d<T> dVar, int i11, @NonNull com.google.android.material.datepicker.a aVar) {
        o<T> oVar = new o<>();
        Bundle bundle = new Bundle();
        bundle.putInt("THEME_RES_ID_KEY", i11);
        bundle.putParcelable("DATE_SELECTOR_KEY", dVar);
        bundle.putParcelable("CALENDAR_CONSTRAINTS_KEY", aVar);
        oVar.setArguments(bundle);
        return oVar;
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (bundle == null) {
            bundle = getArguments();
        }
        this.f17628b = bundle.getInt("THEME_RES_ID_KEY");
        this.f17629c = (d) bundle.getParcelable("DATE_SELECTOR_KEY");
        this.f17630d = (com.google.android.material.datepicker.a) bundle.getParcelable("CALENDAR_CONSTRAINTS_KEY");
    }

    @Override // androidx.fragment.app.Fragment
    @NonNull
    public View onCreateView(@NonNull LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        return this.f17629c.P(layoutInflater.cloneInContext(new ContextThemeWrapper(getContext(), this.f17628b)), viewGroup, bundle, this.f17630d, new a());
    }

    @Override // androidx.fragment.app.Fragment
    public void onSaveInstanceState(@NonNull Bundle bundle) {
        super.onSaveInstanceState(bundle);
        bundle.putInt("THEME_RES_ID_KEY", this.f17628b);
        bundle.putParcelable("DATE_SELECTOR_KEY", this.f17629c);
        bundle.putParcelable("CALENDAR_CONSTRAINTS_KEY", this.f17630d);
    }
}

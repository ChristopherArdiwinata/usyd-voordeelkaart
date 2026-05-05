package vl;

import com.adyen.threeds2.R;
import kotlin.Metadata;
import l30.j0;
import ol.b0;
import ol.d0;
import ol.g;
import sl.UPIComponentState;
import wl.UPIInputData;
import z30.l;

/* JADX INFO: compiled from: UPIDelegate.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b`\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u00032\u00020\u00042\u00020\u0005J#\u0010\n\u001a\u00020\b2\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006H&¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\bH&¢\u0006\u0004\b\f\u0010\rR\u0014\u0010\u0011\u001a\u00020\u000e8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u000e0\u00128&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0016"}, d2 = {"Lvl/d;", "Lnf/e;", "Lsl/f;", "Lol/d0;", "Lol/g;", "Lol/b0;", "Lkotlin/Function1;", "Lwl/a;", "Ll30/j0;", "update", "a", "(Lz30/l;)V", "p", "()V", "Lwl/d;", "b", "()Lwl/d;", "outputData", "Li70/g;", "c", "()Li70/g;", "outputDataFlow", "upi_release"}, k = 1, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public interface d extends nf.e<UPIComponentState>, d0, g, b0 {
    void a(l<? super UPIInputData, j0> update);

    wl.d b();

    i70.g<wl.d> c();

    void p();
}

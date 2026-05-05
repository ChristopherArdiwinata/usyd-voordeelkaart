package je;

import com.adyen.threeds2.R;
import ge.BoletoComponentState;
import ke.BoletoInputData;
import ke.BoletoOutputData;
import kotlin.Metadata;
import l30.j0;
import nf.e;
import ol.b0;
import ol.d0;
import ol.g;
import z30.l;

/* JADX INFO: compiled from: BoletoDelegate.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b`\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u00032\u00020\u00042\u00020\u00052\u00020\u0006J#\u0010\u000b\u001a\u00020\t2\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u0007H&¢\u0006\u0004\b\u000b\u0010\fR\u0014\u0010\u0010\u001a\u00020\r8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0011"}, d2 = {"Lje/b;", "Lnf/e;", "Lge/b;", "Lol/d0;", "Lol/g;", "Lol/b0;", "Lol/a;", "Lkotlin/Function1;", "Lke/d;", "Ll30/j0;", "update", "a", "(Lz30/l;)V", "Lke/e;", "b", "()Lke/e;", "outputData", "boleto_release"}, k = 1, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public interface b extends e<BoletoComponentState>, d0, g, b0, ol.a {
    void a(l<? super BoletoInputData, j0> update);

    BoletoOutputData b();
}

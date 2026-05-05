package kj;

import com.adyen.threeds2.R;
import hj.PayByBankComponentState;
import i70.g;
import java.util.List;
import kotlin.Metadata;
import l30.j0;
import lj.PayByBankOutputData;
import nf.e;
import ol.b0;
import ol.d0;
import yh.IssuerModel;
import z30.l;

/* JADX INFO: compiled from: PayByBankDelegate.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b`\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u00032\u00020\u0004J\u0015\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005H&¢\u0006\u0004\b\u0007\u0010\bJ#\u0010\r\u001a\u00020\u000b2\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\tH&¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\u000bH&¢\u0006\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0016"}, d2 = {"Lkj/c;", "Lnf/e;", "Lhj/b;", "Lol/d0;", "Lol/b0;", "", "Lyh/e;", "g", "()Ljava/util/List;", "Lkotlin/Function1;", "Llj/a;", "Ll30/j0;", "update", "a", "(Lz30/l;)V", "l", "()V", "Li70/g;", "Llj/b;", "c", "()Li70/g;", "outputDataFlow", "paybybank_release"}, k = 1, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public interface c extends e<PayByBankComponentState>, d0, b0 {
    void a(l<? super lj.a, j0> update);

    g<PayByBankOutputData> c();

    List<IssuerModel> g();

    void l();
}

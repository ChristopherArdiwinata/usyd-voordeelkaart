package bh;

import ch.GiftCardInputData;
import ch.GiftCardOutputData;
import com.adyen.threeds2.R;
import kotlin.Metadata;
import l30.j0;
import nf.e;
import ol.b0;
import ol.d0;
import ol.g;
import xg.GiftCardComponentState;
import z30.l;

/* JADX INFO: compiled from: GiftCardDelegate.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bg\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u00032\u00020\u00042\u00020\u0005J#\u0010\n\u001a\u00020\b2\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006H&¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH&¢\u0006\u0004\b\r\u0010\u000eR\u0014\u0010\u0012\u001a\u00020\u000f8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u0013"}, d2 = {"Lbh/c;", "Lnf/e;", "Lxg/d;", "Lol/d0;", "Lol/g;", "Lol/b0;", "Lkotlin/Function1;", "Lch/c;", "Ll30/j0;", "update", "a", "(Lz30/l;)V", "", "C", "()Z", "Lch/d;", "b", "()Lch/d;", "outputData", "giftcard_release"}, k = 1, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public interface c extends e<GiftCardComponentState>, d0, g, b0 {
    boolean C();

    void a(l<? super GiftCardInputData, j0> update);

    GiftCardOutputData b();
}

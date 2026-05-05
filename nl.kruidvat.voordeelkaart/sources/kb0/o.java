package kb0;

import com.adyen.threeds2.R;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import kotlin.C3905q3;
import kotlin.InterfaceC3901q;
import kotlin.Metadata;

/* JADX INFO: compiled from: OrderConfirmationBanner.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a«\u0001\u0010\u0017\u001a\u00020\u00152\b\b\u0002\u0010\u0001\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\t\u001a\u00020\b2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n2\b\b\u0002\u0010\f\u001a\u00020\n2\b\b\u0002\u0010\r\u001a\u00020\n2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0011\u001a\u00020\u00102\b\b\u0002\u0010\u0013\u001a\u00020\u00122\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00150\u0014H\u0007¢\u0006\u0004\b\u0017\u0010\u0018¨\u0006\u0019"}, d2 = {"Lo4/m;", "modifier", "", OTUXParamsKeys.OT_UX_TITLE, "bannerTitle", "Lx5/e;", "bannerSubtitle", "buttonText", "Lv4/r1;", "bannerBackground", "Ll6/i;", "imageStartOffset", "textEndPadding", "imageSize", "imageBottomPadding", "buttonEndPadding", "Lz4/c;", "endImage", "", "isButtonActionAccomplished", "Lkotlin/Function0;", "Ll30/j0;", "onButtonClick", "c", "(Lo4/m;Ljava/lang/String;Ljava/lang/String;Lx5/e;Ljava/lang/String;JLl6/i;FFLl6/i;Ll6/i;Lz4/c;ZLz30/a;Lz3/q;III)V", "app_kvnProdRelease"}, k = 2, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class o {
    /* JADX WARN: Removed duplicated region for block: B:101:0x0135  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x013c  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x0155  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x015e  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x017e  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x019a  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x01a1  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x01bc  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x01d4  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x01dd  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x01e6  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x005d  */
    /* JADX WARN: Removed duplicated region for block: B:272:0x08a9  */
    /* JADX WARN: Removed duplicated region for block: B:275:0x08c7  */
    /* JADX WARN: Removed duplicated region for block: B:277:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0097  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00b5  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00ba  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00d3  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00d8  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00f1  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x00f8  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0113  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x011a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void c(o4.m r89, java.lang.String r90, java.lang.String r91, x5.e r92, java.lang.String r93, long r94, l6.i r96, float r97, float r98, l6.i r99, l6.i r100, final z4.c r101, boolean r102, final z30.a<l30.j0> r103, kotlin.InterfaceC3901q r104, final int r105, final int r106, final int r107) {
        /*
            Method dump skipped, instruction units count: 2269
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kb0.o.c(o4.m, java.lang.String, java.lang.String, x5.e, java.lang.String, long, l6.i, float, float, l6.i, l6.i, z4.c, boolean, z30.a, z3.q, int, int, int):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 d(boolean z11, z30.a aVar) {
        if (!z11) {
            aVar.invoke();
        }
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 e(o4.m mVar, String str, String str2, x5.e eVar, String str3, long j11, l6.i iVar, float f11, float f12, l6.i iVar2, l6.i iVar3, z4.c cVar, boolean z11, z30.a aVar, int i11, int i12, int i13, InterfaceC3901q interfaceC3901q, int i14) {
        c(mVar, str, str2, eVar, str3, j11, iVar, f11, f12, iVar2, iVar3, cVar, z11, aVar, interfaceC3901q, C3905q3.a(i11 | 1), C3905q3.a(i12), i13);
        return l30.j0.f45804a;
    }
}

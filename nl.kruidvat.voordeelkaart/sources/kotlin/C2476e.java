package kotlin;

import com.adyen.threeds2.R;
import kotlin.C3804c0;
import kotlin.C3905q3;
import kotlin.InterfaceC2414l;
import kotlin.InterfaceC3878m4;
import kotlin.InterfaceC3901q;
import kotlin.Metadata;
import kotlin.jvm.internal.s;
import kotlin.jvm.internal.u;
import l30.j0;
import n2.k1;
import o4.m;
import t2.x3;
import v4.f3;
import z30.p;

/* JADX INFO: renamed from: n10.e, reason: from Kotlin metadata and case insensitive filesystem */
/* JADX INFO: compiled from: PDFImage.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a'\u0010\u0006\u001a\u00020\u00052\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u0003H\u0001¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lkotlin/Function0;", "Lv4/f3;", "bitmap", "", "contentDescription", "Ll30/j0;", "a", "(Lz30/a;Ljava/lang/String;Lz3/q;II)V", "bouquet_release"}, k = 2, mv = {1, 8, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class C2476e {

    /* JADX INFO: renamed from: n10.e$a */
    /* JADX INFO: compiled from: PDFImage.kt */
    @Metadata(k = 3, mv = {1, 8, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class a extends u implements p<InterfaceC3901q, Integer, j0> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ z30.a<f3> f50413b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ String f50414c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ int f50415d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ int f50416e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        a(z30.a<? extends f3> aVar, String str, int i11, int i12) {
            super(2);
            this.f50413b = aVar;
            this.f50414c = str;
            this.f50415d = i11;
            this.f50416e = i12;
        }

        public final void a(InterfaceC3901q interfaceC3901q, int i11) {
            C2476e.a(this.f50413b, this.f50414c, interfaceC3901q, C3905q3.a(this.f50415d | 1), this.f50416e);
        }

        @Override // z30.p
        public /* bridge */ /* synthetic */ j0 invoke(InterfaceC3901q interfaceC3901q, Integer num) {
            a(interfaceC3901q, num.intValue());
            return j0.f45804a;
        }
    }

    public static final void a(z30.a<? extends f3> bitmap, String str, InterfaceC3901q interfaceC3901q, int i11, int i12) {
        int i13;
        s.i(bitmap, "bitmap");
        InterfaceC3901q interfaceC3901qJ = interfaceC3901q.j(1215942515);
        if ((i12 & 1) != 0) {
            i13 = i11 | 6;
        } else if ((i11 & 14) == 0) {
            i13 = (interfaceC3901qJ.G(bitmap) ? 4 : 2) | i11;
        } else {
            i13 = i11;
        }
        int i14 = i12 & 2;
        if (i14 != 0) {
            i13 |= 48;
        } else if ((i11 & R.styleable.AppCompatTheme_toolbarNavigationButtonStyle) == 0) {
            i13 |= interfaceC3901qJ.X(str) ? 32 : 16;
        }
        if ((i13 & 91) == 18 && interfaceC3901qJ.k()) {
            interfaceC3901qJ.N();
        } else {
            if (i14 != 0) {
                str = "";
            }
            String str2 = str;
            if (C3804c0.m()) {
                C3804c0.q(1215942515, i13, -1, "com.rizzi.bouquet.PdfImage (PDFImage.kt:10)");
            }
            k1.f(bitmap.invoke(), str2, x3.h(m.INSTANCE, 0.0f, 1, null), null, InterfaceC2414l.INSTANCE.d(), 0.0f, null, 0, interfaceC3901qJ, (i13 & R.styleable.AppCompatTheme_toolbarNavigationButtonStyle) | 24968, 232);
            if (C3804c0.m()) {
                C3804c0.p();
            }
            str = str2;
        }
        InterfaceC3878m4 interfaceC3878m4M = interfaceC3901qJ.m();
        if (interfaceC3878m4M == null) {
            return;
        }
        interfaceC3878m4M.a(new a(bitmap, str, i11, i12));
    }
}

package ee0;

import android.net.Uri;
import android.text.Html;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.Spanned;
import android.text.style.ForegroundColorSpan;
import android.text.style.ImageSpan;
import android.text.style.RelativeSizeSpan;
import android.text.style.StyleSpan;
import android.text.style.URLSpan;
import android.text.style.UnderlineSpan;
import b6.FontWeight;
import com.adyen.threeds2.R;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import java.util.ArrayList;
import java.util.List;
import kotlin.C3905q3;
import kotlin.InterfaceC3848i2;
import kotlin.InterfaceC3901q;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import v4.t1;
import x5.SpanStyle;
import x5.UrlAnnotation;
import x5.e;

/* JADX INFO: compiled from: TextUtils.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\r\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\b\u0005\u001aO\u0010\u000b\u001a\u00020\t*\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00012\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00062\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\t0\bH\u0007¢\u0006\u0004\b\u000b\u0010\f\u001a)\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e*\u0004\u0018\u00010\u00002\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\u0003¢\u0006\u0004\b\u0010\u0010\u0011\u001a'\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e*\u00020\u00122\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\u0003¢\u0006\u0004\b\u0013\u0010\u0014\u001a!\u0010\u0016\u001a\u00020\u0015*\u00020\u00122\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\u0003¢\u0006\u0004\b\u0016\u0010\u0017\u001a)\u0010\u001a\u001a\u00020\u0000*\u00020\u00002\u0016\u0010\u0019\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u000f0\u0018\"\u0004\u0018\u00010\u000f¢\u0006\u0004\b\u001a\u0010\u001b¨\u0006\u001d²\u0006\u0014\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e8\n@\nX\u008a\u008e\u0002"}, d2 = {"", "Lo4/m;", "modifier", "Lv4/r1;", OTUXParamsKeys.OT_UX_TEXT_COLOR, "hyperLinkColor", "Ll6/w;", OTUXParamsKeys.OT_UX_FONT_SIZE, "Lkotlin/Function1;", "Ll30/j0;", "openUrl", "c", "(Ljava/lang/String;Lo4/m;JJJLz30/l;Lz3/q;II)V", "hyperlinkColor", "", "", "l", "(Ljava/lang/String;JJ)Ljava/util/List;", "", "i", "(Ljava/lang/CharSequence;JJ)Ljava/util/List;", "Lx5/e;", "j", "(Ljava/lang/CharSequence;JJ)Lx5/e;", "", "args", "k", "(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;", "stringMap", "app_kvnProdRelease"}, k = 2, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class y0 {

    /* JADX INFO: compiled from: TextUtils.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.utils.TextUtilsKt$RenderHtml$1$1", f = "TextUtils.kt", l = {}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
    static final class a extends kotlin.coroutines.jvm.internal.m implements z30.p<f70.o0, Continuation<? super l30.j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f26311a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f26312b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ long f26313c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ long f26314d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ InterfaceC3848i2<List<Object>> f26315e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(String str, long j11, long j12, InterfaceC3848i2<List<Object>> interfaceC3848i2, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f26312b = str;
            this.f26313c = j11;
            this.f26314d = j12;
            this.f26315e = interfaceC3848i2;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<l30.j0> create(Object obj, Continuation<?> continuation) {
            return new a(this.f26312b, this.f26313c, this.f26314d, this.f26315e, continuation);
        }

        @Override // z30.p
        public final Object invoke(f70.o0 o0Var, Continuation<? super l30.j0> continuation) {
            return ((a) create(o0Var, continuation)).invokeSuspend(l30.j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            q30.b.f();
            if (this.f26311a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            l30.v.b(obj);
            y0.e(this.f26315e, y0.l(this.f26312b, this.f26313c, this.f26314d));
            return l30.j0.f45804a;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:142:0x02c6  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x02da  */
    /* JADX WARN: Removed duplicated region for block: B:148:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0049  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x004e  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0064  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0088  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00a3  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00bd  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00c0  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00c9  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void c(final java.lang.String r57, o4.m r58, long r59, long r61, long r63, final z30.l<? super java.lang.String, l30.j0> r65, kotlin.InterfaceC3901q r66, final int r67, final int r68) {
        /*
            Method dump skipped, instruction units count: 741
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ee0.y0.c(java.lang.String, o4.m, long, long, long, z30.l, z3.q, int, int):void");
    }

    private static final List<Object> d(InterfaceC3848i2<List<Object>> interfaceC3848i2) {
        return interfaceC3848i2.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void e(InterfaceC3848i2<List<Object>> interfaceC3848i2, List<? extends Object> list) {
        interfaceC3848i2.setValue(list);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 f(Object obj, z30.l lVar, int i11) {
        e.Range range = (e.Range) kotlin.collections.u.u0(((x5.e) obj).l(i11, i11));
        if (range != null) {
            lVar.invoke(((UrlAnnotation) range.g()).getUrl());
            lk0.a.INSTANCE.a("Annotation " + range.g(), new Object[0]);
        }
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 g(String str, o4.m mVar, long j11, long j12, long j13, z30.l lVar, int i11, int i12, InterfaceC3901q interfaceC3901q, int i13) {
        c(str, mVar, j11, j12, j13, lVar, interfaceC3901q, C3905q3.a(i11 | 1), i12);
        return l30.j0.f45804a;
    }

    public static final List<Object> i(CharSequence buildAnnotatedString, long j11, long j12) {
        l30.s sVar;
        kotlin.jvm.internal.s.i(buildAnnotatedString, "$this$buildAnnotatedString");
        SpannableString spannableStringValueOf = SpannableString.valueOf(buildAnnotatedString);
        Object[] spans = spannableStringValueOf.getSpans(0, spannableStringValueOf.length(), ImageSpan.class);
        ArrayList arrayList = new ArrayList(spans.length);
        for (Object obj : spans) {
            ImageSpan imageSpan = (ImageSpan) obj;
            arrayList.add(l30.z.a(l30.z.a(Integer.valueOf(spannableStringValueOf.getSpanStart(imageSpan)), Integer.valueOf(spannableStringValueOf.getSpanEnd(imageSpan))), imageSpan.getSource()));
        }
        ArrayList arrayList2 = new ArrayList();
        if (arrayList.isEmpty()) {
            arrayList2.add(buildAnnotatedString);
        } else {
            int i11 = 0;
            for (Object obj2 : arrayList) {
                int i12 = i11 + 1;
                if (i11 < 0) {
                    kotlin.collections.u.x();
                }
                l30.s sVar2 = (l30.s) obj2;
                l30.s sVar3 = (l30.s) sVar2.a();
                String str = (String) sVar2.b();
                int iIntValue = ((Number) sVar3.a()).intValue();
                int iIntValue2 = ((Number) sVar3.b()).intValue();
                l30.s sVar4 = (l30.s) kotlin.collections.u.v0(arrayList, i12);
                Integer num = (sVar4 == null || (sVar = (l30.s) sVar4.c()) == null) ? null : (Integer) sVar.d();
                arrayList2.add(buildAnnotatedString.subSequence(0, iIntValue));
                Uri uri = Uri.parse(str);
                kotlin.jvm.internal.s.h(uri, "parse(...)");
                arrayList2.add(uri);
                arrayList2.add(buildAnnotatedString.subSequence(iIntValue2, num != null ? num.intValue() : buildAnnotatedString.length()));
                i11 = i12;
            }
        }
        ArrayList arrayList3 = new ArrayList(kotlin.collections.u.y(arrayList2, 10));
        for (Object objM1 : arrayList2) {
            if (objM1 instanceof SpannableStringBuilder) {
                objM1 = x60.r.m1(j((CharSequence) objM1, j11, j12));
            }
            arrayList3.add(objM1);
        }
        return arrayList3;
    }

    public static final x5.e j(CharSequence buildString, long j11, long j12) {
        kotlin.jvm.internal.s.i(buildString, "$this$buildString");
        SpannableString spannableStringValueOf = SpannableString.valueOf(buildString);
        Object[] spans = spannableStringValueOf.getSpans(0, spannableStringValueOf.length(), Object.class);
        e.b bVar = new e.b(0, 1, null);
        bVar.append(spannableStringValueOf);
        kotlin.jvm.internal.s.f(spans);
        ArrayList arrayList = new ArrayList(spans.length);
        for (Object obj : spans) {
            int spanStart = spannableStringValueOf.getSpanStart(obj);
            int spanEnd = spannableStringValueOf.getSpanEnd(obj);
            if (obj instanceof StyleSpan) {
                int style = ((StyleSpan) obj).getStyle();
                if (style == 1) {
                    bVar.c(new SpanStyle(0L, 0L, FontWeight.INSTANCE.b(), null, null, null, null, 0L, null, null, null, 0L, null, null, null, null, 65531, null), spanStart, spanEnd);
                } else if (style == 2) {
                    bVar.c(new SpanStyle(0L, 0L, null, b6.z.c(b6.z.INSTANCE.a()), null, null, null, 0L, null, null, null, 0L, null, null, null, null, 65527, null), spanStart, spanEnd);
                } else if (style == 3) {
                    bVar.c(new SpanStyle(0L, 0L, FontWeight.INSTANCE.b(), b6.z.c(b6.z.INSTANCE.a()), null, null, null, 0L, null, null, null, 0L, null, null, null, null, 65523, null), spanStart, spanEnd);
                }
            } else if (obj instanceof RelativeSizeSpan) {
                float sizeChange = ((RelativeSizeSpan) obj).getSizeChange();
                l6.x.b(j11);
                bVar.c(new SpanStyle(0L, l6.x.i(l6.w.f(j11), sizeChange * l6.w.h(j11)), null, null, null, null, null, 0L, null, null, null, 0L, null, null, null, null, 65533, null), spanStart, spanEnd);
            } else if (obj instanceof URLSpan) {
                String url = ((URLSpan) obj).getURL();
                kotlin.jvm.internal.s.h(url, "getURL(...)");
                bVar.d(new UrlAnnotation(url), spanStart, spanEnd);
                bVar.c(new SpanStyle(j12, 0L, null, null, null, null, null, 0L, null, null, null, 0L, i6.k.INSTANCE.d(), null, null, null, 61438, null), spanStart, spanEnd);
            } else if (obj instanceof UnderlineSpan) {
                bVar.c(new SpanStyle(0L, 0L, null, null, null, null, null, 0L, null, null, null, 0L, i6.k.INSTANCE.d(), null, null, null, 61439, null), spanStart, spanEnd);
            } else if (obj instanceof ForegroundColorSpan) {
                bVar.c(new SpanStyle(t1.b(((ForegroundColorSpan) obj).getForegroundColor()), 0L, null, null, null, null, null, 0L, null, null, null, 0L, null, null, null, null, 65534, null), spanStart, spanEnd);
            }
            arrayList.add(l30.j0.f45804a);
        }
        return bVar.r();
    }

    public static final String k(String str, Object... args) {
        kotlin.jvm.internal.s.i(str, "<this>");
        kotlin.jvm.internal.s.i(args, "args");
        int length = args.length;
        int i11 = 0;
        String strP = str;
        int i12 = 0;
        while (i11 < length) {
            strP = x60.r.P(strP, "{" + i12 + "}", String.valueOf(args[i11]), false, 4, null);
            i11++;
            i12++;
        }
        return strP;
    }

    public static final List<Object> l(String str, long j11, long j12) {
        if (str == null || str.length() == 0) {
            return kotlin.collections.u.n();
        }
        Spanned spannedFromHtml = Html.fromHtml(yi0.a.c(str).C1().toString(), 0);
        try {
            kotlin.jvm.internal.s.f(spannedFromHtml);
            return i(spannedFromHtml, j11, j12);
        } catch (Exception unused) {
            kotlin.jvm.internal.s.f(spannedFromHtml);
            return kotlin.collections.u.e(j(spannedFromHtml, j11, j12));
        }
    }
}

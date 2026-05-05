package kc0;

import com.adyen.threeds2.R;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import com.ovolab.asw.consumer2.forms.models.Field;
import com.ovolab.asw.consumer2.forms.models.FormError;
import com.ovolab.asw.consumer2.forms.models.Label;
import com.ovolab.asw.consumer2.forms.models.constraint.FieldType;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.C3804c0;
import kotlin.C3905q3;
import kotlin.InterfaceC3901q;
import kotlin.InterfaceC3928t5;
import kotlin.Metadata;
import kotlin.Tooltip;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: FormFieldsRenderer.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000n\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010%\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010$\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0002\u001aõ\u0002\u0010#\u001a\u00020\u001d2\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00052(\b\u0002\u0010\u000b\u001a\"\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\t\u0018\u00010\bj\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\t\u0018\u0001`\n2\u000e\b\u0002\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u00002\u0012\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u000f0\u000e2\u0016\b\u0002\u0010\u0013\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u00112\u0016\b\u0002\u0010\u0014\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00112\u0016\b\u0002\u0010\u0015\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00112\u0010\b\u0002\u0010\u0017\u001a\n\u0012\u0004\u0012\u00020\u0016\u0018\u00010\u00002\u0016\b\u0002\u0010\u0018\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00112\u0016\b\u0002\u0010\u001a\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0019\u0018\u00010\u00112\u0014\b\u0002\u0010\u001e\u001a\u000e\u0012\u0004\u0012\u00020\u001c\u0012\u0004\u0012\u00020\u001d0\u001b2\u001a\b\u0002\u0010 \u001a\u0014\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u001d0\u001f2\u0014\b\u0002\u0010!\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u001d0\u001b2\u0014\b\u0002\u0010\"\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u001d0\u001bH\u0007¢\u0006\u0004\b#\u0010$\u001a'\u0010&\u001a\b\u0012\u0004\u0012\u00020\u00050\u0000*\b\u0012\u0004\u0012\u00020\f0\u00002\u0006\u0010%\u001a\u00020\u0001H\u0003¢\u0006\u0004\b&\u0010'¨\u0006*²\u0006\f\u0010)\u001a\u00020(8\nX\u008a\u0084\u0002"}, d2 = {"", "Lcom/ovolab/asw/consumer2/forms/models/Field;", "fields", "Lo4/m;", "modifier", "", OTUXParamsKeys.OT_UX_TITLE, "subtitle", "Ljava/util/HashMap;", "Lkc0/l1;", "Lkotlin/collections/HashMap;", "customProperties", "Lcom/ovolab/asw/consumer2/forms/models/FormError;", "errors", "", "", "updatedData", "", "", "fieldWeights", "fieldSubtitles", "fieldDescriptions", "Lkc0/b;", "fieldErrorsBanners", "fieldPrefixes", "Lp4/x;", "fieldContentTypes", "Lkotlin/Function1;", "Ltb0/kh;", "Ll30/j0;", "onTooltip", "Lkotlin/Function2;", "onValueChange", "onClickLink", "onFieldLostFocus", "y", "(Ljava/util/List;Lo4/m;Ljava/lang/String;Ljava/lang/String;Ljava/util/HashMap;Ljava/util/List;Ljava/util/Map;Ljava/util/Map;Ljava/util/Map;Ljava/util/Map;Ljava/util/List;Ljava/util/Map;Ljava/util/Map;Lz30/l;Lz30/p;Lz30/l;Lz30/l;Lz3/q;III)V", "field", "Z", "(Ljava/util/List;Lcom/ovolab/asw/consumer2/forms/models/Field;Lz3/q;I)Ljava/util/List;", "", "isKeyboardOpened", "app_kvnProdRelease"}, k = 2, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class j0 {

    /* JADX INFO: compiled from: FormFieldsRenderer.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.form.FormFieldsRendererKt$FormFieldsRenderer$5$3$1$1", f = "FormFieldsRenderer.kt", l = {}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
    static final class a extends kotlin.coroutines.jvm.internal.m implements z30.p<f70.o0, Continuation<? super l30.j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f44074a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ t4.o f44075b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ InterfaceC3928t5<Boolean> f44076c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(t4.o oVar, InterfaceC3928t5<Boolean> interfaceC3928t5, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f44075b = oVar;
            this.f44076c = interfaceC3928t5;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<l30.j0> create(Object obj, Continuation<?> continuation) {
            return new a(this.f44075b, this.f44076c, continuation);
        }

        @Override // z30.p
        public final Object invoke(f70.o0 o0Var, Continuation<? super l30.j0> continuation) {
            return ((a) create(o0Var, continuation)).invokeSuspend(l30.j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            q30.b.f();
            if (this.f44074a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            l30.v.b(obj);
            if (!j0.F(this.f44076c)) {
                t4.o.A(this.f44075b, false, 1, null);
            }
            return l30.j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: FormFieldsRenderer.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f44077a;

        static {
            int[] iArr = new int[FieldType.values().length];
            try {
                iArr[FieldType.PASSWORD.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[FieldType.TEXT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[FieldType.NUMBER.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[FieldType.DATE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[FieldType.RADIO.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[FieldType.TOGGLER.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[FieldType.CHECKBOX.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[FieldType.SELECT.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr[FieldType.HIDDEN.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr[FieldType.CALENDAR.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr[FieldType.FILE.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                iArr[FieldType.FORM.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                iArr[FieldType.LOYALTY_CARD.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                iArr[FieldType.MULTIVALUE_TOGGLER.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                iArr[FieldType.PHONE_NUMBER.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                iArr[FieldType.PIN_CODE.ordinal()] = 16;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                iArr[FieldType.RATING.ordinal()] = 17;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                iArr[FieldType.TEXT_AREA.ordinal()] = 18;
            } catch (NoSuchFieldError unused18) {
            }
            try {
                iArr[FieldType.TIME.ordinal()] = 19;
            } catch (NoSuchFieldError unused19) {
            }
            try {
                iArr[FieldType.DISCLAIMER.ordinal()] = 20;
            } catch (NoSuchFieldError unused20) {
            }
            try {
                iArr[FieldType.SELECT_SEARCH.ordinal()] = 21;
            } catch (NoSuchFieldError unused21) {
            }
            f44077a = iArr;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 A(Field field, Object obj) {
        kotlin.jvm.internal.s.i(field, "<unused var>");
        kotlin.jvm.internal.s.i(obj, "<unused var>");
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 B(String it) {
        kotlin.jvm.internal.s.i(it, "it");
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 C(Field field) {
        kotlin.jvm.internal.s.i(field, "<unused var>");
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:154:0x0772 A[PHI: r1
      0x0772: PHI (r1v46 java.lang.Boolean) = (r1v39 java.lang.Boolean), (r1v48 java.lang.Boolean) binds: [B:159:0x0784, B:153:0x0770] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:174:0x07db A[PHI: r1
      0x07db: PHI (r1v32 java.lang.Boolean) = (r1v25 java.lang.Boolean), (r1v34 java.lang.Boolean) binds: [B:179:0x07ed, B:173:0x07d9] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:220:0x08f7  */
    /* JADX WARN: Removed duplicated region for block: B:222:0x08ff  */
    /* JADX WARN: Removed duplicated region for block: B:227:0x0922  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final l30.j0 D(java.lang.String r106, java.lang.String r107, java.util.List r108, java.util.Map r109, java.util.List r110, java.util.Map r111, java.util.Map r112, java.util.List r113, java.util.Map r114, final z30.p r115, final z30.l r116, java.util.Map r117, final z30.l r118, z30.l r119, java.util.Map r120, t2.p1 r121, kotlin.InterfaceC3901q r122, int r123) {
        /*
            Method dump skipped, instruction units count: 3730
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kc0.j0.D(java.lang.String, java.lang.String, java.util.List, java.util.Map, java.util.List, java.util.Map, java.util.Map, java.util.List, java.util.Map, z30.p, z30.l, java.util.Map, z30.l, z30.l, java.util.Map, t2.p1, z3.q, int):l30.j0");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 E(u5.i0 semantics) {
        kotlin.jvm.internal.s.i(semantics, "$this$semantics");
        u5.g0.r(semantics);
        u5.g0.F0(semantics, -5.0f);
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean F(InterfaceC3928t5<Boolean> interfaceC3928t5) {
        return interfaceC3928t5.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 G(FormFieldDescriptor formFieldDescriptor, z30.l lVar) {
        Tooltip tooltipD = formFieldDescriptor.d();
        if (tooltipD != null) {
            lVar.invoke(tooltipD);
        }
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 H(z30.l lVar, Field field, t4.k0 it) {
        kotlin.jvm.internal.s.i(it, "it");
        if (!it.a()) {
            lVar.invoke(field);
        }
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 I(z30.p pVar, Field field, String text, Object obj) {
        kotlin.jvm.internal.s.i(text, "text");
        kotlin.jvm.internal.s.i(obj, "<unused var>");
        pVar.invoke(field, text);
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 J(FormFieldDescriptor formFieldDescriptor, z30.l lVar) {
        Tooltip tooltipD = formFieldDescriptor.d();
        if (tooltipD != null) {
            lVar.invoke(tooltipD);
        }
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 K(z30.l lVar, Field field, t4.k0 it) {
        kotlin.jvm.internal.s.i(it, "it");
        if (!it.a()) {
            lVar.invoke(field);
        }
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 L(z30.p pVar, Field field, String text, Object obj) {
        kotlin.jvm.internal.s.i(text, "text");
        kotlin.jvm.internal.s.i(obj, "<unused var>");
        pVar.invoke(field, x60.r.P(text, ",", ".", false, 4, null));
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 M(FormFieldDescriptor formFieldDescriptor, z30.l lVar) {
        Tooltip tooltipD = formFieldDescriptor.d();
        if (tooltipD != null) {
            lVar.invoke(tooltipD);
        }
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 N(FormFieldDescriptor formFieldDescriptor, z30.l lVar) {
        Tooltip tooltipD = formFieldDescriptor.d();
        if (tooltipD != null) {
            lVar.invoke(tooltipD);
        }
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 O(z30.p pVar, Field field, String date) {
        kotlin.jvm.internal.s.i(date, "date");
        pVar.invoke(field, date);
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 P(z30.p pVar, Field field, Label option) {
        kotlin.jvm.internal.s.i(option, "option");
        pVar.invoke(field, option.getName());
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 Q(FormFieldDescriptor formFieldDescriptor, z30.l lVar) {
        Tooltip tooltipD = formFieldDescriptor.d();
        if (tooltipD != null) {
            lVar.invoke(tooltipD);
        }
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 R(z30.p pVar, FormFieldDescriptor formFieldDescriptor, boolean z11) {
        pVar.invoke(formFieldDescriptor.getField(), Boolean.valueOf(z11));
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 S(z30.p pVar, FormFieldDescriptor formFieldDescriptor, boolean z11) {
        pVar.invoke(formFieldDescriptor.getField(), Boolean.valueOf(z11));
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 T(z30.p pVar, Field field, Label option) {
        kotlin.jvm.internal.s.i(option, "option");
        pVar.invoke(field, option.getName());
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 U(FormFieldDescriptor formFieldDescriptor, z30.l lVar) {
        Tooltip tooltipD = formFieldDescriptor.d();
        if (tooltipD != null) {
            lVar.invoke(tooltipD);
        }
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 V(u5.i0 semantics) {
        kotlin.jvm.internal.s.i(semantics, "$this$semantics");
        u5.g0.r(semantics);
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 W(z30.p pVar, Field field, String text) {
        kotlin.jvm.internal.s.i(text, "text");
        pVar.invoke(field, text);
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 X(List list, o4.m mVar, String str, String str2, HashMap map, List list2, Map map2, Map map3, Map map4, Map map5, List list3, Map map6, Map map7, z30.l lVar, z30.p pVar, z30.l lVar2, z30.l lVar3, int i11, int i12, int i13, InterfaceC3901q interfaceC3901q, int i14) {
        y(list, mVar, str, str2, map, list2, map2, map3, map4, map5, list3, map6, map7, lVar, pVar, lVar2, lVar3, interfaceC3901q, C3905q3.a(i11 | 1), C3905q3.a(i12), i13);
        return l30.j0.f45804a;
    }

    private static final List<String> Z(List<FormError> list, Field field, InterfaceC3901q interfaceC3901q, int i11) {
        if (C3804c0.m()) {
            C3804c0.q(-150966638, i11, -1, "nl.kruidvat.customer.app.ui.form.filterByField (FormFieldsRenderer.kt:428)");
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            FormError formError = (FormError) obj;
            if (kotlin.jvm.internal.s.e(formError.getFieldName(), field.getName()) && formError.getViolated()) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            String message = ((FormError) it.next()).getMessage();
            if (message != null) {
                arrayList2.add(message);
            }
        }
        if (C3804c0.m()) {
            C3804c0.p();
        }
        return arrayList2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:104:0x0148  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x014f  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x016e  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x0171  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x0193  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x0196  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x01b5  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x01bc  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x01d8  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x01dd  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x01f2  */
    /* JADX WARN: Removed duplicated region for block: B:160:0x01f7  */
    /* JADX WARN: Removed duplicated region for block: B:168:0x0214  */
    /* JADX WARN: Removed duplicated region for block: B:172:0x0220  */
    /* JADX WARN: Removed duplicated region for block: B:175:0x0229  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x004e  */
    /* JADX WARN: Removed duplicated region for block: B:244:0x038f  */
    /* JADX WARN: Removed duplicated region for block: B:247:0x03b2  */
    /* JADX WARN: Removed duplicated region for block: B:249:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0053  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x006e  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0073  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0090  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0095  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00b2  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00c5  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00ca  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00e3  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x00e8  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0101  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0108  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0121  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0128  */
    /* JADX WARN: Type inference failed for: r11v2 */
    /* JADX WARN: Type inference failed for: r11v3, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r11v8 */
    /* JADX WARN: Type inference failed for: r5v11 */
    /* JADX WARN: Type inference failed for: r5v8 */
    /* JADX WARN: Type inference failed for: r5v9, types: [java.util.List] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void y(final java.util.List<com.ovolab.asw.consumer2.forms.models.Field> r39, o4.m r40, java.lang.String r41, java.lang.String r42, java.util.HashMap<java.lang.String, kc0.KVFormCustomProperties> r43, java.util.List<com.ovolab.asw.consumer2.forms.models.FormError> r44, final java.util.Map<java.lang.String, java.lang.Object> r45, java.util.Map<java.lang.String, java.lang.Float> r46, java.util.Map<java.lang.String, java.lang.String> r47, java.util.Map<java.lang.String, java.lang.String> r48, java.util.List<kc0.FieldError> r49, java.util.Map<java.lang.String, java.lang.String> r50, java.util.Map<java.lang.String, ? extends p4.x> r51, z30.l<? super kotlin.Tooltip, l30.j0> r52, z30.p<? super com.ovolab.asw.consumer2.forms.models.Field, java.lang.Object, l30.j0> r53, z30.l<? super java.lang.String, l30.j0> r54, z30.l<? super com.ovolab.asw.consumer2.forms.models.Field, l30.j0> r55, kotlin.InterfaceC3901q r56, final int r57, final int r58, final int r59) {
        /*
            Method dump skipped, instruction units count: 970
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kc0.j0.y(java.util.List, o4.m, java.lang.String, java.lang.String, java.util.HashMap, java.util.List, java.util.Map, java.util.Map, java.util.Map, java.util.Map, java.util.List, java.util.Map, java.util.Map, z30.l, z30.p, z30.l, z30.l, z3.q, int, int, int):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 z(Tooltip tooltip) {
        kotlin.jvm.internal.s.i(tooltip, "<unused var>");
        return l30.j0.f45804a;
    }
}

package kotlin;

import com.adyen.threeds2.R;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import java.util.List;
import kotlin.AbstractC2444s1;
import kotlin.AbstractC3554wb;
import kotlin.C2387e0;
import kotlin.InterfaceC2451u0;
import kotlin.InterfaceC2454v;
import kotlin.InterfaceC2455v0;
import kotlin.InterfaceC2457w;
import kotlin.InterfaceC2458w0;
import kotlin.InterfaceC2461x0;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.n0;
import kotlin.jvm.internal.s;
import l30.j0;
import l6.d;
import l6.e;
import l6.i;
import l6.u;
import n6.b;
import n6.c;
import o30.a;
import t2.e3;
import t2.h3;
import u4.k;
import w3.l1;
import w3.p1;
import w3.q2;
import z30.l;
import z30.p;

/* JADX INFO: renamed from: v3.w5, reason: case insensitive filesystem */
/* JADX INFO: compiled from: OutlinedTextField.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u008e\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\r\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0011\b\u0002\u0018\u00002\u00020\u0001BC\u0012\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011JC\u0010\u001a\u001a\u00020\u0016*\u00020\u00122\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00140\u00132\u0006\u0010\u0017\u001a\u00020\u00162\u0018\u0010\u0019\u001a\u0014\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u00160\u0018H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJC\u0010\u001d\u001a\u00020\u0016*\u00020\u00122\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00140\u00132\u0006\u0010\u001c\u001a\u00020\u00162\u0018\u0010\u0019\u001a\u0014\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u00160\u0018H\u0002¢\u0006\u0004\b\u001d\u0010\u001bJ[\u0010)\u001a\u00020\u0016*\u00020\u001e2\u0006\u0010\u001f\u001a\u00020\u00162\u0006\u0010 \u001a\u00020\u00162\u0006\u0010!\u001a\u00020\u00162\u0006\u0010\"\u001a\u00020\u00162\u0006\u0010#\u001a\u00020\u00162\u0006\u0010$\u001a\u00020\u00162\u0006\u0010%\u001a\u00020\u00162\u0006\u0010'\u001a\u00020&2\u0006\u0010\u000b\u001a\u00020(H\u0002¢\u0006\u0004\b)\u0010*Jk\u00104\u001a\u00020\u0016*\u00020\u001e2\u0006\u0010+\u001a\u00020\u00162\u0006\u0010,\u001a\u00020\u00162\u0006\u0010-\u001a\u00020\u00162\u0006\u0010.\u001a\u00020\u00162\u0006\u0010/\u001a\u00020\u00162\u0006\u00100\u001a\u00020\u00162\u0006\u00101\u001a\u00020\u00162\u0006\u00102\u001a\u00020\u00162\u0006\u0010'\u001a\u00020&2\u0006\u00103\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020(H\u0002¢\u0006\u0004\b4\u00105J¡\u0001\u0010F\u001a\u00020\u0004*\u0002062\u0006\u00107\u001a\u00020\u00162\u0006\u0010\u001c\u001a\u00020\u00162\b\u00109\u001a\u0004\u0018\u0001082\b\u0010:\u001a\u0004\u0018\u0001082\b\u0010;\u001a\u0004\u0018\u0001082\b\u0010<\u001a\u0004\u0018\u0001082\u0006\u0010=\u001a\u0002082\b\u0010>\u001a\u0004\u0018\u0001082\b\u0010?\u001a\u0004\u0018\u0001082\u0006\u0010@\u001a\u0002082\b\u0010A\u001a\u0004\u0018\u0001082\u0006\u0010B\u001a\u00020(2\u0006\u0010D\u001a\u00020C2\u0006\u00103\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020(2\u0006\u0010E\u001a\u00020(H\u0002¢\u0006\u0004\bF\u0010GJ)\u0010K\u001a\u00020J*\u00020H2\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020I0\u00132\u0006\u0010'\u001a\u00020&H\u0016¢\u0006\u0004\bK\u0010LJ)\u0010M\u001a\u00020\u0016*\u00020\u00122\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00140\u00132\u0006\u0010\u001c\u001a\u00020\u0016H\u0016¢\u0006\u0004\bM\u0010NJ)\u0010O\u001a\u00020\u0016*\u00020\u00122\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00140\u00132\u0006\u0010\u001c\u001a\u00020\u0016H\u0016¢\u0006\u0004\bO\u0010NJ)\u0010P\u001a\u00020\u0016*\u00020\u00122\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00140\u00132\u0006\u0010\u0017\u001a\u00020\u0016H\u0016¢\u0006\u0004\bP\u0010NJ)\u0010Q\u001a\u00020\u0016*\u00020\u00122\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00140\u00132\u0006\u0010\u0017\u001a\u00020\u0016H\u0016¢\u0006\u0004\bQ\u0010NR \u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bQ\u0010RR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bS\u0010TR\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bU\u0010VR\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bP\u0010WR\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bX\u0010YR\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bK\u0010Z¨\u0006["}, d2 = {"Lv3/w5;", "Ll5/v0;", "Lkotlin/Function1;", "Lu4/k;", "Ll30/j0;", "onLabelMeasured", "", "singleLine", "Lv3/wb;", "labelPosition", "Lw3/l1;", "labelProgress", "Lt2/h3;", "paddingValues", "Ll6/i;", "horizontalIconPadding", "<init>", "(Lz30/l;ZLv3/wb;Lw3/l1;Lt2/h3;FLkotlin/jvm/internal/DefaultConstructorMarker;)V", "Ll5/w;", "", "Ll5/v;", "measurables", "", OTUXParamsKeys.OT_UX_HEIGHT, "Lkotlin/Function2;", "intrinsicMeasurer", "n", "(Ll5/w;Ljava/util/List;ILz30/p;)I", OTUXParamsKeys.OT_UX_WIDTH, "m", "Ll6/e;", "leadingPlaceableWidth", "trailingPlaceableWidth", "prefixPlaceableWidth", "suffixPlaceableWidth", "textFieldPlaceableWidth", "labelPlaceableWidth", "placeholderPlaceableWidth", "Ll6/c;", "constraints", "", "l", "(Ll6/e;IIIIIIIJF)I", "leadingHeight", "trailingHeight", "prefixHeight", "suffixHeight", "textFieldHeight", "labelHeight", "placeholderHeight", "supportingHeight", "isLabelAbove", "k", "(Ll6/e;IIIIIIIIJZF)I", "Ll5/s1$a;", "totalHeight", "Ll5/s1;", "leadingPlaceable", "trailingPlaceable", "prefixPlaceable", "suffixPlaceable", "textFieldPlaceable", "labelPlaceable", "placeholderPlaceable", "containerPlaceable", "supportingPlaceable", "density", "Ll6/u;", "layoutDirection", "iconPadding", "t", "(Ll5/s1$a;IILl5/s1;Ll5/s1;Ll5/s1;Ll5/s1;Ll5/s1;Ll5/s1;Ll5/s1;Ll5/s1;Ll5/s1;FLl6/u;ZFF)V", "Ll5/x0;", "Ll5/u0;", "Ll5/w0;", "f", "(Ll5/x0;Ljava/util/List;J)Ll5/w0;", "j", "(Ll5/w;Ljava/util/List;I)I", "i", "d", "a", "Lz30/l;", "b", "Z", "c", "Lv3/wb;", "Lw3/l1;", "e", "Lt2/h3;", "F", "material3"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
final class C3548w5 implements InterfaceC2455v0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final l<k, j0> onLabelMeasured;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final boolean singleLine;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final AbstractC3554wb labelPosition;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final l1 labelProgress;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final h3 paddingValues;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final float horizontalIconPadding;

    public /* synthetic */ C3548w5(l lVar, boolean z11, AbstractC3554wb abstractC3554wb, l1 l1Var, h3 h3Var, float f11, DefaultConstructorMarker defaultConstructorMarker) {
        this(lVar, z11, abstractC3554wb, l1Var, h3Var, f11);
    }

    private final int k(e eVar, int i11, int i12, int i13, int i14, int i15, int i16, int i17, int i18, long j11, boolean z11, float f11) {
        int iK = a.k(i15, i17, i13, i14, z11 ? 0 : c.c(i16, 0, f11));
        float fO1 = eVar.O1(this.paddingValues.getTop());
        if (!z11) {
            fO1 = c.b(fO1, Math.max(fO1, i16 / 2.0f), f11);
        }
        float fO12 = fO1 + iK + eVar.O1(this.paddingValues.getBottom());
        if (!z11) {
            i16 = 0;
        }
        return d.f(j11, i16 + Math.max(i11, Math.max(i12, b40.a.e(fO12))) + i18);
    }

    private final int l(e eVar, int i11, int i12, int i13, int i14, int i15, int i16, int i17, long j11, float f11) {
        int i18 = i13 + i14;
        int iMax = i11 + Math.max(i15 + i18, Math.max(i17 + i18, c.c(i16, 0, f11))) + i12;
        h3 h3Var = this.paddingValues;
        u uVar = u.Ltr;
        return d.g(j11, Math.max(iMax, b40.a.e((i16 + eVar.O1(i.j(h3Var.b(uVar) + this.paddingValues.c(uVar)))) * f11)));
    }

    private final int m(InterfaceC2457w interfaceC2457w, List<? extends InterfaceC2454v> list, int i11, p<? super InterfaceC2454v, ? super Integer, Integer> pVar) {
        InterfaceC2454v interfaceC2454v;
        int iD;
        int iIntValue;
        InterfaceC2454v interfaceC2454v2;
        int iIntValue2;
        InterfaceC2454v interfaceC2454v3;
        InterfaceC2454v interfaceC2454v4;
        int iIntValue3;
        InterfaceC2454v interfaceC2454v5;
        int iIntValue4;
        InterfaceC2454v interfaceC2454v6;
        InterfaceC2454v interfaceC2454v7;
        int i12;
        int iIntValue5;
        C3548w5 c3548w5 = this;
        float fInvoke = c3548w5.labelProgress.invoke();
        int size = list.size();
        int i13 = 0;
        while (true) {
            if (i13 >= size) {
                interfaceC2454v = null;
                break;
            }
            interfaceC2454v = list.get(i13);
            if (s.e(p1.b(interfaceC2454v), "Leading")) {
                break;
            }
            i13++;
        }
        InterfaceC2454v interfaceC2454v8 = interfaceC2454v;
        if (interfaceC2454v8 != null) {
            iD = p1.d(i11, interfaceC2454v8.m0(Integer.MAX_VALUE));
            iIntValue = pVar.invoke(interfaceC2454v8, Integer.valueOf(i11)).intValue();
        } else {
            iD = i11;
            iIntValue = 0;
        }
        int size2 = list.size();
        int i14 = 0;
        while (true) {
            if (i14 >= size2) {
                interfaceC2454v2 = null;
                break;
            }
            interfaceC2454v2 = list.get(i14);
            if (s.e(p1.b(interfaceC2454v2), "Trailing")) {
                break;
            }
            i14++;
        }
        InterfaceC2454v interfaceC2454v9 = interfaceC2454v2;
        if (interfaceC2454v9 != null) {
            iD = p1.d(iD, interfaceC2454v9.m0(Integer.MAX_VALUE));
            iIntValue2 = pVar.invoke(interfaceC2454v9, Integer.valueOf(i11)).intValue();
        } else {
            iIntValue2 = 0;
        }
        int size3 = list.size();
        int i15 = 0;
        while (true) {
            if (i15 >= size3) {
                interfaceC2454v3 = null;
                break;
            }
            interfaceC2454v3 = list.get(i15);
            if (s.e(p1.b(interfaceC2454v3), "Label")) {
                break;
            }
            i15++;
        }
        InterfaceC2454v interfaceC2454v10 = interfaceC2454v3;
        int iIntValue6 = interfaceC2454v10 != null ? pVar.invoke(interfaceC2454v10, Integer.valueOf(c.c(iD, i11, fInvoke))).intValue() : 0;
        int size4 = list.size();
        int i16 = 0;
        while (true) {
            if (i16 >= size4) {
                interfaceC2454v4 = null;
                break;
            }
            interfaceC2454v4 = list.get(i16);
            if (s.e(p1.b(interfaceC2454v4), "Prefix")) {
                break;
            }
            i16++;
        }
        InterfaceC2454v interfaceC2454v11 = interfaceC2454v4;
        if (interfaceC2454v11 != null) {
            iIntValue3 = pVar.invoke(interfaceC2454v11, Integer.valueOf(iD)).intValue();
            iD = p1.d(iD, interfaceC2454v11.m0(Integer.MAX_VALUE));
        } else {
            iIntValue3 = 0;
        }
        int size5 = list.size();
        int i17 = 0;
        while (true) {
            if (i17 >= size5) {
                interfaceC2454v5 = null;
                break;
            }
            interfaceC2454v5 = list.get(i17);
            if (s.e(p1.b(interfaceC2454v5), "Suffix")) {
                break;
            }
            i17++;
        }
        InterfaceC2454v interfaceC2454v12 = interfaceC2454v5;
        if (interfaceC2454v12 != null) {
            iIntValue4 = pVar.invoke(interfaceC2454v12, Integer.valueOf(iD)).intValue();
            iD = p1.d(iD, interfaceC2454v12.m0(Integer.MAX_VALUE));
        } else {
            iIntValue4 = 0;
        }
        int size6 = list.size();
        int i18 = 0;
        while (i18 < size6) {
            InterfaceC2454v interfaceC2454v13 = list.get(i18);
            if (s.e(p1.b(interfaceC2454v13), "TextField")) {
                int iIntValue7 = pVar.invoke(interfaceC2454v13, Integer.valueOf(iD)).intValue();
                int size7 = list.size();
                int i19 = 0;
                while (true) {
                    if (i19 >= size7) {
                        interfaceC2454v6 = null;
                        break;
                    }
                    interfaceC2454v6 = list.get(i19);
                    if (s.e(p1.b(interfaceC2454v6), "Hint")) {
                        break;
                    }
                    i19++;
                }
                InterfaceC2454v interfaceC2454v14 = interfaceC2454v6;
                int iIntValue8 = interfaceC2454v14 != null ? pVar.invoke(interfaceC2454v14, Integer.valueOf(iD)).intValue() : 0;
                int size8 = list.size();
                int i21 = 0;
                while (true) {
                    if (i21 >= size8) {
                        interfaceC2454v7 = null;
                        break;
                    }
                    interfaceC2454v7 = list.get(i21);
                    if (s.e(p1.b(interfaceC2454v7), "Supporting")) {
                        break;
                    }
                    i21++;
                }
                InterfaceC2454v interfaceC2454v15 = interfaceC2454v7;
                if (interfaceC2454v15 != null) {
                    i12 = iIntValue2;
                    iIntValue5 = pVar.invoke(interfaceC2454v15, Integer.valueOf(i11)).intValue();
                } else {
                    i12 = iIntValue2;
                    iIntValue5 = 0;
                }
                return c3548w5.k(interfaceC2457w, iIntValue, i12, iIntValue3, iIntValue4, iIntValue7, iIntValue6, iIntValue8, iIntValue5, d.b(0, 0, 0, 0, 15, null), c3548w5.labelPosition instanceof AbstractC3554wb.a, fInvoke);
            }
            i18++;
            iIntValue4 = iIntValue4;
            iIntValue3 = iIntValue3;
            iIntValue = iIntValue;
            c3548w5 = this;
        }
        b.f("Collection contains no element matching the predicate.");
        throw new KotlinNothingValueException();
    }

    private final int n(InterfaceC2457w interfaceC2457w, List<? extends InterfaceC2454v> list, int i11, p<? super InterfaceC2454v, ? super Integer, Integer> pVar) {
        InterfaceC2454v interfaceC2454v;
        InterfaceC2454v interfaceC2454v2;
        InterfaceC2454v interfaceC2454v3;
        InterfaceC2454v interfaceC2454v4;
        InterfaceC2454v interfaceC2454v5;
        InterfaceC2454v interfaceC2454v6;
        int size = list.size();
        for (int i12 = 0; i12 < size; i12++) {
            InterfaceC2454v interfaceC2454v7 = list.get(i12);
            if (s.e(p1.b(interfaceC2454v7), "TextField")) {
                int iIntValue = pVar.invoke(interfaceC2454v7, Integer.valueOf(i11)).intValue();
                int size2 = list.size();
                int i13 = 0;
                while (true) {
                    interfaceC2454v = null;
                    if (i13 >= size2) {
                        interfaceC2454v2 = null;
                        break;
                    }
                    interfaceC2454v2 = list.get(i13);
                    if (s.e(p1.b(interfaceC2454v2), "Label")) {
                        break;
                    }
                    i13++;
                }
                InterfaceC2454v interfaceC2454v8 = interfaceC2454v2;
                int iIntValue2 = interfaceC2454v8 != null ? pVar.invoke(interfaceC2454v8, Integer.valueOf(i11)).intValue() : 0;
                int size3 = list.size();
                int i14 = 0;
                while (true) {
                    if (i14 >= size3) {
                        interfaceC2454v3 = null;
                        break;
                    }
                    interfaceC2454v3 = list.get(i14);
                    if (s.e(p1.b(interfaceC2454v3), "Trailing")) {
                        break;
                    }
                    i14++;
                }
                InterfaceC2454v interfaceC2454v9 = interfaceC2454v3;
                int iIntValue3 = interfaceC2454v9 != null ? pVar.invoke(interfaceC2454v9, Integer.valueOf(i11)).intValue() : 0;
                int size4 = list.size();
                int i15 = 0;
                while (true) {
                    if (i15 >= size4) {
                        interfaceC2454v4 = null;
                        break;
                    }
                    interfaceC2454v4 = list.get(i15);
                    if (s.e(p1.b(interfaceC2454v4), "Leading")) {
                        break;
                    }
                    i15++;
                }
                InterfaceC2454v interfaceC2454v10 = interfaceC2454v4;
                int iIntValue4 = interfaceC2454v10 != null ? pVar.invoke(interfaceC2454v10, Integer.valueOf(i11)).intValue() : 0;
                int size5 = list.size();
                int i16 = 0;
                while (true) {
                    if (i16 >= size5) {
                        interfaceC2454v5 = null;
                        break;
                    }
                    interfaceC2454v5 = list.get(i16);
                    if (s.e(p1.b(interfaceC2454v5), "Prefix")) {
                        break;
                    }
                    i16++;
                }
                InterfaceC2454v interfaceC2454v11 = interfaceC2454v5;
                int iIntValue5 = interfaceC2454v11 != null ? pVar.invoke(interfaceC2454v11, Integer.valueOf(i11)).intValue() : 0;
                int size6 = list.size();
                int i17 = 0;
                while (true) {
                    if (i17 >= size6) {
                        interfaceC2454v6 = null;
                        break;
                    }
                    interfaceC2454v6 = list.get(i17);
                    if (s.e(p1.b(interfaceC2454v6), "Suffix")) {
                        break;
                    }
                    i17++;
                }
                InterfaceC2454v interfaceC2454v12 = interfaceC2454v6;
                int iIntValue6 = interfaceC2454v12 != null ? pVar.invoke(interfaceC2454v12, Integer.valueOf(i11)).intValue() : 0;
                int size7 = list.size();
                int i18 = 0;
                while (true) {
                    if (i18 >= size7) {
                        break;
                    }
                    InterfaceC2454v interfaceC2454v13 = list.get(i18);
                    if (s.e(p1.b(interfaceC2454v13), "Hint")) {
                        interfaceC2454v = interfaceC2454v13;
                        break;
                    }
                    i18++;
                }
                InterfaceC2454v interfaceC2454v14 = interfaceC2454v;
                return l(interfaceC2457w, iIntValue4, iIntValue3, iIntValue5, iIntValue6, iIntValue, iIntValue2, interfaceC2454v14 != null ? pVar.invoke(interfaceC2454v14, Integer.valueOf(i11)).intValue() : 0, d.b(0, 0, 0, 0, 15, null), this.labelProgress.invoke());
            }
        }
        b.f("Collection contains no element matching the predicate.");
        throw new KotlinNothingValueException();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int o(InterfaceC2454v interfaceC2454v, int i11) {
        return interfaceC2454v.s(i11);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int p(InterfaceC2454v interfaceC2454v, int i11) {
        return interfaceC2454v.m0(i11);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final j0 q(C3548w5 c3548w5, int i11, int i12, AbstractC2444s1 abstractC2444s1, AbstractC2444s1 abstractC2444s12, AbstractC2444s1 abstractC2444s13, AbstractC2444s1 abstractC2444s14, AbstractC2444s1 abstractC2444s15, n0 n0Var, AbstractC2444s1 abstractC2444s16, AbstractC2444s1 abstractC2444s17, AbstractC2444s1 abstractC2444s18, InterfaceC2461x0 interfaceC2461x0, boolean z11, float f11, AbstractC2444s1.a aVar) {
        c3548w5.t(aVar, i11, i12, abstractC2444s1, abstractC2444s12, abstractC2444s13, abstractC2444s14, abstractC2444s15, (AbstractC2444s1) n0Var.f45123a, abstractC2444s16, abstractC2444s17, abstractC2444s18, interfaceC2461x0.getDensity(), interfaceC2461x0.getLayoutDirection(), z11, f11, interfaceC2461x0.O1(c3548w5.horizontalIconPadding));
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int r(InterfaceC2454v interfaceC2454v, int i11) {
        return interfaceC2454v.W(i11);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int s(InterfaceC2454v interfaceC2454v, int i11) {
        return interfaceC2454v.j0(i11);
    }

    private final void t(AbstractC2444s1.a aVar, int i11, int i12, AbstractC2444s1 abstractC2444s1, AbstractC2444s1 abstractC2444s12, AbstractC2444s1 abstractC2444s13, AbstractC2444s1 abstractC2444s14, AbstractC2444s1 abstractC2444s15, AbstractC2444s1 abstractC2444s16, AbstractC2444s1 abstractC2444s17, AbstractC2444s1 abstractC2444s18, AbstractC2444s1 abstractC2444s19, float f11, u uVar, boolean z11, float f12, float f13) {
        int i13;
        int i14;
        int i15;
        int iA = z11 ? p1.a(abstractC2444s16) : 0;
        AbstractC2444s1.a.C(aVar, abstractC2444s18, 0, iA, 0.0f, 4, null);
        int iA2 = (i11 - p1.a(abstractC2444s19)) - (z11 ? p1.a(abstractC2444s16) : 0);
        int iE = b40.a.e(this.paddingValues.getTop() * f11);
        if (abstractC2444s1 != null) {
            AbstractC2444s1.a.M(aVar, abstractC2444s1, 0, iA + o4.e.INSTANCE.i().a(abstractC2444s1.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_HEIGHT java.lang.String(), iA2), 0.0f, 4, null);
        }
        if (abstractC2444s16 != null) {
            int iC = c.c(z11 ? 0 : this.singleLine ? o4.e.INSTANCE.i().a(abstractC2444s16.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_HEIGHT java.lang.String(), iA2) : iE, z11 ? 0 : -(abstractC2444s16.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_HEIGHT java.lang.String() / 2), f12);
            if (z11) {
                AbstractC2444s1.a.C(aVar, abstractC2444s16, q2.H(this.labelPosition).a(abstractC2444s16.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_WIDTH java.lang.String(), i12, uVar), iC, 0.0f, 4, null);
            } else {
                float fK = e3.k(this.paddingValues, uVar) * f11;
                float fJ = e3.j(this.paddingValues, uVar) * f11;
                float f14 = abstractC2444s1 == null ? fK : abstractC2444s1.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_WIDTH java.lang.String() + f40.k.e(fK - f13, 0.0f);
                float f15 = abstractC2444s12 == null ? fJ : abstractC2444s12.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_WIDTH java.lang.String() + f40.k.e(fJ - f13, 0.0f);
                u uVar2 = u.Ltr;
                AbstractC2444s1.a.C(aVar, abstractC2444s16, b40.a.e(c.b(q2.D(this.labelPosition).a(abstractC2444s16.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_WIDTH java.lang.String(), i12 - b40.a.e(f14 + f15), uVar) + (uVar == uVar2 ? f14 : f15), q2.H(this.labelPosition).a(abstractC2444s16.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_WIDTH java.lang.String(), i12 - b40.a.e(fK + fJ), uVar) + (uVar == uVar2 ? fK : fJ), f12)), iC, 0.0f, 4, null);
            }
        }
        if (abstractC2444s13 != null) {
            i13 = iA2;
            i14 = iE;
            i15 = iA;
            AbstractC2444s1.a.M(aVar, abstractC2444s13, p1.c(abstractC2444s1), u(i15, this, i13, i14, abstractC2444s16, abstractC2444s13), 0.0f, 4, null);
        } else {
            i13 = iA2;
            i14 = iE;
            i15 = iA;
        }
        int iC2 = p1.c(abstractC2444s1) + p1.c(abstractC2444s13);
        AbstractC2444s1.a.M(aVar, abstractC2444s15, iC2, u(i15, this, i13, i14, abstractC2444s16, abstractC2444s15), 0.0f, 4, null);
        if (abstractC2444s17 != null) {
            AbstractC2444s1.a.M(aVar, abstractC2444s17, iC2, u(i15, this, i13, i14, abstractC2444s16, abstractC2444s17), 0.0f, 4, null);
        }
        if (abstractC2444s14 != null) {
            AbstractC2444s1.a.M(aVar, abstractC2444s14, (i12 - p1.c(abstractC2444s12)) - abstractC2444s14.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_WIDTH java.lang.String(), u(i15, this, i13, i14, abstractC2444s16, abstractC2444s14), 0.0f, 4, null);
        }
        if (abstractC2444s12 != null) {
            AbstractC2444s1.a.M(aVar, abstractC2444s12, i12 - abstractC2444s12.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_WIDTH java.lang.String(), i15 + o4.e.INSTANCE.i().a(abstractC2444s12.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_HEIGHT java.lang.String(), i13), 0.0f, 4, null);
        }
        if (abstractC2444s19 != null) {
            AbstractC2444s1.a.M(aVar, abstractC2444s19, 0, i15 + i13, 0.0f, 4, null);
        }
    }

    private static final int u(int i11, C3548w5 c3548w5, int i12, int i13, AbstractC2444s1 abstractC2444s1, AbstractC2444s1 abstractC2444s12) {
        if (c3548w5.singleLine) {
            i13 = o4.e.INSTANCE.i().a(abstractC2444s12.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_HEIGHT java.lang.String(), i12);
        }
        int i14 = i11 + i13;
        return c3548w5.labelPosition instanceof AbstractC3554wb.a ? i14 : Math.max(i14, p1.a(abstractC2444s1) / 2);
    }

    @Override // kotlin.InterfaceC2455v0
    public int a(InterfaceC2457w interfaceC2457w, List<? extends InterfaceC2454v> list, int i11) {
        return n(interfaceC2457w, list, i11, new p() { // from class: v3.v5
            @Override // z30.p
            public final Object invoke(Object obj, Object obj2) {
                return Integer.valueOf(C3548w5.s((InterfaceC2454v) obj, ((Integer) obj2).intValue()));
            }
        });
    }

    @Override // kotlin.InterfaceC2455v0
    public int d(InterfaceC2457w interfaceC2457w, List<? extends InterfaceC2454v> list, int i11) {
        return n(interfaceC2457w, list, i11, new p() { // from class: v3.s5
            @Override // z30.p
            public final Object invoke(Object obj, Object obj2) {
                return Integer.valueOf(C3548w5.p((InterfaceC2454v) obj, ((Integer) obj2).intValue()));
            }
        });
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v18 */
    /* JADX WARN: Type inference failed for: r2v19, types: [T, l5.s1] */
    /* JADX WARN: Type inference failed for: r2v37 */
    /* JADX WARN: Type inference failed for: r6v41 */
    /* JADX WARN: Type inference failed for: r6v42, types: [T, l5.s1] */
    /* JADX WARN: Type inference failed for: r6v58 */
    @Override // kotlin.InterfaceC2455v0
    public InterfaceC2458w0 f(final InterfaceC2461x0 interfaceC2461x0, List<? extends InterfaceC2451u0> list, long j11) {
        InterfaceC2451u0 interfaceC2451u0;
        InterfaceC2451u0 interfaceC2451u02;
        long j12;
        AbstractC2444s1 abstractC2444s1N0;
        InterfaceC2451u0 interfaceC2451u03;
        InterfaceC2451u0 interfaceC2451u04;
        long j13;
        AbstractC2444s1 abstractC2444s1N02;
        InterfaceC2451u0 interfaceC2451u05;
        int iW;
        List<? extends InterfaceC2451u0> list2;
        InterfaceC2451u0 interfaceC2451u06;
        InterfaceC2451u0 interfaceC2451u07;
        boolean z11;
        long j14;
        int i11;
        long jB;
        long jB2;
        final float fInvoke = this.labelProgress.invoke();
        int iO0 = interfaceC2461x0.O0(this.paddingValues.getBottom());
        long jD = l6.c.d(j11, 0, 0, 0, 0, 10, null);
        int size = list.size();
        int i12 = 0;
        while (true) {
            if (i12 >= size) {
                interfaceC2451u0 = null;
                break;
            }
            interfaceC2451u0 = list.get(i12);
            if (s.e(C2387e0.a(interfaceC2451u0), "Leading")) {
                break;
            }
            i12++;
        }
        InterfaceC2451u0 interfaceC2451u08 = interfaceC2451u0;
        AbstractC2444s1 abstractC2444s1N03 = interfaceC2451u08 != null ? interfaceC2451u08.n0(jD) : null;
        int iC = p1.c(abstractC2444s1N03);
        int iMax = Math.max(0, p1.a(abstractC2444s1N03));
        int size2 = list.size();
        int i13 = 0;
        while (true) {
            if (i13 >= size2) {
                interfaceC2451u02 = null;
                break;
            }
            interfaceC2451u02 = list.get(i13);
            if (s.e(C2387e0.a(interfaceC2451u02), "Trailing")) {
                break;
            }
            i13++;
        }
        InterfaceC2451u0 interfaceC2451u09 = interfaceC2451u02;
        if (interfaceC2451u09 != null) {
            j12 = jD;
            abstractC2444s1N0 = interfaceC2451u09.n0(d.j(j12, -iC, 0, 2, null));
        } else {
            j12 = jD;
            abstractC2444s1N0 = null;
        }
        int iC2 = iC + p1.c(abstractC2444s1N0);
        int iMax2 = Math.max(iMax, p1.a(abstractC2444s1N0));
        int size3 = list.size();
        int i14 = 0;
        while (true) {
            if (i14 >= size3) {
                interfaceC2451u03 = null;
                break;
            }
            interfaceC2451u03 = list.get(i14);
            if (s.e(C2387e0.a(interfaceC2451u03), "Prefix")) {
                break;
            }
            i14++;
        }
        InterfaceC2451u0 interfaceC2451u010 = interfaceC2451u03;
        AbstractC2444s1 abstractC2444s1N04 = interfaceC2451u010 != null ? interfaceC2451u010.n0(d.j(j12, -iC2, 0, 2, null)) : null;
        int iC3 = iC2 + p1.c(abstractC2444s1N04);
        int iMax3 = Math.max(iMax2, p1.a(abstractC2444s1N04));
        int size4 = list.size();
        int i15 = 0;
        while (true) {
            if (i15 >= size4) {
                interfaceC2451u04 = null;
                break;
            }
            interfaceC2451u04 = list.get(i15);
            if (s.e(C2387e0.a(interfaceC2451u04), "Suffix")) {
                break;
            }
            i15++;
        }
        InterfaceC2451u0 interfaceC2451u011 = interfaceC2451u04;
        if (interfaceC2451u011 != null) {
            j13 = j12;
            abstractC2444s1N02 = interfaceC2451u011.n0(d.j(j12, -iC3, 0, 2, null));
        } else {
            j13 = j12;
            abstractC2444s1N02 = null;
        }
        int iC4 = iC3 + p1.c(abstractC2444s1N02);
        int iMax4 = Math.max(iMax3, p1.a(abstractC2444s1N02));
        boolean z12 = this.labelPosition instanceof AbstractC3554wb.a;
        int size5 = list.size();
        int i16 = 0;
        while (true) {
            if (i16 >= size5) {
                interfaceC2451u05 = null;
                break;
            }
            interfaceC2451u05 = list.get(i16);
            if (s.e(C2387e0.a(interfaceC2451u05), "Label")) {
                break;
            }
            i16++;
        }
        InterfaceC2451u0 interfaceC2451u012 = interfaceC2451u05;
        n0 n0Var = new n0();
        if (z12) {
            iW = interfaceC2451u012 != null ? interfaceC2451u012.W(l6.c.n(j11)) : 0;
        } else {
            int iO02 = interfaceC2461x0.O0(this.paddingValues.b(interfaceC2461x0.getLayoutDirection())) + interfaceC2461x0.O0(this.paddingValues.c(interfaceC2461x0.getLayoutDirection()));
            ?? N0 = interfaceC2451u012 != null ? interfaceC2451u012.n0(d.i(j13, -c.c(iC4 + iO02, iO02, fInvoke), -iO0)) : 0;
            n0Var.f45123a = N0;
            if (N0 != 0) {
                jB2 = k.d((((long) Float.floatToRawIntBits(N0.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_HEIGHT java.lang.String())) & 4294967295L) | (((long) Float.floatToRawIntBits(N0.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_WIDTH java.lang.String())) << 32));
            } else {
                jB2 = k.INSTANCE.b();
            }
            this.onLabelMeasured.invoke(k.c(jB2));
            iW = 0;
        }
        int size6 = list.size();
        int i17 = 0;
        while (true) {
            if (i17 >= size6) {
                list2 = list;
                interfaceC2451u06 = null;
                break;
            }
            list2 = list;
            interfaceC2451u06 = list2.get(i17);
            int i18 = size6;
            if (s.e(C2387e0.a(interfaceC2451u06), "Supporting")) {
                break;
            }
            i17++;
            size6 = i18;
        }
        InterfaceC2451u0 interfaceC2451u013 = interfaceC2451u06;
        int iW2 = interfaceC2451u013 != null ? interfaceC2451u013.W(l6.c.n(j11)) : 0;
        int iO03 = z12 ? interfaceC2461x0.O0(this.paddingValues.getTop()) : Math.max(p1.a((AbstractC2444s1) n0Var.f45123a) / 2, interfaceC2461x0.O0(this.paddingValues.getTop()));
        long jD2 = l6.c.d(d.i(j11, -iC4, (((-iO0) - iO03) - iW) - iW2), 0, 0, 0, 0, 11, null);
        int size7 = list2.size();
        int i19 = 0;
        while (i19 < size7) {
            InterfaceC2451u0 interfaceC2451u014 = list2.get(i19);
            int i21 = iO0;
            int i22 = size7;
            if (s.e(C2387e0.a(interfaceC2451u014), "TextField")) {
                final AbstractC2444s1 abstractC2444s1N05 = interfaceC2451u014.n0(jD2);
                long jD3 = l6.c.d(jD2, 0, 0, 0, 0, 14, null);
                int size8 = list2.size();
                int i23 = 0;
                while (true) {
                    if (i23 >= size8) {
                        interfaceC2451u07 = null;
                        break;
                    }
                    interfaceC2451u07 = list2.get(i23);
                    int i24 = size8;
                    if (s.e(C2387e0.a(interfaceC2451u07), "Hint")) {
                        break;
                    }
                    i23++;
                    size8 = i24;
                }
                InterfaceC2451u0 interfaceC2451u015 = interfaceC2451u07;
                AbstractC2444s1 abstractC2444s1N06 = interfaceC2451u015 != null ? interfaceC2451u015.n0(jD3) : null;
                int iMax5 = Math.max(iMax4, Math.max(p1.a(abstractC2444s1N05), p1.a(abstractC2444s1N06)) + iO03 + i21);
                long j15 = j13;
                n0 n0Var2 = n0Var;
                InterfaceC2451u0 interfaceC2451u016 = interfaceC2451u013;
                int iL = l(interfaceC2461x0, p1.c(abstractC2444s1N03), p1.c(abstractC2444s1N0), p1.c(abstractC2444s1N04), p1.c(abstractC2444s1N02), abstractC2444s1N05.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_WIDTH java.lang.String(), p1.c((AbstractC2444s1) n0Var.f45123a), p1.c(abstractC2444s1N06), j11, fInvoke);
                if (z12) {
                    z11 = z12;
                    j14 = j15;
                    i11 = iL;
                    ?? N02 = interfaceC2451u012 != null ? interfaceC2451u012.n0(l6.c.d(j14, 0, iL, 0, iW, 5, null)) : 0;
                    n0Var2.f45123a = N02;
                    if (N02 != 0) {
                        jB = k.d((((long) Float.floatToRawIntBits(N02.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_WIDTH java.lang.String())) << 32) | (((long) Float.floatToRawIntBits(N02.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_HEIGHT java.lang.String())) & 4294967295L));
                    } else {
                        jB = k.INSTANCE.b();
                    }
                    this.onLabelMeasured.invoke(k.c(jB));
                } else {
                    z11 = z12;
                    j14 = j15;
                    i11 = iL;
                }
                long jD4 = l6.c.d(d.j(j14, 0, -iMax5, 1, null), 0, i11, 0, 0, 9, null);
                int i25 = i11;
                AbstractC2444s1 abstractC2444s1N07 = interfaceC2451u016 != null ? interfaceC2451u016.n0(jD4) : null;
                int iA = p1.a(abstractC2444s1N07);
                boolean z13 = z11;
                final int iK = k(interfaceC2461x0, p1.a(abstractC2444s1N03), p1.a(abstractC2444s1N0), p1.a(abstractC2444s1N04), p1.a(abstractC2444s1N02), abstractC2444s1N05.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_HEIGHT java.lang.String(), p1.a((AbstractC2444s1) n0Var2.f45123a), p1.a(abstractC2444s1N06), p1.a(abstractC2444s1N07), j11, z13, fInvoke);
                int iA2 = (iK - iA) - (z13 ? p1.a((AbstractC2444s1) n0Var2.f45123a) : 0);
                int size9 = list.size();
                int i26 = 0;
                while (i26 < size9) {
                    InterfaceC2451u0 interfaceC2451u017 = list.get(i26);
                    if (s.e(C2387e0.a(interfaceC2451u017), "Container")) {
                        final AbstractC2444s1 abstractC2444s1N08 = interfaceC2451u017.n0(d.a(i25 != Integer.MAX_VALUE ? i25 : 0, i25, iA2 != Integer.MAX_VALUE ? iA2 : 0, iA2));
                        final n0 n0Var3 = n0Var2;
                        final int i27 = i25;
                        final AbstractC2444s1 abstractC2444s1 = abstractC2444s1N0;
                        final AbstractC2444s1 abstractC2444s12 = abstractC2444s1N04;
                        final AbstractC2444s1 abstractC2444s13 = abstractC2444s1N02;
                        final AbstractC2444s1 abstractC2444s14 = abstractC2444s1N06;
                        final boolean z14 = z13;
                        final AbstractC2444s1 abstractC2444s15 = abstractC2444s1N07;
                        final AbstractC2444s1 abstractC2444s16 = abstractC2444s1N03;
                        return InterfaceC2461x0.U1(interfaceC2461x0, i27, iK, null, new l() { // from class: v3.t5
                            @Override // z30.l
                            public final Object invoke(Object obj) {
                                return C3548w5.q(this.f79382a, iK, i27, abstractC2444s16, abstractC2444s1, abstractC2444s12, abstractC2444s13, abstractC2444s1N05, n0Var3, abstractC2444s14, abstractC2444s1N08, abstractC2444s15, interfaceC2461x0, z14, fInvoke, (AbstractC2444s1.a) obj);
                            }
                        }, 4, null);
                    }
                    i26++;
                    iK = iK;
                    z13 = z13;
                    n0Var2 = n0Var2;
                    i25 = i25;
                }
                b.f("Collection contains no element matching the predicate.");
                throw new KotlinNothingValueException();
            }
            i19++;
            list2 = list2;
            n0Var = n0Var;
            z12 = z12;
            iO0 = i21;
            size7 = i22;
            j13 = j13;
            interfaceC2451u013 = interfaceC2451u013;
            jD2 = jD2;
        }
        b.f("Collection contains no element matching the predicate.");
        throw new KotlinNothingValueException();
    }

    @Override // kotlin.InterfaceC2455v0
    public int i(InterfaceC2457w interfaceC2457w, List<? extends InterfaceC2454v> list, int i11) {
        return m(interfaceC2457w, list, i11, new p() { // from class: v3.r5
            @Override // z30.p
            public final Object invoke(Object obj, Object obj2) {
                return Integer.valueOf(C3548w5.r((InterfaceC2454v) obj, ((Integer) obj2).intValue()));
            }
        });
    }

    @Override // kotlin.InterfaceC2455v0
    public int j(InterfaceC2457w interfaceC2457w, List<? extends InterfaceC2454v> list, int i11) {
        return m(interfaceC2457w, list, i11, new p() { // from class: v3.u5
            @Override // z30.p
            public final Object invoke(Object obj, Object obj2) {
                return Integer.valueOf(C3548w5.o((InterfaceC2454v) obj, ((Integer) obj2).intValue()));
            }
        });
    }

    /* JADX WARN: Multi-variable type inference failed */
    private C3548w5(l<? super k, j0> lVar, boolean z11, AbstractC3554wb abstractC3554wb, l1 l1Var, h3 h3Var, float f11) {
        this.onLabelMeasured = lVar;
        this.singleLine = z11;
        this.labelPosition = abstractC3554wb;
        this.labelProgress = l1Var;
        this.paddingValues = h3Var;
        this.horizontalIconPadding = f11;
    }
}

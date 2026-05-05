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
import l6.o;
import l6.u;
import n6.b;
import n6.c;
import o30.a;
import t2.h3;
import w3.l1;
import w3.p1;
import w3.q2;
import y3.v;
import z30.l;
import z30.p;

/* JADX INFO: renamed from: v3.dc, reason: case insensitive filesystem */
/* JADX INFO: compiled from: TextField.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u008c\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0010\b\u0002\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ?\u0010\u0015\u001a\u00020\u00112\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e2\u0006\u0010\u0012\u001a\u00020\u00112\u0018\u0010\u0014\u001a\u0014\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u00110\u0013H\u0002¢\u0006\u0004\b\u0015\u0010\u0016JC\u0010\u0019\u001a\u00020\u0011*\u00020\u00172\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e2\u0006\u0010\u0018\u001a\u00020\u00112\u0018\u0010\u0014\u001a\u0014\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u00110\u0013H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJO\u0010$\u001a\u00020\u00112\u0006\u0010\u001b\u001a\u00020\u00112\u0006\u0010\u001c\u001a\u00020\u00112\u0006\u0010\u001d\u001a\u00020\u00112\u0006\u0010\u001e\u001a\u00020\u00112\u0006\u0010\u001f\u001a\u00020\u00112\u0006\u0010 \u001a\u00020\u00112\u0006\u0010!\u001a\u00020\u00112\u0006\u0010#\u001a\u00020\"H\u0002¢\u0006\u0004\b$\u0010%Jk\u00101\u001a\u00020\u0011*\u00020&2\u0006\u0010'\u001a\u00020\u00112\u0006\u0010(\u001a\u00020\u00112\u0006\u0010)\u001a\u00020\u00112\u0006\u0010*\u001a\u00020\u00112\u0006\u0010+\u001a\u00020\u00112\u0006\u0010,\u001a\u00020\u00112\u0006\u0010-\u001a\u00020\u00112\u0006\u0010.\u001a\u00020\u00112\u0006\u0010#\u001a\u00020\"2\u0006\u0010/\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u000200H\u0002¢\u0006\u0004\b1\u00102J§\u0001\u0010E\u001a\u00020D*\u0002032\u0006\u0010\u0018\u001a\u00020\u00112\u0006\u00104\u001a\u00020\u00112\u0006\u00106\u001a\u0002052\u0006\u00107\u001a\u0002052\b\u00108\u001a\u0004\u0018\u0001052\b\u00109\u001a\u0004\u0018\u0001052\b\u0010:\u001a\u0004\u0018\u0001052\b\u0010;\u001a\u0004\u0018\u0001052\b\u0010<\u001a\u0004\u0018\u0001052\u0006\u0010=\u001a\u0002052\b\u0010>\u001a\u0004\u0018\u0001052\u0006\u0010?\u001a\u00020\u00112\u0006\u0010@\u001a\u00020\u00112\u0006\u0010/\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u0002002\u0006\u0010A\u001a\u00020\u00112\u0006\u0010C\u001a\u00020BH\u0002¢\u0006\u0004\bE\u0010FJw\u0010I\u001a\u00020D*\u0002032\u0006\u0010\u0018\u001a\u00020\u00112\u0006\u00104\u001a\u00020\u00112\u0006\u0010G\u001a\u0002052\b\u00108\u001a\u0004\u0018\u0001052\b\u00109\u001a\u0004\u0018\u0001052\b\u0010:\u001a\u0004\u0018\u0001052\b\u0010;\u001a\u0004\u0018\u0001052\b\u0010<\u001a\u0004\u0018\u0001052\u0006\u0010=\u001a\u0002052\b\u0010>\u001a\u0004\u0018\u0001052\u0006\u0010H\u001a\u000200H\u0002¢\u0006\u0004\bI\u0010JJ)\u0010N\u001a\u00020M*\u00020K2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020L0\u000e2\u0006\u0010#\u001a\u00020\"H\u0016¢\u0006\u0004\bN\u0010OJ)\u0010P\u001a\u00020\u0011*\u00020\u00172\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e2\u0006\u0010\u0018\u001a\u00020\u0011H\u0016¢\u0006\u0004\bP\u0010QJ)\u0010R\u001a\u00020\u0011*\u00020\u00172\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e2\u0006\u0010\u0018\u001a\u00020\u0011H\u0016¢\u0006\u0004\bR\u0010QJ)\u0010S\u001a\u00020\u0011*\u00020\u00172\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e2\u0006\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\bS\u0010QJ)\u0010T\u001a\u00020\u0011*\u00020\u00172\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e2\u0006\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\bT\u0010QR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bT\u0010UR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bV\u0010WR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bX\u0010YR\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bS\u0010ZR\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b[\u0010\\¨\u0006]"}, d2 = {"Lv3/dc;", "Ll5/v0;", "", "singleLine", "Lv3/wb;", "labelPosition", "Lw3/l1;", "labelProgress", "Lt2/h3;", "paddingValues", "Ll6/i;", "minimizedLabelHalfHeight", "<init>", "(ZLv3/wb;Lw3/l1;Lt2/h3;FLkotlin/jvm/internal/DefaultConstructorMarker;)V", "", "Ll5/v;", "measurables", "", OTUXParamsKeys.OT_UX_HEIGHT, "Lkotlin/Function2;", "intrinsicMeasurer", "n", "(Ljava/util/List;ILz30/p;)I", "Ll5/w;", OTUXParamsKeys.OT_UX_WIDTH, "m", "(Ll5/w;Ljava/util/List;ILz30/p;)I", "leadingWidth", "trailingWidth", "prefixWidth", "suffixWidth", "textFieldWidth", "labelWidth", "placeholderWidth", "Ll6/c;", "constraints", "l", "(IIIIIIIJ)I", "Ll6/e;", "textFieldHeight", "labelHeight", "leadingHeight", "trailingHeight", "prefixHeight", "suffixHeight", "placeholderHeight", "supportingHeight", "isLabelAbove", "", "k", "(Ll6/e;IIIIIIIIJZF)I", "Ll5/s1$a;", "totalHeight", "Ll5/s1;", "textfieldPlaceable", "labelPlaceable", "placeholderPlaceable", "leadingPlaceable", "trailingPlaceable", "prefixPlaceable", "suffixPlaceable", "containerPlaceable", "supportingPlaceable", "labelStartY", "labelEndY", "textPosition", "Ll6/u;", "layoutDirection", "Ll30/j0;", "t", "(Ll5/s1$a;IILl5/s1;Ll5/s1;Ll5/s1;Ll5/s1;Ll5/s1;Ll5/s1;Ll5/s1;Ll5/s1;Ll5/s1;IIZFILl6/u;)V", "textPlaceable", "density", "u", "(Ll5/s1$a;IILl5/s1;Ll5/s1;Ll5/s1;Ll5/s1;Ll5/s1;Ll5/s1;Ll5/s1;Ll5/s1;F)V", "Ll5/x0;", "Ll5/u0;", "Ll5/w0;", "f", "(Ll5/x0;Ljava/util/List;J)Ll5/w0;", "j", "(Ll5/w;Ljava/util/List;I)I", "i", "d", "a", "Z", "b", "Lv3/wb;", "c", "Lw3/l1;", "Lt2/h3;", "e", "F", "material3"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
final class C3273dc implements InterfaceC2455v0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final boolean singleLine;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final AbstractC3554wb labelPosition;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final l1 labelProgress;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final h3 paddingValues;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final float minimizedLabelHalfHeight;

    public /* synthetic */ C3273dc(boolean z11, AbstractC3554wb abstractC3554wb, l1 l1Var, h3 h3Var, float f11, DefaultConstructorMarker defaultConstructorMarker) {
        this(z11, abstractC3554wb, l1Var, h3Var, f11);
    }

    private final int k(e eVar, int i11, int i12, int i13, int i14, int i15, int i16, int i17, int i18, long j11, boolean z11, float f11) {
        int iO0 = eVar.O0(i.j(this.paddingValues.getTop() + this.paddingValues.getBottom())) + ((i12 <= 0 || z11) ? 0 : Math.max(eVar.O0(i.j(this.minimizedLabelHalfHeight * 2)), c.c(0, i12, v.f89466a.a().a(f11)))) + a.k(i11, i17, i15, i16, z11 ? 0 : c.c(i12, 0, f11));
        if (!z11) {
            i12 = 0;
        }
        return d.f(j11, i12 + Math.max(i13, Math.max(i14, iO0)) + i18);
    }

    private final int l(int leadingWidth, int trailingWidth, int prefixWidth, int suffixWidth, int textFieldWidth, int labelWidth, int placeholderWidth, long constraints) {
        int i11 = prefixWidth + suffixWidth;
        return d.g(constraints, leadingWidth + Math.max(textFieldWidth + i11, Math.max(placeholderWidth + i11, labelWidth)) + trailingWidth);
    }

    private final int m(InterfaceC2457w interfaceC2457w, List<? extends InterfaceC2454v> list, int i11, p<? super InterfaceC2454v, ? super Integer, Integer> pVar) {
        InterfaceC2454v interfaceC2454v;
        int i12;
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
        int i13;
        int i14;
        int i15;
        C3273dc c3273dc = this;
        int size = list.size();
        int i16 = 0;
        while (true) {
            if (i16 >= size) {
                interfaceC2454v = null;
                break;
            }
            interfaceC2454v = list.get(i16);
            if (s.e(p1.b(interfaceC2454v), "Leading")) {
                break;
            }
            i16++;
        }
        InterfaceC2454v interfaceC2454v8 = interfaceC2454v;
        if (interfaceC2454v8 != null) {
            i12 = i11;
            iD = p1.d(i12, interfaceC2454v8.m0(Integer.MAX_VALUE));
            iIntValue = pVar.invoke(interfaceC2454v8, Integer.valueOf(i12)).intValue();
        } else {
            i12 = i11;
            iD = i12;
            iIntValue = 0;
        }
        int size2 = list.size();
        int i17 = 0;
        while (true) {
            if (i17 >= size2) {
                interfaceC2454v2 = null;
                break;
            }
            interfaceC2454v2 = list.get(i17);
            if (s.e(p1.b(interfaceC2454v2), "Trailing")) {
                break;
            }
            i17++;
        }
        InterfaceC2454v interfaceC2454v9 = interfaceC2454v2;
        if (interfaceC2454v9 != null) {
            iD = p1.d(iD, interfaceC2454v9.m0(Integer.MAX_VALUE));
            iIntValue2 = pVar.invoke(interfaceC2454v9, Integer.valueOf(i12)).intValue();
        } else {
            iIntValue2 = 0;
        }
        int size3 = list.size();
        int i18 = 0;
        while (true) {
            if (i18 >= size3) {
                interfaceC2454v3 = null;
                break;
            }
            interfaceC2454v3 = list.get(i18);
            if (s.e(p1.b(interfaceC2454v3), "Label")) {
                break;
            }
            i18++;
        }
        InterfaceC2454v interfaceC2454v10 = interfaceC2454v3;
        int iIntValue5 = interfaceC2454v10 != null ? pVar.invoke(interfaceC2454v10, Integer.valueOf(iD)).intValue() : 0;
        int size4 = list.size();
        int i19 = 0;
        while (true) {
            if (i19 >= size4) {
                interfaceC2454v4 = null;
                break;
            }
            interfaceC2454v4 = list.get(i19);
            if (s.e(p1.b(interfaceC2454v4), "Prefix")) {
                break;
            }
            i19++;
        }
        InterfaceC2454v interfaceC2454v11 = interfaceC2454v4;
        if (interfaceC2454v11 != null) {
            iIntValue3 = pVar.invoke(interfaceC2454v11, Integer.valueOf(iD)).intValue();
            iD = p1.d(iD, interfaceC2454v11.m0(Integer.MAX_VALUE));
        } else {
            iIntValue3 = 0;
        }
        int size5 = list.size();
        int i21 = 0;
        while (true) {
            if (i21 >= size5) {
                interfaceC2454v5 = null;
                break;
            }
            interfaceC2454v5 = list.get(i21);
            if (s.e(p1.b(interfaceC2454v5), "Suffix")) {
                break;
            }
            i21++;
        }
        InterfaceC2454v interfaceC2454v12 = interfaceC2454v5;
        if (interfaceC2454v12 != null) {
            iIntValue4 = pVar.invoke(interfaceC2454v12, Integer.valueOf(iD)).intValue();
            iD = p1.d(iD, interfaceC2454v12.m0(Integer.MAX_VALUE));
        } else {
            iIntValue4 = 0;
        }
        int size6 = list.size();
        int i22 = 0;
        while (i22 < size6) {
            InterfaceC2454v interfaceC2454v13 = list.get(i22);
            if (s.e(p1.b(interfaceC2454v13), "TextField")) {
                int iIntValue6 = pVar.invoke(interfaceC2454v13, Integer.valueOf(iD)).intValue();
                int size7 = list.size();
                int i23 = 0;
                while (true) {
                    if (i23 >= size7) {
                        interfaceC2454v6 = null;
                        break;
                    }
                    interfaceC2454v6 = list.get(i23);
                    if (s.e(p1.b(interfaceC2454v6), "Hint")) {
                        break;
                    }
                    i23++;
                }
                InterfaceC2454v interfaceC2454v14 = interfaceC2454v6;
                int iIntValue7 = interfaceC2454v14 != null ? pVar.invoke(interfaceC2454v14, Integer.valueOf(iD)).intValue() : 0;
                int size8 = list.size();
                int i24 = 0;
                while (true) {
                    if (i24 >= size8) {
                        interfaceC2454v7 = null;
                        break;
                    }
                    InterfaceC2454v interfaceC2454v15 = list.get(i24);
                    if (s.e(p1.b(interfaceC2454v15), "Supporting")) {
                        interfaceC2454v7 = interfaceC2454v15;
                        break;
                    }
                    i24++;
                }
                InterfaceC2454v interfaceC2454v16 = interfaceC2454v7;
                if (interfaceC2454v16 != null) {
                    int iIntValue8 = pVar.invoke(interfaceC2454v16, Integer.valueOf(i12)).intValue();
                    i13 = iIntValue7;
                    i14 = iIntValue2;
                    i15 = iIntValue8;
                } else {
                    i13 = iIntValue7;
                    i14 = iIntValue2;
                    i15 = 0;
                }
                return c3273dc.k(interfaceC2457w, iIntValue6, iIntValue5, iIntValue, i14, iIntValue3, iIntValue4, i13, i15, d.b(0, 0, 0, 0, 15, null), c3273dc.labelPosition instanceof AbstractC3554wb.a, c3273dc.labelProgress.invoke());
            }
            i22++;
            iIntValue = iIntValue;
            iIntValue4 = iIntValue4;
            c3273dc = this;
        }
        b.f("Collection contains no element matching the predicate.");
        throw new KotlinNothingValueException();
    }

    private final int n(List<? extends InterfaceC2454v> measurables, int height, p<? super InterfaceC2454v, ? super Integer, Integer> intrinsicMeasurer) {
        InterfaceC2454v interfaceC2454v;
        InterfaceC2454v interfaceC2454v2;
        InterfaceC2454v interfaceC2454v3;
        InterfaceC2454v interfaceC2454v4;
        InterfaceC2454v interfaceC2454v5;
        InterfaceC2454v interfaceC2454v6;
        int size = measurables.size();
        for (int i11 = 0; i11 < size; i11++) {
            InterfaceC2454v interfaceC2454v7 = measurables.get(i11);
            if (s.e(p1.b(interfaceC2454v7), "TextField")) {
                int iIntValue = intrinsicMeasurer.invoke(interfaceC2454v7, Integer.valueOf(height)).intValue();
                int size2 = measurables.size();
                int i12 = 0;
                while (true) {
                    interfaceC2454v = null;
                    if (i12 >= size2) {
                        interfaceC2454v2 = null;
                        break;
                    }
                    interfaceC2454v2 = measurables.get(i12);
                    if (s.e(p1.b(interfaceC2454v2), "Label")) {
                        break;
                    }
                    i12++;
                }
                InterfaceC2454v interfaceC2454v8 = interfaceC2454v2;
                int iIntValue2 = interfaceC2454v8 != null ? intrinsicMeasurer.invoke(interfaceC2454v8, Integer.valueOf(height)).intValue() : 0;
                int size3 = measurables.size();
                int i13 = 0;
                while (true) {
                    if (i13 >= size3) {
                        interfaceC2454v3 = null;
                        break;
                    }
                    interfaceC2454v3 = measurables.get(i13);
                    if (s.e(p1.b(interfaceC2454v3), "Trailing")) {
                        break;
                    }
                    i13++;
                }
                InterfaceC2454v interfaceC2454v9 = interfaceC2454v3;
                int iIntValue3 = interfaceC2454v9 != null ? intrinsicMeasurer.invoke(interfaceC2454v9, Integer.valueOf(height)).intValue() : 0;
                int size4 = measurables.size();
                int i14 = 0;
                while (true) {
                    if (i14 >= size4) {
                        interfaceC2454v4 = null;
                        break;
                    }
                    interfaceC2454v4 = measurables.get(i14);
                    if (s.e(p1.b(interfaceC2454v4), "Prefix")) {
                        break;
                    }
                    i14++;
                }
                InterfaceC2454v interfaceC2454v10 = interfaceC2454v4;
                int iIntValue4 = interfaceC2454v10 != null ? intrinsicMeasurer.invoke(interfaceC2454v10, Integer.valueOf(height)).intValue() : 0;
                int size5 = measurables.size();
                int i15 = 0;
                while (true) {
                    if (i15 >= size5) {
                        interfaceC2454v5 = null;
                        break;
                    }
                    interfaceC2454v5 = measurables.get(i15);
                    if (s.e(p1.b(interfaceC2454v5), "Suffix")) {
                        break;
                    }
                    i15++;
                }
                InterfaceC2454v interfaceC2454v11 = interfaceC2454v5;
                int iIntValue5 = interfaceC2454v11 != null ? intrinsicMeasurer.invoke(interfaceC2454v11, Integer.valueOf(height)).intValue() : 0;
                int size6 = measurables.size();
                int i16 = 0;
                while (true) {
                    if (i16 >= size6) {
                        interfaceC2454v6 = null;
                        break;
                    }
                    interfaceC2454v6 = measurables.get(i16);
                    if (s.e(p1.b(interfaceC2454v6), "Leading")) {
                        break;
                    }
                    i16++;
                }
                InterfaceC2454v interfaceC2454v12 = interfaceC2454v6;
                int iIntValue6 = interfaceC2454v12 != null ? intrinsicMeasurer.invoke(interfaceC2454v12, Integer.valueOf(height)).intValue() : 0;
                int size7 = measurables.size();
                int i17 = 0;
                while (true) {
                    if (i17 >= size7) {
                        break;
                    }
                    InterfaceC2454v interfaceC2454v13 = measurables.get(i17);
                    if (s.e(p1.b(interfaceC2454v13), "Hint")) {
                        interfaceC2454v = interfaceC2454v13;
                        break;
                    }
                    i17++;
                }
                InterfaceC2454v interfaceC2454v14 = interfaceC2454v;
                return l(iIntValue6, iIntValue3, iIntValue4, iIntValue5, iIntValue, iIntValue2, interfaceC2454v14 != null ? intrinsicMeasurer.invoke(interfaceC2454v14, Integer.valueOf(height)).intValue() : 0, d.b(0, 0, 0, 0, 15, null));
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
    public static final j0 q(n0 n0Var, boolean z11, C3273dc c3273dc, int i11, int i12, InterfaceC2461x0 interfaceC2461x0, int i13, int i14, AbstractC2444s1 abstractC2444s1, AbstractC2444s1 abstractC2444s12, AbstractC2444s1 abstractC2444s13, AbstractC2444s1 abstractC2444s14, AbstractC2444s1 abstractC2444s15, AbstractC2444s1 abstractC2444s16, AbstractC2444s1 abstractC2444s17, AbstractC2444s1 abstractC2444s18, float f11, AbstractC2444s1.a aVar) {
        InterfaceC2461x0 interfaceC2461x02;
        int iO0;
        int i15;
        if (n0Var.f45123a != 0) {
            if (z11) {
                interfaceC2461x02 = interfaceC2461x0;
                i15 = 0;
            } else {
                if (c3273dc.singleLine) {
                    iO0 = o4.e.INSTANCE.i().a(((AbstractC2444s1) n0Var.f45123a).getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_HEIGHT java.lang.String(), i11);
                    interfaceC2461x02 = interfaceC2461x0;
                } else {
                    interfaceC2461x02 = interfaceC2461x0;
                    iO0 = i12 + interfaceC2461x02.O0(c3273dc.minimizedLabelHalfHeight);
                }
                i15 = iO0;
            }
            int i16 = z11 ? 0 : i12;
            T t11 = n0Var.f45123a;
            c3273dc.t(aVar, i13, i14, abstractC2444s1, (AbstractC2444s1) t11, abstractC2444s12, abstractC2444s13, abstractC2444s14, abstractC2444s15, abstractC2444s16, abstractC2444s17, abstractC2444s18, i15, i16, z11, f11, i12 + (z11 ? 0 : ((AbstractC2444s1) t11).getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_HEIGHT java.lang.String()), interfaceC2461x02.getLayoutDirection());
        } else {
            c3273dc.u(aVar, i13, i14, abstractC2444s1, abstractC2444s12, abstractC2444s13, abstractC2444s14, abstractC2444s15, abstractC2444s16, abstractC2444s17, abstractC2444s18, interfaceC2461x0.getDensity());
        }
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

    private final void t(AbstractC2444s1.a aVar, int i11, int i12, AbstractC2444s1 abstractC2444s1, AbstractC2444s1 abstractC2444s12, AbstractC2444s1 abstractC2444s13, AbstractC2444s1 abstractC2444s14, AbstractC2444s1 abstractC2444s15, AbstractC2444s1 abstractC2444s16, AbstractC2444s1 abstractC2444s17, AbstractC2444s1 abstractC2444s18, AbstractC2444s1 abstractC2444s19, int i13, int i14, boolean z11, float f11, int i15, u uVar) {
        int i16 = z11 ? abstractC2444s12.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_HEIGHT java.lang.String() : 0;
        AbstractC2444s1.a.C(aVar, abstractC2444s18, 0, i16, 0.0f, 4, null);
        int iA = (i12 - p1.a(abstractC2444s19)) - (z11 ? abstractC2444s12.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_HEIGHT java.lang.String() : 0);
        if (abstractC2444s14 != null) {
            AbstractC2444s1.a.M(aVar, abstractC2444s14, 0, i16 + o4.e.INSTANCE.i().a(abstractC2444s14.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_HEIGHT java.lang.String(), iA), 0.0f, 4, null);
        }
        int iC = c.c(i13, i14, f11);
        if (z11) {
            AbstractC2444s1.a.C(aVar, abstractC2444s12, q2.H(this.labelPosition).a(abstractC2444s12.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_WIDTH java.lang.String(), i11, uVar), iC, 0.0f, 4, null);
        } else {
            int iC2 = uVar == u.Ltr ? p1.c(abstractC2444s14) : p1.c(abstractC2444s15);
            AbstractC2444s1.a.C(aVar, abstractC2444s12, c.c(q2.D(this.labelPosition).a(abstractC2444s12.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_WIDTH java.lang.String(), (i11 - p1.c(abstractC2444s14)) - p1.c(abstractC2444s15), uVar) + iC2, q2.H(this.labelPosition).a(abstractC2444s12.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_WIDTH java.lang.String(), (i11 - p1.c(abstractC2444s14)) - p1.c(abstractC2444s15), uVar) + iC2, f11), iC, 0.0f, 4, null);
        }
        if (abstractC2444s16 != null) {
            AbstractC2444s1.a.M(aVar, abstractC2444s16, p1.c(abstractC2444s14), i16 + i15, 0.0f, 4, null);
        }
        int iC3 = p1.c(abstractC2444s14) + p1.c(abstractC2444s16);
        int i17 = i16 + i15;
        AbstractC2444s1.a.M(aVar, abstractC2444s1, iC3, i17, 0.0f, 4, null);
        if (abstractC2444s13 != null) {
            AbstractC2444s1.a.M(aVar, abstractC2444s13, iC3, i17, 0.0f, 4, null);
        }
        if (abstractC2444s17 != null) {
            AbstractC2444s1.a.M(aVar, abstractC2444s17, (i11 - p1.c(abstractC2444s15)) - abstractC2444s17.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_WIDTH java.lang.String(), i17, 0.0f, 4, null);
        }
        if (abstractC2444s15 != null) {
            AbstractC2444s1.a.M(aVar, abstractC2444s15, i11 - abstractC2444s15.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_WIDTH java.lang.String(), i16 + o4.e.INSTANCE.i().a(abstractC2444s15.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_HEIGHT java.lang.String(), iA), 0.0f, 4, null);
        }
        if (abstractC2444s19 != null) {
            AbstractC2444s1.a.M(aVar, abstractC2444s19, 0, i16 + iA, 0.0f, 4, null);
        }
    }

    private final void u(AbstractC2444s1.a aVar, int i11, int i12, AbstractC2444s1 abstractC2444s1, AbstractC2444s1 abstractC2444s12, AbstractC2444s1 abstractC2444s13, AbstractC2444s1 abstractC2444s14, AbstractC2444s1 abstractC2444s15, AbstractC2444s1 abstractC2444s16, AbstractC2444s1 abstractC2444s17, AbstractC2444s1 abstractC2444s18, float f11) {
        AbstractC2444s1.a.G(aVar, abstractC2444s17, o.INSTANCE.b(), 0.0f, 2, null);
        int iA = i12 - p1.a(abstractC2444s18);
        int iE = b40.a.e(this.paddingValues.getTop() * f11);
        if (abstractC2444s13 != null) {
            AbstractC2444s1.a.M(aVar, abstractC2444s13, 0, o4.e.INSTANCE.i().a(abstractC2444s13.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_HEIGHT java.lang.String(), iA), 0.0f, 4, null);
        }
        if (abstractC2444s15 != null) {
            AbstractC2444s1.a.M(aVar, abstractC2444s15, p1.c(abstractC2444s13), v(this, iA, iE, abstractC2444s15), 0.0f, 4, null);
        }
        int iC = p1.c(abstractC2444s15) + p1.c(abstractC2444s13);
        AbstractC2444s1.a.M(aVar, abstractC2444s1, iC, v(this, iA, iE, abstractC2444s1), 0.0f, 4, null);
        if (abstractC2444s12 != null) {
            AbstractC2444s1.a.M(aVar, abstractC2444s12, iC, v(this, iA, iE, abstractC2444s12), 0.0f, 4, null);
        }
        if (abstractC2444s16 != null) {
            AbstractC2444s1.a.M(aVar, abstractC2444s16, (i11 - p1.c(abstractC2444s14)) - abstractC2444s16.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_WIDTH java.lang.String(), v(this, iA, iE, abstractC2444s16), 0.0f, 4, null);
        }
        if (abstractC2444s14 != null) {
            AbstractC2444s1.a.M(aVar, abstractC2444s14, i11 - abstractC2444s14.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_WIDTH java.lang.String(), o4.e.INSTANCE.i().a(abstractC2444s14.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_HEIGHT java.lang.String(), iA), 0.0f, 4, null);
        }
        if (abstractC2444s18 != null) {
            AbstractC2444s1.a.M(aVar, abstractC2444s18, 0, iA, 0.0f, 4, null);
        }
    }

    private static final int v(C3273dc c3273dc, int i11, int i12, AbstractC2444s1 abstractC2444s1) {
        return c3273dc.singleLine ? o4.e.INSTANCE.i().a(abstractC2444s1.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_HEIGHT java.lang.String(), i11) : i12;
    }

    @Override // kotlin.InterfaceC2455v0
    public int a(InterfaceC2457w interfaceC2457w, List<? extends InterfaceC2454v> list, int i11) {
        return n(list, i11, new p() { // from class: v3.yb
            @Override // z30.p
            public final Object invoke(Object obj, Object obj2) {
                return Integer.valueOf(C3273dc.s((InterfaceC2454v) obj, ((Integer) obj2).intValue()));
            }
        });
    }

    @Override // kotlin.InterfaceC2455v0
    public int d(InterfaceC2457w interfaceC2457w, List<? extends InterfaceC2454v> list, int i11) {
        return n(list, i11, new p() { // from class: v3.zb
            @Override // z30.p
            public final Object invoke(Object obj, Object obj2) {
                return Integer.valueOf(C3273dc.p((InterfaceC2454v) obj, ((Integer) obj2).intValue()));
            }
        });
    }

    /* JADX WARN: Multi-variable type inference failed */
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
        int i11;
        InterfaceC2451u0 interfaceC2451u06;
        InterfaceC2451u0 interfaceC2451u07;
        final float fInvoke = this.labelProgress.invoke();
        int iO0 = interfaceC2461x0.O0(this.paddingValues.getTop());
        int iO02 = interfaceC2461x0.O0(this.paddingValues.getBottom());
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
        final boolean z11 = this.labelPosition instanceof AbstractC3554wb.a;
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
        if (z11) {
            iW = interfaceC2451u012 != null ? interfaceC2451u012.W(l6.c.n(j11)) : 0;
        } else {
            n0Var.f45123a = interfaceC2451u012 != null ? interfaceC2451u012.n0(d.i(j13, -iC4, -iO02)) : 0;
            iW = 0;
        }
        int size6 = list.size();
        int i17 = 0;
        while (true) {
            if (i17 >= size6) {
                i11 = iO02;
                interfaceC2451u06 = null;
                break;
            }
            interfaceC2451u06 = list.get(i17);
            i11 = iO02;
            if (s.e(C2387e0.a(interfaceC2451u06), "Supporting")) {
                break;
            }
            i17++;
            iO02 = i11;
        }
        InterfaceC2451u0 interfaceC2451u013 = interfaceC2451u06;
        int iW2 = interfaceC2451u013 != null ? interfaceC2451u013.W(l6.c.n(j11)) : 0;
        int iA = p1.a((AbstractC2444s1) n0Var.f45123a) + iW + iO0;
        long jI = d.i(l6.c.d(j11, 0, 0, 0, 0, 11, null), -iC4, ((-iA) - i11) - iW2);
        int size7 = list.size();
        int i18 = 0;
        while (i18 < size7) {
            InterfaceC2451u0 interfaceC2451u014 = list.get(i18);
            int i19 = size7;
            int i21 = iA;
            if (s.e(C2387e0.a(interfaceC2451u014), "TextField")) {
                final AbstractC2444s1 abstractC2444s1N05 = interfaceC2451u014.n0(jI);
                long jD2 = l6.c.d(jI, 0, 0, 0, 0, 14, null);
                int size8 = list.size();
                int i22 = 0;
                while (true) {
                    if (i22 >= size8) {
                        interfaceC2451u07 = null;
                        break;
                    }
                    interfaceC2451u07 = list.get(i22);
                    int i23 = size8;
                    if (s.e(C2387e0.a(interfaceC2451u07), "Hint")) {
                        break;
                    }
                    i22++;
                    size8 = i23;
                }
                InterfaceC2451u0 interfaceC2451u015 = interfaceC2451u07;
                AbstractC2444s1 abstractC2444s1N06 = interfaceC2451u015 != null ? interfaceC2451u015.n0(jD2) : null;
                int iMax5 = Math.max(iMax4, Math.max(p1.a(abstractC2444s1N05), p1.a(abstractC2444s1N06)) + i21 + i11);
                long j14 = j13;
                final int i24 = iO0;
                final n0 n0Var2 = n0Var;
                final int iL = l(p1.c(abstractC2444s1N03), p1.c(abstractC2444s1N0), p1.c(abstractC2444s1N04), p1.c(abstractC2444s1N02), abstractC2444s1N05.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_WIDTH java.lang.String(), p1.c((AbstractC2444s1) n0Var.f45123a), p1.c(abstractC2444s1N06), j11);
                if (z11) {
                    n0Var2.f45123a = interfaceC2451u012 != null ? interfaceC2451u012.n0(l6.c.d(j14, 0, iL, 0, iW, 5, null)) : 0;
                }
                final AbstractC2444s1 abstractC2444s1N07 = interfaceC2451u013 != null ? interfaceC2451u013.n0(l6.c.d(d.j(j14, 0, -iMax5, 1, null), 0, iL, 0, 0, 9, null)) : null;
                int iA2 = p1.a(abstractC2444s1N07);
                int iK = k(interfaceC2461x0, abstractC2444s1N05.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_HEIGHT java.lang.String(), p1.a((AbstractC2444s1) n0Var2.f45123a), p1.a(abstractC2444s1N03), p1.a(abstractC2444s1N0), p1.a(abstractC2444s1N04), p1.a(abstractC2444s1N02), p1.a(abstractC2444s1N06), p1.a(abstractC2444s1N07), j11, z11, fInvoke);
                final int iA3 = (iK - iA2) - (z11 ? p1.a((AbstractC2444s1) n0Var2.f45123a) : 0);
                int size9 = list.size();
                int i25 = 0;
                while (i25 < size9) {
                    InterfaceC2451u0 interfaceC2451u016 = list.get(i25);
                    if (s.e(C2387e0.a(interfaceC2451u016), "Container")) {
                        final AbstractC2444s1 abstractC2444s1N08 = interfaceC2451u016.n0(d.a(iL != Integer.MAX_VALUE ? iL : 0, iL, iA3 != Integer.MAX_VALUE ? iA3 : 0, iA3));
                        final int i26 = iK;
                        final AbstractC2444s1 abstractC2444s1 = abstractC2444s1N03;
                        final AbstractC2444s1 abstractC2444s12 = abstractC2444s1N0;
                        final AbstractC2444s1 abstractC2444s13 = abstractC2444s1N04;
                        final AbstractC2444s1 abstractC2444s14 = abstractC2444s1N02;
                        final AbstractC2444s1 abstractC2444s15 = abstractC2444s1N06;
                        return InterfaceC2461x0.U1(interfaceC2461x0, iL, i26, null, new l() { // from class: v3.ac
                            @Override // z30.l
                            public final Object invoke(Object obj) {
                                return C3273dc.q(n0Var2, z11, this, iA3, i24, interfaceC2461x0, iL, i26, abstractC2444s1N05, abstractC2444s15, abstractC2444s1, abstractC2444s12, abstractC2444s13, abstractC2444s14, abstractC2444s1N08, abstractC2444s1N07, fInvoke, (AbstractC2444s1.a) obj);
                            }
                        }, 4, null);
                    }
                    i25++;
                    iK = iK;
                    iA3 = iA3;
                }
                b.f("Collection contains no element matching the predicate.");
                throw new KotlinNothingValueException();
            }
            i18++;
            n0Var = n0Var;
            size7 = i19;
            iA = i21;
            jI = jI;
            iO0 = iO0;
        }
        b.f("Collection contains no element matching the predicate.");
        throw new KotlinNothingValueException();
    }

    @Override // kotlin.InterfaceC2455v0
    public int i(InterfaceC2457w interfaceC2457w, List<? extends InterfaceC2454v> list, int i11) {
        return m(interfaceC2457w, list, i11, new p() { // from class: v3.bc
            @Override // z30.p
            public final Object invoke(Object obj, Object obj2) {
                return Integer.valueOf(C3273dc.r((InterfaceC2454v) obj, ((Integer) obj2).intValue()));
            }
        });
    }

    @Override // kotlin.InterfaceC2455v0
    public int j(InterfaceC2457w interfaceC2457w, List<? extends InterfaceC2454v> list, int i11) {
        return m(interfaceC2457w, list, i11, new p() { // from class: v3.cc
            @Override // z30.p
            public final Object invoke(Object obj, Object obj2) {
                return Integer.valueOf(C3273dc.o((InterfaceC2454v) obj, ((Integer) obj2).intValue()));
            }
        });
    }

    private C3273dc(boolean z11, AbstractC3554wb abstractC3554wb, l1 l1Var, h3 h3Var, float f11) {
        this.singleLine = z11;
        this.labelPosition = abstractC3554wb;
        this.labelProgress = l1Var;
        this.paddingValues = h3Var;
        this.minimizedLabelHalfHeight = f11;
    }
}

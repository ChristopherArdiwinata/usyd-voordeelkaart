package a5;

import a5.h;
import com.adyen.threeds2.R;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;

/* JADX INFO: compiled from: PathNode.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0010\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0014\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\b\u0004\u001a;\u0010\n\u001a\u00020\t*\u00020\u00002\u0016\u0010\u0004\u001a\u0012\u0012\u0004\u0012\u00020\u00020\u0001j\b\u0012\u0004\u0012\u00020\u0002`\u00032\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0000¢\u0006\u0004\b\n\u0010\u000b\u001a-\u0010\r\u001a\u00020\t2\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00020\f2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\r\u0010\u000e\u001a-\u0010\u000f\u001a\u00020\t2\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00020\f2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u000f\u0010\u000e¨\u0006\u0010"}, d2 = {"", "Ljava/util/ArrayList;", "La5/h;", "Lkotlin/collections/ArrayList;", "nodes", "", "args", "", "count", "Ll30/j0;", "a", "(CLjava/util/ArrayList;[FI)V", "", "b", "(Ljava/util/List;[FI)V", "c", "ui-graphics"}, k = 2, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class i {
    public static final void a(char c11, ArrayList<h> arrayList, float[] fArr, int i11) {
        int i12 = 0;
        switch (c11) {
            case R.styleable.AppCompatTheme_dividerVertical /* 65 */:
                int i13 = i11 - 7;
                for (int i14 = 0; i14 <= i13; i14 += 7) {
                    arrayList.add(new h.ArcTo(fArr[i14], fArr[i14 + 1], fArr[i14 + 2], Float.compare(fArr[i14 + 3], 0.0f) != 0, Float.compare(fArr[i14 + 4], 0.0f) != 0, fArr[i14 + 5], fArr[i14 + 6]));
                }
                return;
            case R.styleable.AppCompatTheme_dropdownListPreferredItemHeight /* 67 */:
                int i15 = i11 - 6;
                while (i12 <= i15) {
                    arrayList.add(new h.CurveTo(fArr[i12], fArr[i12 + 1], fArr[i12 + 2], fArr[i12 + 3], fArr[i12 + 4], fArr[i12 + 5]));
                    i12 += 6;
                }
                return;
            case R.styleable.AppCompatTheme_imageButtonStyle /* 72 */:
                int i16 = i11 - 1;
                while (i12 <= i16) {
                    arrayList.add(new h.HorizontalTo(fArr[i12]));
                    i12++;
                }
                return;
            case 'L':
                int i17 = i11 - 2;
                while (i12 <= i17) {
                    arrayList.add(new h.LineTo(fArr[i12], fArr[i12 + 1]));
                    i12 += 2;
                }
                return;
            case R.styleable.AppCompatTheme_listMenuViewStyle /* 77 */:
                b(arrayList, fArr, i11);
                return;
            case R.styleable.AppCompatTheme_listPreferredItemHeightSmall /* 81 */:
                int i18 = i11 - 4;
                while (i12 <= i18) {
                    arrayList.add(new h.QuadTo(fArr[i12], fArr[i12 + 1], fArr[i12 + 2], fArr[i12 + 3]));
                    i12 += 4;
                }
                return;
            case R.styleable.AppCompatTheme_listPreferredItemPaddingLeft /* 83 */:
                int i19 = i11 - 4;
                while (i12 <= i19) {
                    arrayList.add(new h.ReflectiveCurveTo(fArr[i12], fArr[i12 + 1], fArr[i12 + 2], fArr[i12 + 3]));
                    i12 += 4;
                }
                return;
            case R.styleable.AppCompatTheme_listPreferredItemPaddingRight /* 84 */:
                int i21 = i11 - 2;
                while (i12 <= i21) {
                    arrayList.add(new h.ReflectiveQuadTo(fArr[i12], fArr[i12 + 1]));
                    i12 += 2;
                }
                return;
            case R.styleable.AppCompatTheme_panelBackground /* 86 */:
                int i22 = i11 - 1;
                while (i12 <= i22) {
                    arrayList.add(new h.VerticalTo(fArr[i12]));
                    i12++;
                }
                return;
            case R.styleable.AppCompatTheme_popupWindowStyle /* 90 */:
            case R.styleable.AppCompatTheme_windowFixedWidthMajor /* 122 */:
                arrayList.add(h.b.f745c);
                return;
            case R.styleable.AppCompatTheme_selectableItemBackground /* 97 */:
                int i23 = i11 - 7;
                for (int i24 = 0; i24 <= i23; i24 += 7) {
                    arrayList.add(new h.RelativeArcTo(fArr[i24], fArr[i24 + 1], fArr[i24 + 2], Float.compare(fArr[i24 + 3], 0.0f) != 0, Float.compare(fArr[i24 + 4], 0.0f) != 0, fArr[i24 + 5], fArr[i24 + 6]));
                }
                return;
            case R.styleable.AppCompatTheme_spinnerDropDownItemStyle /* 99 */:
                int i25 = i11 - 6;
                while (i12 <= i25) {
                    arrayList.add(new h.RelativeCurveTo(fArr[i12], fArr[i12 + 1], fArr[i12 + 2], fArr[i12 + 3], fArr[i12 + 4], fArr[i12 + 5]));
                    i12 += 6;
                }
                return;
            case 'h':
                int i26 = i11 - 1;
                while (i12 <= i26) {
                    arrayList.add(new h.RelativeHorizontalTo(fArr[i12]));
                    i12++;
                }
                return;
            case 'l':
                int i27 = i11 - 2;
                while (i12 <= i27) {
                    arrayList.add(new h.RelativeLineTo(fArr[i12], fArr[i12 + 1]));
                    i12 += 2;
                }
                return;
            case 'm':
                c(arrayList, fArr, i11);
                return;
            case R.styleable.AppCompatTheme_toolbarStyle /* 113 */:
                int i28 = i11 - 4;
                while (i12 <= i28) {
                    arrayList.add(new h.RelativeQuadTo(fArr[i12], fArr[i12 + 1], fArr[i12 + 2], fArr[i12 + 3]));
                    i12 += 4;
                }
                return;
            case R.styleable.AppCompatTheme_tooltipFrameBackground /* 115 */:
                int i29 = i11 - 4;
                while (i12 <= i29) {
                    arrayList.add(new h.RelativeReflectiveCurveTo(fArr[i12], fArr[i12 + 1], fArr[i12 + 2], fArr[i12 + 3]));
                    i12 += 4;
                }
                return;
            case R.styleable.AppCompatTheme_viewInflaterClass /* 116 */:
                int i31 = i11 - 2;
                while (i12 <= i31) {
                    arrayList.add(new h.RelativeReflectiveQuadTo(fArr[i12], fArr[i12 + 1]));
                    i12 += 2;
                }
                return;
            case R.styleable.AppCompatTheme_windowActionBarOverlay /* 118 */:
                int i32 = i11 - 1;
                while (i12 <= i32) {
                    arrayList.add(new h.RelativeVerticalTo(fArr[i12]));
                    i12++;
                }
                return;
            default:
                throw new IllegalArgumentException("Unknown command for: " + c11);
        }
    }

    private static final void b(List<h> list, float[] fArr, int i11) {
        int i12 = i11 - 2;
        if (i12 >= 0) {
            list.add(new h.MoveTo(fArr[0], fArr[1]));
            for (int i13 = 2; i13 <= i12; i13 += 2) {
                list.add(new h.LineTo(fArr[i13], fArr[i13 + 1]));
            }
        }
    }

    private static final void c(List<h> list, float[] fArr, int i11) {
        int i12 = i11 - 2;
        if (i12 >= 0) {
            list.add(new h.RelativeMoveTo(fArr[0], fArr[1]));
            for (int i13 = 2; i13 <= i12; i13 += 2) {
                list.add(new h.RelativeLineTo(fArr[i13], fArr[i13 + 1]));
            }
        }
    }
}

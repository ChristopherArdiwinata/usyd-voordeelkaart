package com.ovolab.asw.consumer2.network.model;

import com.adyen.threeds2.R;
import com.ovolab.asw.consumer2.network.model.product.VariantMatrix;
import com.ovolab.asw.consumer2.network.model.product.VariantValueCategory;
import java.io.IOException;
import java.util.Comparator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.u;
import kotlin.jvm.internal.s;
import o30.a;

/* JADX INFO: compiled from: ListExt.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u0016\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\b\u0012\u0004\u0012\u00020\u00020\u0001\u001a\u0016\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0004"}, d2 = {"sortBySizeOrColorCode", "", "Lcom/ovolab/asw/consumer2/network/model/product/VariantMatrix;", "sortByName", "network_appRelease"}, k = 2, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class ListExtKt {
    public static final List<VariantMatrix> sortByName(List<VariantMatrix> list) {
        s.i(list, "<this>");
        return u.Y0(list, new Comparator() { // from class: com.ovolab.asw.consumer2.network.model.ListExtKt$sortByName$$inlined$sortedBy$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t11, T t12) throws IOException {
                String string;
                String name;
                String name2;
                VariantValueCategory variantValueCategory = ((VariantMatrix) t11).getVariantValueCategory();
                String string2 = null;
                if (variantValueCategory == null || (name2 = variantValueCategory.getName()) == null) {
                    string = null;
                } else {
                    StringBuilder sb2 = new StringBuilder();
                    int length = name2.length();
                    for (int i11 = 0; i11 < length; i11++) {
                        char cCharAt = name2.charAt(i11);
                        if (Character.isLetter(cCharAt)) {
                            sb2.append(cCharAt);
                        }
                    }
                    string = sb2.toString();
                }
                VariantValueCategory variantValueCategory2 = ((VariantMatrix) t12).getVariantValueCategory();
                if (variantValueCategory2 != null && (name = variantValueCategory2.getName()) != null) {
                    StringBuilder sb3 = new StringBuilder();
                    int length2 = name.length();
                    for (int i12 = 0; i12 < length2; i12++) {
                        char cCharAt2 = name.charAt(i12);
                        if (Character.isLetter(cCharAt2)) {
                            sb3.append(cCharAt2);
                        }
                    }
                    string2 = sb3.toString();
                }
                return a.e(string, string2);
            }
        });
    }

    public static final List<VariantMatrix> sortBySizeOrColorCode(List<VariantMatrix> list) {
        s.i(list, "<this>");
        return u.Y0(list, new Comparator() { // from class: com.ovolab.asw.consumer2.network.model.ListExtKt$sortBySizeOrColorCode$$inlined$sortedBy$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t11, T t12) throws IOException {
                String string;
                String name;
                String name2;
                VariantValueCategory variantValueCategory = ((VariantMatrix) t11).getVariantValueCategory();
                String string2 = null;
                if (variantValueCategory == null || (name2 = variantValueCategory.getName()) == null) {
                    string = null;
                } else {
                    StringBuilder sb2 = new StringBuilder();
                    int length = name2.length();
                    for (int i11 = 0; i11 < length; i11++) {
                        char cCharAt = name2.charAt(i11);
                        if (Character.isDigit(cCharAt)) {
                            sb2.append(cCharAt);
                        }
                    }
                    string = sb2.toString();
                }
                VariantValueCategory variantValueCategory2 = ((VariantMatrix) t12).getVariantValueCategory();
                if (variantValueCategory2 != null && (name = variantValueCategory2.getName()) != null) {
                    StringBuilder sb3 = new StringBuilder();
                    int length2 = name.length();
                    for (int i12 = 0; i12 < length2; i12++) {
                        char cCharAt2 = name.charAt(i12);
                        if (Character.isDigit(cCharAt2)) {
                            sb3.append(cCharAt2);
                        }
                    }
                    string2 = sb3.toString();
                }
                return a.e(string, string2);
            }
        });
    }
}

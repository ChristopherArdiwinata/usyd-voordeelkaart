package com.google.android.flexbox;

import android.view.View;
import java.util.List;

/* JADX INFO: compiled from: FlexContainer.java */
/* JADX INFO: loaded from: classes4.dex */
interface a {
    void c(View view, int i11, int i12, c cVar);

    int d(int i11, int i12, int i13);

    int getAlignContent();

    int getAlignItems();

    int getFlexDirection();

    int getFlexItemCount();

    List<c> getFlexLinesInternal();

    int getFlexWrap();

    int getLargestMainSize();

    int getMaxLine();

    int getPaddingBottom();

    int getPaddingEnd();

    int getPaddingLeft();

    int getPaddingRight();

    int getPaddingStart();

    int getPaddingTop();

    int getSumOfCrossSize();

    View h(int i11);

    int j(int i11, int i12, int i13);

    int k(View view);

    void l(c cVar);

    View m(int i11);

    void n(int i11, View view);

    int o(View view, int i11, int i12);

    boolean p();

    void setFlexLines(List<c> list);
}

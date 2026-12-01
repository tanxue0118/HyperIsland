package p050v;

import android.view.KeyEvent;
import p004b0.a;
import p028k1.w;

/* JADX INFO: loaded from: classes.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f4969a;

    /* JADX WARN: Code duplicated, block: B:104:0x019f  */
    /* JADX WARN: Code duplicated, block: B:112:0x01c8  */
    /* JADX WARN: Code duplicated, block: B:115:0x01d3  */
    /* JADX WARN: Code duplicated, block: B:118:0x01de  */
    /* JADX WARN: Code duplicated, block: B:20:0x0047  */
    /* JADX WARN: Code duplicated, block: B:54:0x00d1  */
    public int a(KeyEvent keyEvent) {
        int i2 = 42;
        int i3 = 0;
        switch (this.f4969a) {
            case 1:
                if (keyEvent.isShiftPressed() && keyEvent.isCtrlPressed()) {
                    long jC = w.c(keyEvent.getKeyCode());
                    if (a.a(jC, p.f4995i)) {
                        i2 = 35;
                    } else if (a.a(jC, p.f4996j)) {
                        i2 = 36;
                    } else if (a.a(jC, p.f4997k)) {
                        i2 = 38;
                    } else if (a.a(jC, p.f4998l)) {
                        i2 = 37;
                    } else {
                        i2 = 0;
                    }
                } else if (keyEvent.isCtrlPressed()) {
                    long jC2 = w.c(keyEvent.getKeyCode());
                    if (a.a(jC2, p.f4995i)) {
                        i2 = 4;
                    } else if (a.a(jC2, p.f4996j)) {
                        i2 = 3;
                    } else if (a.a(jC2, p.f4997k)) {
                        i2 = 6;
                    } else if (a.a(jC2, p.f4998l)) {
                        i2 = 5;
                    } else if (a.a(jC2, p.f4990c)) {
                        i2 = 20;
                    } else if (a.a(jC2, p.f5006t)) {
                        i2 = 23;
                    } else if (a.a(jC2, p.f5005s)) {
                        i2 = 22;
                    } else if (a.a(jC2, p.f4994h)) {
                        i2 = 43;
                    } else {
                        i2 = 0;
                    }
                } else if (keyEvent.isShiftPressed()) {
                    long jC3 = w.c(keyEvent.getKeyCode());
                    if (a.a(jC3, p.f5001o)) {
                        i2 = 41;
                    } else if (!a.a(jC3, p.f5002p)) {
                        i2 = 0;
                    }
                } else if (keyEvent.isAltPressed()) {
                    long jC4 = w.c(keyEvent.getKeyCode());
                    if (a.a(jC4, p.f5005s)) {
                        i2 = 24;
                    } else if (a.a(jC4, p.f5006t)) {
                        i2 = 25;
                    } else {
                        i2 = 0;
                    }
                } else {
                    i2 = 0;
                }
                if (i2 != 0) {
                    return i2;
                }
                int i4 = g.f4970k;
                if (!keyEvent.isCtrlPressed() || !keyEvent.isShiftPressed()) {
                    if (keyEvent.isCtrlPressed()) {
                        long jC5 = w.c(keyEvent.getKeyCode());
                        if (a.a(jC5, p.f4989b) ? true : a.a(jC5, p.f5003q)) {
                            i3 = 17;
                        } else if (a.a(jC5, p.f4991d)) {
                            i3 = 18;
                        } else if (a.a(jC5, p.f)) {
                            i3 = 19;
                        } else if (a.a(jC5, p.f4988a)) {
                            i3 = 26;
                        } else if (a.a(jC5, p.f4992e)) {
                            i3 = 47;
                        } else if (a.a(jC5, p.f4993g)) {
                            i3 = 46;
                        }
                    } else if (!keyEvent.isCtrlPressed()) {
                        if (keyEvent.isShiftPressed()) {
                            long jC6 = w.c(keyEvent.getKeyCode());
                            if (a.a(jC6, p.f4995i)) {
                                i3 = 27;
                            } else if (a.a(jC6, p.f4996j)) {
                                i3 = 28;
                            } else if (a.a(jC6, p.f4997k)) {
                                i3 = 29;
                            } else if (a.a(jC6, p.f4998l)) {
                                i3 = 30;
                            } else if (a.a(jC6, p.f4999m)) {
                                i3 = 31;
                            } else if (a.a(jC6, p.f5000n)) {
                                i3 = 32;
                            } else if (a.a(jC6, p.f5001o)) {
                                i3 = 39;
                            } else if (a.a(jC6, p.f5002p)) {
                                i3 = 40;
                            } else if (a.a(jC6, p.f5003q)) {
                                i3 = 18;
                            }
                        } else {
                            long jC7 = w.c(keyEvent.getKeyCode());
                            if (a.a(jC7, p.f4995i)) {
                                i3 = 1;
                            } else if (a.a(jC7, p.f4996j)) {
                                i3 = 2;
                            } else if (a.a(jC7, p.f4997k)) {
                                i3 = 11;
                            } else if (a.a(jC7, p.f4998l)) {
                                i3 = 12;
                            } else if (a.a(jC7, p.f4999m)) {
                                i3 = 13;
                            } else if (a.a(jC7, p.f5000n)) {
                                i3 = 14;
                            } else if (a.a(jC7, p.f5001o)) {
                                i3 = 7;
                            } else if (a.a(jC7, p.f5002p)) {
                                i3 = 8;
                            } else if (a.a(jC7, p.f5004r)) {
                                i3 = 44;
                            } else if (a.a(jC7, p.f5005s)) {
                                i3 = 20;
                            } else if (a.a(jC7, p.f5006t)) {
                                i3 = 21;
                            } else if (a.a(jC7, p.f5007u)) {
                                i3 = 18;
                            } else if (a.a(jC7, p.f5008v)) {
                                i3 = 19;
                            } else if (a.a(jC7, p.f5009w)) {
                                i3 = 17;
                            } else if (a.a(jC7, p.f5010x)) {
                                i3 = 45;
                            }
                        }
                    }
                } else if (a.a(w.c(keyEvent.getKeyCode()), p.f4993g)) {
                    i3 = 47;
                }
                return i3;
            default:
                if (keyEvent.isShiftPressed() && keyEvent.isAltPressed()) {
                    long jC8 = w.c(keyEvent.getKeyCode());
                    if (a.a(jC8, p.f4995i)) {
                        i2 = 41;
                    } else if (!a.a(jC8, p.f4996j)) {
                        if (a.a(jC8, p.f4997k)) {
                            i2 = 33;
                        } else if (a.a(jC8, p.f4998l)) {
                            i2 = 34;
                        } else {
                            i2 = 0;
                        }
                    }
                } else if (keyEvent.isAltPressed()) {
                    long jC9 = w.c(keyEvent.getKeyCode());
                    if (a.a(jC9, p.f4995i)) {
                        i2 = 9;
                    } else if (a.a(jC9, p.f4996j)) {
                        i2 = 10;
                    } else if (a.a(jC9, p.f4997k)) {
                        i2 = 15;
                    } else if (a.a(jC9, p.f4998l)) {
                        i2 = 16;
                    } else {
                        i2 = 0;
                    }
                } else {
                    i2 = 0;
                }
                return i2 == 0 ? h.f4971a.a(keyEvent) : i2;
        }
    }

    public f(f fVar) {
        this.f4969a = 1;
    }
}

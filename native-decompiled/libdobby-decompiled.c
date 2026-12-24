// ===== _FINI_1 @ 00010e60 =====

void _FINI_1(void)

{
  (*(code *)PTR___cxa_finalize_000170c8)((int)&DAT_00010e6c + DAT_00010e6c);
  return;
}


// ===== FUN_00010e70 @ 00010e70 =====

void FUN_00010e70(void)

{
  return;
}


// ===== _FINI_0 @ 00010e74 =====

void _FINI_0(void)

{
  return;
}


// ===== FUN_00010ea4 @ 00010ea4 =====

undefined4 FUN_00010ea4(undefined4 *param_1)

{
  return *param_1;
}


// ===== FUN_00010ea8 @ 00010ea8 =====

void FUN_00010ea8(int *param_1,int param_2)

{
  *param_1 = DAT_00010ec0 + 0x10ebc;
  param_1[1] = 0;
  param_1[2] = 0;
  param_1[3] = 0;
  param_1[4] = 0;
  param_1[5] = param_2;
  return;
}


// ===== FUN_00010ec4 @ 00010ec4 =====

int * FUN_00010ec4(int *param_1)

{
  int iVar1;
  
  iVar1 = DAT_00010ee0;
  param_1[4] = 0;
  *param_1 = iVar1 + 0x10edc;
  operator_delete((void *)param_1[1]);
  return param_1;
}


// ===== FUN_00010ee4 @ 00010ee4 =====

void FUN_00010ee4(int param_1)

{
  FUN_0001139e(*(undefined4 *)(param_1 + 0x10));
  return;
}


// ===== FUN_00010eea @ 00010eea =====

undefined4 FUN_00010eea(int param_1)

{
  return *(undefined4 *)(param_1 + 0x10);
}


// ===== FUN_00010eee @ 00010eee =====

void FUN_00010eee(int param_1,undefined4 *param_2)

{
  undefined4 uVar1;
  
  uVar1 = FUN_0001139e(*(undefined4 *)(param_1 + 0x10));
  *param_2 = uVar1;
  if (param_2[2] != param_2[1]) {
    FUN_0001126c(param_2,*(undefined4 *)(param_1 + 0x10));
    return;
  }
  return;
}


// ===== FUN_00010f12 @ 00010f12 =====

void FUN_00010f12(int param_1)

{
  undefined4 uVar1;
  undefined4 *puVar2;
  undefined4 *puVar3;
  undefined4 *puVar4;
  
  puVar3 = *(undefined4 **)(param_1 + 8);
  for (puVar4 = *(undefined4 **)(param_1 + 4); puVar4 != puVar3; puVar4 = puVar4 + 1) {
    puVar2 = (undefined4 *)*puVar4;
    uVar1 = FUN_0001139e(*(undefined4 *)(param_1 + 0x10));
    *puVar2 = uVar1;
    if (puVar2[2] != puVar2[1]) {
      FUN_0001126c(puVar2,*(undefined4 *)(param_1 + 0x10));
    }
    FUN_0001138c(*(undefined4 *)(param_1 + 0x10),puVar2 + 4,puVar2[6]);
  }
  return;
}


// ===== FUN_00010f50 @ 00010f50 =====

void FUN_00010f50(int param_1,undefined4 param_2)

{
  undefined4 local_10;
  int local_c;
  
  local_c = **(int **)(DAT_00010f80 + 0x10f5c);
  local_10 = param_2;
  FUN_00010f88(param_1 + 4,&local_10);
  if (**(int **)(DAT_00010f84 + 0x10f70) != local_c) {
                    /* WARNING: Subroutine does not return */
    __stack_chk_fail();
  }
  return;
}


// ===== FUN_00010f88 @ 00010f88 =====

void FUN_00010f88(undefined4 *param_1,undefined8 *param_2,undefined4 param_3,undefined8 *param_4)

{
  undefined8 *puVar1;
  undefined8 *puVar2;
  undefined8 *puVar3;
  undefined4 *puVar4;
  undefined8 *puVar5;
  int iVar6;
  undefined8 *puVar7;
  uint uVar8;
  undefined4 *puVar9;
  undefined4 *puVar10;
  undefined8 *puVar11;
  undefined8 *puVar12;
  uint uVar13;
  int iVar14;
  undefined8 *puVar15;
  uint uVar16;
  uint uVar17;
  bool bVar18;
  bool bVar19;
  undefined8 uVar20;
  undefined8 uVar21;
  
  puVar15 = (undefined8 *)param_1[2];
  if (puVar15 != (undefined8 *)param_1[1]) {
    *(undefined4 *)param_1[1] = *(undefined4 *)param_2;
    param_1[1] = param_1[1] + 4;
    return;
  }
  puVar11 = (undefined8 *)*param_1;
  puVar7 = (undefined8 *)((int)param_2 + 4);
  if ((param_2 < puVar11) || (puVar15 < puVar7)) {
    iVar6 = (int)puVar15 - (int)puVar11;
    iVar14 = (iVar6 >> 2) + 1;
    param_4 = puVar11;
    puVar1 = puVar15;
    if ((puVar15 < (undefined8 *)((int)puVar11 + iVar14 * 4)) &&
       (uVar13 = (uint)(iVar14 * 3) >> 1, puVar15 < (undefined8 *)((int)puVar11 + uVar13 * 4))) {
      param_4 = (undefined8 *)operator_new(uVar13 << 2);
      puVar2 = (undefined8 *)*param_1;
      puVar1 = (undefined8 *)param_1[1];
      if (puVar2 != puVar1) {
        uVar8 = (int)puVar1 + (-4 - (int)puVar2);
        puVar12 = param_4;
        puVar3 = puVar2;
        if ((0xb < uVar8) && (0xf < (uint)((int)param_4 - (int)puVar2))) {
          uVar16 = (uVar8 >> 2) + 1;
          uVar17 = uVar16 & 0xfffffffc;
          puVar12 = puVar2;
          uVar8 = uVar17;
          puVar3 = param_4;
          do {
            uVar20 = *puVar12;
            uVar21 = puVar12[1];
            puVar12 = puVar12 + 2;
            uVar8 = uVar8 - 4;
            *puVar3 = uVar20;
            puVar3[1] = uVar21;
            puVar3 = puVar3 + 2;
          } while (uVar8 != 0);
          puVar12 = (undefined8 *)((int)param_4 + uVar17 * 4);
          puVar3 = (undefined8 *)((int)puVar2 + uVar17 * 4);
          if (uVar16 == uVar17) goto LAB_0001114c;
        }
        do {
          puVar5 = (undefined8 *)((int)puVar3 + 4);
          *(undefined4 *)puVar12 = *(undefined4 *)puVar3;
          puVar12 = (undefined8 *)((int)puVar12 + 4);
          puVar3 = puVar5;
        } while (puVar5 != puVar1);
      }
LAB_0001114c:
      operator_delete(puVar2);
      puVar1 = (undefined8 *)((int)param_4 + iVar6);
      param_1[2] = (undefined4 *)((int)param_4 + uVar13 * 4);
      *param_1 = param_4;
      param_1[1] = puVar1;
    }
    puVar2 = (undefined8 *)((int)param_4 + iVar6);
    if (puVar2 != puVar1) {
      puVar12 = (undefined8 *)((int)puVar1 + 4);
      uVar13 = (((int)puVar1 + (int)puVar11) - ((int)param_4 + (int)puVar15)) - 4;
      if (uVar13 < 0xdc) {
LAB_0001119e:
        do {
          puVar1 = (undefined8 *)((int)puVar1 - 4);
          *(undefined4 *)((int)puVar12 + -4) = *(undefined4 *)puVar1;
          puVar12 = (undefined8 *)((int)puVar12 + -4);
        } while (puVar1 != puVar2);
      }
      else {
        puVar15 = (undefined8 *)((int)puVar1 - (uVar13 & 0xfffffffc));
        bVar19 = puVar1 <= puVar15;
        bVar18 = puVar15 == puVar1;
        if (!bVar19 || bVar18) {
          puVar4 = (undefined4 *)((int)puVar1 + -4);
          puVar10 = (undefined4 *)((int)puVar4 - (uVar13 & 0xfffffffc));
          bVar19 = puVar4 <= puVar10;
          bVar18 = puVar10 == puVar4;
        }
        if (bVar19 && !bVar18) goto LAB_0001119e;
        uVar8 = (uVar13 >> 2) + 1;
        uVar16 = uVar8 & 0xfffffffc;
        uVar13 = uVar16;
        puVar11 = puVar1;
        puVar15 = puVar12;
        do {
          uVar20 = puVar11[-1];
          uVar13 = uVar13 - 4;
          puVar15[-2] = puVar11[-2];
          puVar15[-1] = uVar20;
          puVar11 = puVar11 + -2;
          puVar15 = puVar15 + -2;
        } while (uVar13 != 0);
        puVar1 = (undefined8 *)((int)puVar1 + uVar16 * -4);
        puVar12 = (undefined8 *)((int)puVar12 + uVar16 * -4);
        if (uVar8 != uVar16) goto LAB_0001119e;
      }
      param_4 = (undefined8 *)*param_1;
    }
    param_4 = (undefined8 *)((int)param_4 + iVar14 * 4);
    param_1[1] = param_4;
    goto LAB_000111b2;
  }
  iVar14 = (int)puVar15 - (int)puVar11;
  iVar6 = (iVar14 >> 2) + 1;
  puVar7 = puVar15;
  puVar1 = puVar11;
  if ((puVar15 < (undefined8 *)((int)puVar11 + iVar6 * 4)) &&
     (uVar13 = (uint)(iVar6 * 3) >> 1, puVar15 < (undefined8 *)((int)puVar11 + uVar13 * 4))) {
    puVar1 = (undefined8 *)operator_new(uVar13 << 2);
    puVar7 = (undefined8 *)*param_1;
    puVar2 = (undefined8 *)param_1[1];
    if (puVar7 != puVar2) {
      uVar8 = (int)puVar2 + (-4 - (int)puVar7);
      puVar12 = puVar1;
      puVar3 = puVar7;
      if ((0xb < uVar8) && (0xf < (uint)((int)puVar1 - (int)puVar7))) {
        uVar16 = (uVar8 >> 2) + 1;
        uVar17 = uVar16 & 0xfffffffc;
        param_4 = (undefined8 *)((int)puVar7 + uVar17 * 4);
        uVar8 = uVar17;
        do {
          uVar20 = *puVar3;
          uVar21 = puVar3[1];
          puVar3 = puVar3 + 2;
          uVar8 = uVar8 - 4;
          *puVar12 = uVar20;
          puVar12[1] = uVar21;
          puVar12 = puVar12 + 2;
        } while (uVar8 != 0);
        puVar12 = (undefined8 *)((int)puVar1 + uVar17 * 4);
        puVar3 = param_4;
        if (uVar16 == uVar17) goto LAB_00011046;
      }
      do {
        param_4 = (undefined8 *)((int)puVar3 + 4);
        *(undefined4 *)puVar12 = *(undefined4 *)puVar3;
        puVar12 = (undefined8 *)((int)puVar12 + 4);
        puVar3 = param_4;
      } while (param_4 != puVar2);
    }
LAB_00011046:
    operator_delete(puVar7);
    puVar7 = (undefined8 *)((int)puVar1 + iVar14);
    param_1[2] = (undefined4 *)((int)puVar1 + uVar13 * 4);
    *param_1 = puVar1;
    param_1[1] = puVar7;
  }
  puVar2 = (undefined8 *)((int)puVar1 + iVar14);
  if (puVar2 != puVar7) {
    puVar10 = (undefined4 *)((int)puVar7 + 4);
    uVar13 = (((int)puVar7 + (int)puVar11) - ((int)puVar1 + (int)puVar15)) - 4;
    if (uVar13 < 0xdc) {
LAB_00011096:
      do {
        puVar10 = puVar10 + -1;
        param_4 = (undefined8 *)((int)puVar7 - 4);
        *puVar10 = *(undefined4 *)param_4;
        puVar7 = param_4;
      } while (param_4 != puVar2);
    }
    else {
      puVar15 = (undefined8 *)((int)puVar7 - (uVar13 & 0xfffffffc));
      bVar19 = puVar7 <= puVar15;
      bVar18 = puVar15 == puVar7;
      if (!bVar19 || bVar18) {
        puVar9 = (undefined4 *)((int)puVar7 + -4);
        puVar4 = (undefined4 *)((int)puVar9 - (uVar13 & 0xfffffffc));
        bVar19 = puVar9 <= puVar4;
        bVar18 = puVar4 == puVar9;
      }
      if (bVar19 && !bVar18) goto LAB_00011096;
      uVar8 = (uVar13 >> 2) + 1;
      uVar16 = uVar8 & 0xfffffffc;
      puVar10 = puVar10 + -uVar16;
      param_4 = (undefined8 *)((int)puVar7 + uVar16 * -4);
      puVar15 = (undefined8 *)((int)puVar7 + -0xc);
      uVar13 = uVar16;
      do {
        uVar20 = puVar7[-1];
        uVar13 = uVar13 - 4;
        *puVar15 = puVar7[-2];
        puVar15[1] = uVar20;
        puVar15 = puVar15 + -2;
        puVar7 = puVar7 + -2;
      } while (uVar13 != 0);
      puVar7 = param_4;
      if (uVar8 != uVar16) goto LAB_00011096;
    }
    puVar1 = (undefined8 *)*param_1;
  }
  param_1[1] = (undefined4 *)((int)puVar1 + iVar6 * 4);
  param_2 = (undefined8 *)((int)puVar1 + ((int)param_2 - (int)puVar11));
  puVar7 = (undefined8 *)((int)param_2 + 4);
LAB_000111b2:
  uVar13 = (int)puVar7 + (-4 - (int)param_2);
  if (0xb < uVar13) {
    param_4 = (undefined8 *)((int)puVar2 - (int)param_2);
  }
  if (0xb < uVar13 && (undefined8 *)0xf < param_4) {
    uVar16 = (uVar13 >> 2) + 1;
    uVar8 = uVar16 & 0xfffffffc;
    puVar11 = (undefined8 *)((int)param_2 + uVar8 * 4);
    puVar15 = (undefined8 *)((int)puVar2 + uVar8 * 4);
    uVar13 = uVar8;
    do {
      uVar20 = *param_2;
      uVar21 = param_2[1];
      param_2 = param_2 + 2;
      uVar13 = uVar13 - 4;
      *puVar2 = uVar20;
      puVar2[1] = uVar21;
      puVar2 = puVar2 + 2;
    } while (uVar13 != 0);
    puVar2 = puVar15;
    param_2 = puVar11;
    if (uVar16 == uVar8) {
      return;
    }
  }
  do {
    puVar15 = (undefined8 *)((int)param_2 + 4);
    *(undefined4 *)puVar2 = *(undefined4 *)param_2;
    puVar2 = (undefined8 *)((int)puVar2 + 4);
    param_2 = puVar15;
  } while (puVar15 != puVar7);
  return;
}


// ===== FUN_00011264 @ 00011264 =====

void FUN_00011264(int param_1,undefined4 param_2)

{
  *(undefined4 *)(param_1 + 0x14) = param_2;
  return;
}


// ===== FUN_00011268 @ 00011268 =====

undefined4 FUN_00011268(int param_1)

{
  return *(undefined4 *)(param_1 + 0x14);
}


// ===== FUN_0001126c @ 0001126c =====

void FUN_0001126c(int *param_1,undefined4 param_2)

{
  int iVar1;
  uint uVar2;
  uint uVar3;
  int iVar4;
  uint uVar5;
  int *piVar6;
  int *piVar7;
  
  piVar7 = (int *)param_1[2];
  for (piVar6 = (int *)param_1[1]; piVar6 != piVar7; piVar6 = piVar6 + 3) {
    iVar4 = piVar6[1];
    iVar1 = FUN_0001139a(param_2);
    uVar5 = *(uint *)(iVar1 + iVar4);
    iVar1 = piVar6[1];
    if (*piVar6 == 0) {
      uVar2 = (*param_1 - iVar1) - 8;
      uVar3 = uVar2;
      if ((int)uVar2 < 0) {
        uVar3 = -uVar2;
      }
      uVar5 = uVar3 | uVar5 & 0xff7ff000;
      if (0 < (int)uVar2) {
        uVar5 = uVar5 | 0x800000;
      }
    }
    iVar4 = FUN_0001139a(param_2);
    *(uint *)(iVar4 + iVar1) = uVar5;
  }
  return;
}


// ===== FUN_000112cc @ 000112cc =====

void FUN_000112cc(int param_1,undefined4 param_2)

{
  undefined4 local_10;
  int local_c;
  
  local_c = **(int **)(DAT_000112fc + 0x112d6);
  local_10 = param_2;
  FUN_0001138c(*(undefined4 *)(param_1 + 0x10),&local_10,4);
  if (**(int **)(DAT_00011300 + 0x112ee) != local_c) {
                    /* WARNING: Subroutine does not return */
    __stack_chk_fail();
  }
  return;
}


// ===== FUN_00011304 @ 00011304 =====

void FUN_00011304(int param_1)

{
  FUN_000113ec(*(undefined4 *)(param_1 + 0x10));
  return;
}


// ===== FUN_0001130c @ 0001130c =====

void FUN_0001130c(int *param_1,undefined4 param_2)

{
  undefined4 uVar1;
  int iVar2;
  undefined4 local_18;
  int local_14;
  
  local_14 = **(int **)(DAT_00011354 + 0x1131a);
  iVar2 = *param_1;
  local_18 = 0xe51ff004;
  FUN_0001138c(*(undefined4 *)(iVar2 + 0x10),&local_18,4);
  uVar1 = FUN_00010eea(iVar2);
  FUN_000113ec(uVar1,param_2);
  if (**(int **)(DAT_00011358 + 0x11346) != local_14) {
                    /* WARNING: Subroutine does not return */
    __stack_chk_fail();
  }
  return;
}


// ===== FUN_0001135c @ 0001135c =====

int * FUN_0001135c(int param_1)

{
  int iVar1;
  int *piVar2;
  undefined4 uVar3;
  undefined4 uVar4;
  
  piVar2 = (int *)operator_new(0x10);
  iVar1 = DAT_00011388;
  uVar3 = *(undefined4 *)(param_1 + 4);
  uVar4 = *(undefined4 *)(param_1 + 8);
  piVar2[2] = 0;
  piVar2[3] = 0;
  *piVar2 = iVar1 + 0x1137c;
  piVar2[1] = 0;
  FUN_0001142c(piVar2 + 1,0,uVar3,uVar4);
  return piVar2;
}


// ===== FUN_0001138c @ 0001138c =====

void FUN_0001138c(int param_1,int param_2,int param_3)

{
  FUN_0001142c(param_1 + 4,*(undefined4 *)(param_1 + 8),param_2,param_2 + param_3);
  return;
}


// ===== FUN_0001139a @ 0001139a =====

undefined4 FUN_0001139a(int param_1)

{
  return *(undefined4 *)(param_1 + 4);
}


// ===== FUN_0001139e @ 0001139e =====

int FUN_0001139e(int param_1)

{
  return *(int *)(param_1 + 8) - *(int *)(param_1 + 4);
}


// ===== FUN_000113a8 @ 000113a8 =====

void FUN_000113a8(int param_1,undefined2 param_2)

{
  undefined2 local_e;
  int local_c;
  
  local_c = **(int **)(DAT_000113e4 + 0x113b2);
  local_e = param_2;
  FUN_0001142c(param_1 + 4,*(undefined4 *)(param_1 + 8),&local_e,&local_c);
  if (**(int **)(DAT_000113e8 + 0x113d4) != local_c) {
                    /* WARNING: Subroutine does not return */
    __stack_chk_fail();
  }
  return;
}


// ===== FUN_000113ec @ 000113ec =====

void FUN_000113ec(int param_1,undefined4 param_2)

{
  undefined4 local_10;
  int local_c;
  
  local_c = **(int **)(DAT_00011424 + 0x113f6);
  local_10 = param_2;
  FUN_0001142c(param_1 + 4,*(undefined4 *)(param_1 + 8),&local_10,&local_c);
  if (**(int **)(DAT_00011428 + 0x11414) != local_c) {
                    /* WARNING: Subroutine does not return */
    __stack_chk_fail();
  }
  return;
}


// ===== FUN_0001142c @ 0001142c =====

void FUN_0001142c(undefined4 *param_1,undefined8 *param_2,undefined8 *param_3,undefined8 *param_4)

{
  undefined8 *puVar1;
  undefined8 *puVar2;
  undefined8 *puVar3;
  undefined8 *puVar4;
  undefined8 *puVar5;
  int iVar7;
  uint uVar8;
  uint uVar9;
  int iVar10;
  undefined1 *puVar11;
  undefined8 *puVar12;
  undefined8 *puVar13;
  uint uVar14;
  int iVar15;
  uint uVar16;
  bool bVar17;
  bool bVar18;
  undefined8 uVar19;
  undefined8 uVar20;
  undefined8 *puVar6;
  
  puVar12 = (undefined8 *)*param_1;
  puVar13 = (undefined8 *)param_1[1];
  iVar7 = (int)param_4 - (int)param_3;
  if ((param_3 < puVar12) || (puVar13 < param_4)) {
    iVar10 = ((int)puVar13 - (int)puVar12) + iVar7;
    puVar1 = puVar12;
    if (((undefined1 *)param_1[2] < (undefined1 *)((int)puVar13 + iVar7)) &&
       (uVar8 = iVar10 * 3, (undefined1 *)param_1[2] < (undefined1 *)((int)puVar12 + (uVar8 >> 1))))
    {
      uVar8 = uVar8 >> 1;
      puVar1 = (undefined8 *)operator_new(uVar8);
      puVar2 = (undefined8 *)*param_1;
      puVar3 = (undefined8 *)param_1[1];
      if (puVar2 != puVar3) {
        uVar14 = (int)puVar3 - (int)puVar2;
        puVar4 = puVar1;
        puVar6 = puVar2;
        if ((0xf < uVar14) && (0xf < (uint)((int)puVar1 - (int)puVar2))) {
          uVar16 = uVar14 & 0xfffffff0;
          uVar9 = uVar16;
          do {
            uVar19 = *puVar6;
            uVar20 = puVar6[1];
            puVar6 = puVar6 + 2;
            uVar9 = uVar9 - 0x10;
            *puVar4 = uVar19;
            puVar4[1] = uVar20;
            puVar4 = puVar4 + 2;
          } while (uVar9 != 0);
          puVar4 = (undefined8 *)((int)puVar1 + uVar16);
          puVar6 = (undefined8 *)((int)puVar2 + uVar16);
          if (uVar14 == uVar16) goto LAB_000115a0;
        }
        do {
          puVar5 = (undefined8 *)((int)puVar6 + 1);
          *(undefined1 *)puVar4 = *(undefined1 *)puVar6;
          puVar4 = (undefined8 *)((int)puVar4 + 1);
          puVar6 = puVar5;
        } while (puVar5 != puVar3);
      }
LAB_000115a0:
      operator_delete(puVar2);
      puVar13 = (undefined8 *)((int)puVar1 + ((int)puVar13 - (int)puVar12));
      *param_1 = puVar1;
      param_1[1] = puVar13;
      param_1[2] = (undefined1 *)((int)puVar1 + uVar8);
    }
    puVar2 = (undefined8 *)((int)puVar1 + ((int)param_2 - (int)puVar12));
    if (puVar2 != puVar13) {
      uVar8 = (int)puVar13 - (int)puVar2;
      puVar3 = (undefined8 *)((int)puVar2 + uVar8 + iVar7);
      if ((((uVar8 < 0x40) ||
           ((undefined1 *)((int)puVar13 + (int)param_4) + ~(uint)((int)puVar1 + (int)param_3) +
            (int)puVar1 <
            (undefined1 *)((int)puVar13 + (int)param_4) + ~(uint)((int)puVar1 + (int)param_3) +
            (int)puVar1 +
            -(int)((undefined1 *)((int)puVar13 + (int)puVar12) + (~(uint)puVar1 - (int)param_2))))
          || ((undefined1 *)((int)puVar13 + -1) <
              (undefined1 *)((int)puVar13 + -1) +
              -(int)((undefined1 *)((int)puVar13 + (int)puVar12) + (~(uint)puVar1 - (int)param_2))))
         || ((uint)((int)param_3 - (int)param_4) < 0x10)) {
LAB_000115e4:
        do {
          puVar13 = (undefined8 *)((int)puVar13 + -1);
          *(undefined1 *)((int)puVar3 + -1) = *(undefined1 *)puVar13;
          puVar3 = (undefined8 *)((int)puVar3 + -1);
        } while (puVar13 != puVar2);
      }
      else {
        uVar9 = uVar8 & 0xfffffff0;
        uVar14 = uVar9;
        puVar12 = puVar13;
        puVar1 = puVar3;
        do {
          uVar19 = puVar12[-1];
          uVar14 = uVar14 - 0x10;
          puVar1[-2] = puVar12[-2];
          puVar1[-1] = uVar19;
          puVar12 = puVar12 + -2;
          puVar1 = puVar1 + -2;
        } while (uVar14 != 0);
        puVar13 = (undefined8 *)((int)puVar13 - uVar9);
        puVar3 = (undefined8 *)((int)puVar3 - uVar9);
        if (uVar8 != uVar9) goto LAB_000115e4;
      }
      puVar1 = (undefined8 *)*param_1;
    }
    puVar11 = (undefined1 *)((int)puVar1 + iVar10);
    param_1[1] = puVar11;
    if (param_3 == param_4) {
      return;
    }
    goto LAB_00011684;
  }
  iVar10 = iVar7;
  if (param_3 < param_2) {
    iVar10 = 0;
  }
  iVar15 = ((int)puVar13 - (int)puVar12) + iVar7;
  puVar1 = puVar12;
  if (((undefined1 *)param_1[2] < (undefined1 *)((int)puVar13 + iVar7)) &&
     (uVar8 = iVar15 * 3, (undefined1 *)param_1[2] < (undefined1 *)((int)puVar12 + (uVar8 >> 1)))) {
    uVar8 = uVar8 >> 1;
    puVar1 = (undefined8 *)operator_new(uVar8);
    puVar2 = (undefined8 *)*param_1;
    puVar3 = (undefined8 *)param_1[1];
    if (puVar2 != puVar3) {
      uVar14 = (int)puVar3 - (int)puVar2;
      puVar4 = puVar1;
      puVar6 = puVar2;
      if ((0xf < uVar14) && (0xf < (uint)((int)puVar1 - (int)puVar2))) {
        uVar16 = uVar14 & 0xfffffff0;
        uVar9 = uVar16;
        do {
          uVar19 = *puVar6;
          uVar20 = puVar6[1];
          puVar6 = puVar6 + 2;
          uVar9 = uVar9 - 0x10;
          *puVar4 = uVar19;
          puVar4[1] = uVar20;
          puVar4 = puVar4 + 2;
        } while (uVar9 != 0);
        puVar4 = (undefined8 *)((int)puVar1 + uVar16);
        puVar6 = (undefined8 *)((int)puVar2 + uVar16);
        if (uVar14 == uVar16) goto LAB_000114e4;
      }
      do {
        puVar5 = (undefined8 *)((int)puVar6 + 1);
        *(undefined1 *)puVar4 = *(undefined1 *)puVar6;
        puVar4 = (undefined8 *)((int)puVar4 + 1);
        puVar6 = puVar5;
      } while (puVar5 != puVar3);
    }
LAB_000114e4:
    operator_delete(puVar2);
    puVar13 = (undefined8 *)((int)puVar1 + ((int)puVar13 - (int)puVar12));
    *param_1 = puVar1;
    param_1[1] = puVar13;
    param_1[2] = (undefined1 *)((int)puVar1 + uVar8);
  }
  puVar2 = (undefined8 *)((int)puVar1 + ((int)param_2 - (int)puVar12));
  if (puVar2 != puVar13) {
    uVar8 = (int)puVar13 - (int)puVar2;
    puVar3 = (undefined8 *)((int)puVar2 + uVar8 + iVar7);
    if (uVar8 < 0x40) {
LAB_0001165c:
      do {
        puVar13 = (undefined8 *)((int)puVar13 + -1);
        *(undefined1 *)((int)puVar3 + -1) = *(undefined1 *)puVar13;
        puVar3 = (undefined8 *)((int)puVar3 + -1);
      } while (puVar13 != puVar2);
    }
    else {
      puVar11 = (undefined1 *)((int)puVar13 + (int)param_4) + ~(uint)((int)puVar1 + (int)param_3) +
                (int)puVar1;
      bVar18 = puVar11 <=
               puVar11 + -(int)((undefined1 *)((int)puVar13 + (int)puVar12) +
                               (~(uint)puVar1 - (int)param_2));
      bVar17 = puVar11 + -(int)((undefined1 *)((int)puVar13 + (int)puVar12) +
                               (~(uint)puVar1 - (int)param_2)) == puVar11;
      if (!bVar18 || bVar17) {
        puVar11 = (undefined1 *)((int)puVar13 + -1);
        bVar18 = puVar11 <=
                 puVar11 + -(int)((undefined1 *)((int)puVar13 + (int)puVar12) +
                                 (~(uint)puVar1 - (int)param_2));
        bVar17 = puVar11 + -(int)((undefined1 *)((int)puVar13 + (int)puVar12) +
                                 (~(uint)puVar1 - (int)param_2)) == puVar11;
      }
      if ((bVar18 && !bVar17) || ((uint)((int)param_3 - (int)param_4) < 0x10)) goto LAB_0001165c;
      uVar9 = uVar8 & 0xfffffff0;
      uVar14 = uVar9;
      puVar1 = puVar13;
      puVar4 = puVar3;
      do {
        uVar19 = puVar1[-1];
        uVar14 = uVar14 - 0x10;
        puVar4[-2] = puVar1[-2];
        puVar4[-1] = uVar19;
        puVar1 = puVar1 + -2;
        puVar4 = puVar4 + -2;
      } while (uVar14 != 0);
      puVar13 = (undefined8 *)((int)puVar13 - uVar9);
      puVar3 = (undefined8 *)((int)puVar3 - uVar9);
      if (uVar8 != uVar9) goto LAB_0001165c;
    }
    puVar1 = (undefined8 *)*param_1;
  }
  param_1[1] = (undefined1 *)((int)puVar1 + iVar15);
  puVar11 = (undefined1 *)((int)puVar1 + ((int)param_3 - (int)puVar12));
  param_3 = (undefined8 *)(puVar11 + iVar10);
  param_4 = (undefined8 *)((int)param_3 + iVar7);
  if (param_3 == param_4) {
    return;
  }
LAB_00011684:
  uVar8 = (int)param_4 - (int)param_3;
  if (0xf < uVar8) {
    puVar11 = (undefined1 *)((int)puVar2 - (int)param_3);
  }
  if (0xf < uVar8 && (undefined1 *)0xf < puVar11) {
    uVar9 = uVar8 & 0xfffffff0;
    puVar12 = (undefined8 *)((int)param_3 + uVar9);
    puVar13 = (undefined8 *)((int)puVar2 + uVar9);
    uVar14 = uVar9;
    do {
      uVar19 = *param_3;
      uVar20 = param_3[1];
      param_3 = param_3 + 2;
      uVar14 = uVar14 - 0x10;
      *puVar2 = uVar19;
      puVar2[1] = uVar20;
      puVar2 = puVar2 + 2;
    } while (uVar14 != 0);
    puVar2 = puVar13;
    param_3 = puVar12;
    if (uVar8 == uVar9) {
      return;
    }
  }
  do {
    puVar13 = (undefined8 *)((int)param_3 + 1);
    *(undefined1 *)puVar2 = *(undefined1 *)param_3;
    puVar2 = (undefined8 *)((int)puVar2 + 1);
    param_3 = puVar13;
  } while (puVar13 != param_4);
  return;
}


// ===== FUN_00011780 @ 00011780 =====

int * FUN_00011780(int *param_1)

{
  undefined4 uVar1;
  int iVar2;
  undefined4 uVar3;
  undefined4 uVar4;
  int *piVar5;
  int iVar6;
  
  uVar1 = FUN_00010eea();
  iVar2 = (**(code **)*param_1)(param_1);
  if (iVar2 == 0) {
    iVar2 = FUN_0001139e(uVar1);
    uVar3 = FUN_0001181c();
    iVar2 = FUN_00011bac(uVar3,iVar2 + 4);
    if (iVar2 == 0) {
      return (int *)0x0;
    }
    iVar2 = *(int *)(iVar2 + 0xc);
    (**(code **)(*param_1 + 4))(param_1,iVar2);
  }
  uVar3 = FUN_0001139a(uVar1);
  uVar4 = FUN_0001139e(uVar1);
  DobbyCodePatch(iVar2,uVar3,uVar4);
  piVar5 = (int *)operator_new(0x10);
  iVar6 = FUN_0001139e(uVar1);
  piVar5[2] = iVar6;
  piVar5[3] = iVar2;
  *piVar5 = iVar2;
  piVar5[1] = iVar6 + iVar2;
  return piVar5;
}


// ===== FUN_000117f2 @ 000117f2 =====

int * FUN_000117f2(int param_1,uint param_2)

{
  int *piVar1;
  int iVar2;
  
  iVar2 = *(int *)(param_1 + 0x14);
  if ((uint)(*(int *)(param_1 + 8) - iVar2) < param_2) {
    return (int *)0x0;
  }
  piVar1 = (int *)operator_new(0x10);
  piVar1[2] = param_2;
  piVar1[3] = iVar2;
  *(uint *)(param_1 + 0x14) = iVar2 + param_2;
  *piVar1 = iVar2;
  piVar1[1] = iVar2 + param_2;
  return piVar1;
}


// ===== FUN_0001181c @ 0001181c =====

void FUN_0001181c(void)

{
  undefined8 *puVar1;
  int *piVar2;
  
  piVar2 = (int *)(DAT_00011844 + 0x11824);
  if (*piVar2 != 0) {
    return;
  }
  puVar1 = (undefined8 *)operator_new(0x18);
  *piVar2 = (int)puVar1;
  *(undefined4 *)((int)puVar1 + 0x14) = 0;
  *puVar1 = 0;
  puVar1[1] = 0;
  *(undefined4 *)(puVar1 + 2) = 0;
  return;
}


// ===== FUN_00011848 @ 00011848 =====

void FUN_00011848(undefined4 param_1,int param_2)

{
  int iVar1;
  undefined4 uVar2;
  int iVar3;
  int extraout_r1;
  int *local_1c;
  int local_18;
  
  local_18 = **(int **)(DAT_000118c4 + 0x11856);
  uVar2 = FUN_00015450();
  FUN_00015acc(param_2,uVar2);
  if (extraout_r1 != 0) {
                    /* WARNING: Subroutine does not return */
    abort();
  }
  iVar3 = FUN_00015458(param_2,0);
  FUN_00015490(iVar3,param_2,4);
  local_1c = (int *)operator_new(0x24);
  iVar1 = DAT_000118c8;
  local_1c[8] = 0;
  local_1c[5] = iVar3;
  local_1c[6] = 0;
  *local_1c = iVar1 + 0x11894;
  local_1c[1] = iVar3;
  local_1c[7] = 0;
  local_1c[2] = iVar3 + param_2;
  local_1c[3] = param_2;
  local_1c[4] = iVar3;
  FUN_000118d0(param_1,&local_1c);
  if (**(int **)(DAT_000118cc + 0x118b0) != local_18) {
                    /* WARNING: Subroutine does not return */
    __stack_chk_fail(local_1c);
  }
  return;
}


// ===== FUN_000118d0 @ 000118d0 =====

void FUN_000118d0(undefined4 *param_1,undefined8 *param_2,undefined4 param_3,undefined8 *param_4)

{
  undefined8 *puVar1;
  undefined8 *puVar2;
  undefined8 *puVar3;
  undefined4 *puVar4;
  undefined8 *puVar5;
  int iVar6;
  undefined8 *puVar7;
  uint uVar8;
  undefined4 *puVar9;
  undefined4 *puVar10;
  undefined8 *puVar11;
  undefined8 *puVar12;
  uint uVar13;
  int iVar14;
  undefined8 *puVar15;
  uint uVar16;
  uint uVar17;
  bool bVar18;
  bool bVar19;
  undefined8 uVar20;
  undefined8 uVar21;
  
  puVar15 = (undefined8 *)param_1[2];
  if (puVar15 != (undefined8 *)param_1[1]) {
    *(undefined4 *)param_1[1] = *(undefined4 *)param_2;
    param_1[1] = param_1[1] + 4;
    return;
  }
  puVar11 = (undefined8 *)*param_1;
  puVar7 = (undefined8 *)((int)param_2 + 4);
  if ((param_2 < puVar11) || (puVar15 < puVar7)) {
    iVar6 = (int)puVar15 - (int)puVar11;
    iVar14 = (iVar6 >> 2) + 1;
    param_4 = puVar11;
    puVar1 = puVar15;
    if ((puVar15 < (undefined8 *)((int)puVar11 + iVar14 * 4)) &&
       (uVar13 = (uint)(iVar14 * 3) >> 1, puVar15 < (undefined8 *)((int)puVar11 + uVar13 * 4))) {
      param_4 = (undefined8 *)operator_new(uVar13 << 2);
      puVar2 = (undefined8 *)*param_1;
      puVar1 = (undefined8 *)param_1[1];
      if (puVar2 != puVar1) {
        uVar8 = (int)puVar1 + (-4 - (int)puVar2);
        puVar12 = param_4;
        puVar3 = puVar2;
        if ((0xb < uVar8) && (0xf < (uint)((int)param_4 - (int)puVar2))) {
          uVar16 = (uVar8 >> 2) + 1;
          uVar17 = uVar16 & 0xfffffffc;
          puVar12 = puVar2;
          uVar8 = uVar17;
          puVar3 = param_4;
          do {
            uVar20 = *puVar12;
            uVar21 = puVar12[1];
            puVar12 = puVar12 + 2;
            uVar8 = uVar8 - 4;
            *puVar3 = uVar20;
            puVar3[1] = uVar21;
            puVar3 = puVar3 + 2;
          } while (uVar8 != 0);
          puVar12 = (undefined8 *)((int)param_4 + uVar17 * 4);
          puVar3 = (undefined8 *)((int)puVar2 + uVar17 * 4);
          if (uVar16 == uVar17) goto LAB_00011a94;
        }
        do {
          puVar5 = (undefined8 *)((int)puVar3 + 4);
          *(undefined4 *)puVar12 = *(undefined4 *)puVar3;
          puVar12 = (undefined8 *)((int)puVar12 + 4);
          puVar3 = puVar5;
        } while (puVar5 != puVar1);
      }
LAB_00011a94:
      operator_delete(puVar2);
      puVar1 = (undefined8 *)((int)param_4 + iVar6);
      param_1[2] = (undefined4 *)((int)param_4 + uVar13 * 4);
      *param_1 = param_4;
      param_1[1] = puVar1;
    }
    puVar2 = (undefined8 *)((int)param_4 + iVar6);
    if (puVar2 != puVar1) {
      puVar12 = (undefined8 *)((int)puVar1 + 4);
      uVar13 = (((int)puVar1 + (int)puVar11) - ((int)param_4 + (int)puVar15)) - 4;
      if (uVar13 < 0xdc) {
LAB_00011ae6:
        do {
          puVar1 = (undefined8 *)((int)puVar1 - 4);
          *(undefined4 *)((int)puVar12 + -4) = *(undefined4 *)puVar1;
          puVar12 = (undefined8 *)((int)puVar12 + -4);
        } while (puVar1 != puVar2);
      }
      else {
        puVar15 = (undefined8 *)((int)puVar1 - (uVar13 & 0xfffffffc));
        bVar19 = puVar1 <= puVar15;
        bVar18 = puVar15 == puVar1;
        if (!bVar19 || bVar18) {
          puVar4 = (undefined4 *)((int)puVar1 + -4);
          puVar10 = (undefined4 *)((int)puVar4 - (uVar13 & 0xfffffffc));
          bVar19 = puVar4 <= puVar10;
          bVar18 = puVar10 == puVar4;
        }
        if (bVar19 && !bVar18) goto LAB_00011ae6;
        uVar8 = (uVar13 >> 2) + 1;
        uVar16 = uVar8 & 0xfffffffc;
        uVar13 = uVar16;
        puVar11 = puVar1;
        puVar15 = puVar12;
        do {
          uVar20 = puVar11[-1];
          uVar13 = uVar13 - 4;
          puVar15[-2] = puVar11[-2];
          puVar15[-1] = uVar20;
          puVar11 = puVar11 + -2;
          puVar15 = puVar15 + -2;
        } while (uVar13 != 0);
        puVar1 = (undefined8 *)((int)puVar1 + uVar16 * -4);
        puVar12 = (undefined8 *)((int)puVar12 + uVar16 * -4);
        if (uVar8 != uVar16) goto LAB_00011ae6;
      }
      param_4 = (undefined8 *)*param_1;
    }
    param_4 = (undefined8 *)((int)param_4 + iVar14 * 4);
    param_1[1] = param_4;
    goto LAB_00011afa;
  }
  iVar14 = (int)puVar15 - (int)puVar11;
  iVar6 = (iVar14 >> 2) + 1;
  puVar7 = puVar15;
  puVar1 = puVar11;
  if ((puVar15 < (undefined8 *)((int)puVar11 + iVar6 * 4)) &&
     (uVar13 = (uint)(iVar6 * 3) >> 1, puVar15 < (undefined8 *)((int)puVar11 + uVar13 * 4))) {
    puVar1 = (undefined8 *)operator_new(uVar13 << 2);
    puVar7 = (undefined8 *)*param_1;
    puVar2 = (undefined8 *)param_1[1];
    if (puVar7 != puVar2) {
      uVar8 = (int)puVar2 + (-4 - (int)puVar7);
      puVar12 = puVar1;
      puVar3 = puVar7;
      if ((0xb < uVar8) && (0xf < (uint)((int)puVar1 - (int)puVar7))) {
        uVar16 = (uVar8 >> 2) + 1;
        uVar17 = uVar16 & 0xfffffffc;
        param_4 = (undefined8 *)((int)puVar7 + uVar17 * 4);
        uVar8 = uVar17;
        do {
          uVar20 = *puVar3;
          uVar21 = puVar3[1];
          puVar3 = puVar3 + 2;
          uVar8 = uVar8 - 4;
          *puVar12 = uVar20;
          puVar12[1] = uVar21;
          puVar12 = puVar12 + 2;
        } while (uVar8 != 0);
        puVar12 = (undefined8 *)((int)puVar1 + uVar17 * 4);
        puVar3 = param_4;
        if (uVar16 == uVar17) goto LAB_0001198e;
      }
      do {
        param_4 = (undefined8 *)((int)puVar3 + 4);
        *(undefined4 *)puVar12 = *(undefined4 *)puVar3;
        puVar12 = (undefined8 *)((int)puVar12 + 4);
        puVar3 = param_4;
      } while (param_4 != puVar2);
    }
LAB_0001198e:
    operator_delete(puVar7);
    puVar7 = (undefined8 *)((int)puVar1 + iVar14);
    param_1[2] = (undefined4 *)((int)puVar1 + uVar13 * 4);
    *param_1 = puVar1;
    param_1[1] = puVar7;
  }
  puVar2 = (undefined8 *)((int)puVar1 + iVar14);
  if (puVar2 != puVar7) {
    puVar10 = (undefined4 *)((int)puVar7 + 4);
    uVar13 = (((int)puVar7 + (int)puVar11) - ((int)puVar1 + (int)puVar15)) - 4;
    if (uVar13 < 0xdc) {
LAB_000119de:
      do {
        puVar10 = puVar10 + -1;
        param_4 = (undefined8 *)((int)puVar7 - 4);
        *puVar10 = *(undefined4 *)param_4;
        puVar7 = param_4;
      } while (param_4 != puVar2);
    }
    else {
      puVar15 = (undefined8 *)((int)puVar7 - (uVar13 & 0xfffffffc));
      bVar19 = puVar7 <= puVar15;
      bVar18 = puVar15 == puVar7;
      if (!bVar19 || bVar18) {
        puVar9 = (undefined4 *)((int)puVar7 + -4);
        puVar4 = (undefined4 *)((int)puVar9 - (uVar13 & 0xfffffffc));
        bVar19 = puVar9 <= puVar4;
        bVar18 = puVar4 == puVar9;
      }
      if (bVar19 && !bVar18) goto LAB_000119de;
      uVar8 = (uVar13 >> 2) + 1;
      uVar16 = uVar8 & 0xfffffffc;
      puVar10 = puVar10 + -uVar16;
      param_4 = (undefined8 *)((int)puVar7 + uVar16 * -4);
      puVar15 = (undefined8 *)((int)puVar7 + -0xc);
      uVar13 = uVar16;
      do {
        uVar20 = puVar7[-1];
        uVar13 = uVar13 - 4;
        *puVar15 = puVar7[-2];
        puVar15[1] = uVar20;
        puVar15 = puVar15 + -2;
        puVar7 = puVar7 + -2;
      } while (uVar13 != 0);
      puVar7 = param_4;
      if (uVar8 != uVar16) goto LAB_000119de;
    }
    puVar1 = (undefined8 *)*param_1;
  }
  param_1[1] = (undefined4 *)((int)puVar1 + iVar6 * 4);
  param_2 = (undefined8 *)((int)puVar1 + ((int)param_2 - (int)puVar11));
  puVar7 = (undefined8 *)((int)param_2 + 4);
LAB_00011afa:
  uVar13 = (int)puVar7 + (-4 - (int)param_2);
  if (0xb < uVar13) {
    param_4 = (undefined8 *)((int)puVar2 - (int)param_2);
  }
  if (0xb < uVar13 && (undefined8 *)0xf < param_4) {
    uVar16 = (uVar13 >> 2) + 1;
    uVar8 = uVar16 & 0xfffffffc;
    puVar11 = (undefined8 *)((int)param_2 + uVar8 * 4);
    puVar15 = (undefined8 *)((int)puVar2 + uVar8 * 4);
    uVar13 = uVar8;
    do {
      uVar20 = *param_2;
      uVar21 = param_2[1];
      param_2 = param_2 + 2;
      uVar13 = uVar13 - 4;
      *puVar2 = uVar20;
      puVar2[1] = uVar21;
      puVar2 = puVar2 + 2;
    } while (uVar13 != 0);
    puVar2 = puVar15;
    param_2 = puVar11;
    if (uVar16 == uVar8) {
      return;
    }
  }
  do {
    puVar15 = (undefined8 *)((int)param_2 + 4);
    *(undefined4 *)puVar2 = *(undefined4 *)param_2;
    puVar2 = (undefined8 *)((int)puVar2 + 4);
    param_2 = puVar15;
  } while (puVar15 != puVar7);
  return;
}


// ===== FUN_00011bac @ 00011bac =====

void FUN_00011bac(undefined4 *param_1,int param_2)

{
  int iVar1;
  int iVar2;
  undefined4 *puVar3;
  
  puVar3 = (undefined4 *)*param_1;
  if (puVar3 != (undefined4 *)param_1[1]) {
    do {
      iVar1 = (*(code *)**(undefined4 **)*puVar3)((undefined4 *)*puVar3,param_2);
      if (iVar1 != 0) {
        return;
      }
      puVar3 = puVar3 + 1;
    } while (puVar3 != (undefined4 *)param_1[1]);
  }
  iVar1 = FUN_00015450();
  iVar2 = FUN_00015450();
  puVar3 = (undefined4 *)FUN_00011848(param_1,(iVar1 + param_2) - 1U & -iVar2);
  iVar1 = (**(code **)*puVar3)(puVar3,param_2);
  if (iVar1 != 0) {
    return;
  }
                    /* WARNING: Subroutine does not return */
  abort();
}


// ===== FUN_00011bfa @ 00011bfa =====

undefined4 FUN_00011bfa(undefined4 *param_1,int param_2)

{
  int iVar1;
  int iVar2;
  undefined4 *puVar3;
  
  puVar3 = (undefined4 *)*param_1;
  if (puVar3 != (undefined4 *)param_1[1]) {
    do {
      iVar1 = (*(code *)**(undefined4 **)*puVar3)((undefined4 *)*puVar3,param_2);
      if (iVar1 != 0) goto LAB_00011c3e;
      puVar3 = puVar3 + 1;
    } while (puVar3 != (undefined4 *)param_1[1]);
  }
  iVar1 = FUN_00015450();
  iVar2 = FUN_00015450();
  puVar3 = (undefined4 *)FUN_00011848(param_1,(iVar1 + param_2) - 1U & -iVar2);
  iVar1 = (**(code **)*puVar3)(puVar3,param_2);
  if (iVar1 == 0) {
                    /* WARNING: Subroutine does not return */
    abort();
  }
LAB_00011c3e:
  return *(undefined4 *)(iVar1 + 0xc);
}


// ===== FUN_00011c48 @ 00011c48 =====

void FUN_00011c48(int param_1)

{
  undefined4 uVar1;
  int iVar2;
  undefined4 uVar3;
  uint uVar4;
  undefined4 *puVar5;
  void *pvVar6;
  int *piVar7;
  int iVar8;
  int iVar9;
  uint uVar10;
  uint uVar11;
  int iVar12;
  int iVar13;
  int iVar14;
  uint uVar15;
  int iVar16;
  bool bVar17;
  uint local_38;
  uint local_34;
  int local_30;
  uint local_2c;
  int local_28;
  
  local_28 = **(int **)(DAT_00011fe0 + 0x11c56);
  iVar13 = *(int *)(param_1 + 0x2c);
  uVar1 = FUN_00010eea(iVar13);
  iVar9 = *(int *)(param_1 + 8);
  uVar11 = *(uint *)(param_1 + 0xc);
  iVar2 = *(int *)(param_1 + 0x10);
  if (uVar11 < (uint)(iVar9 + iVar2)) {
    do {
      uVar3 = FUN_0001139e(uVar1);
      local_34 = 0;
      local_38 = uVar11 - iVar9;
      FUN_00013be6(&local_30,param_1 + 0x48,&local_38);
      uVar15 = **(uint **)(param_1 + 0xc);
      *(undefined4 *)(local_30 + 4) = uVar3;
      FUN_00010eea(iVar13);
      FUN_0001139e();
      iVar2 = *(int *)(param_1 + 0x2c);
      uVar11 = uVar15 >> 0x1c;
      if (uVar11 == 0xf) {
        bVar17 = false;
      }
      else {
        bVar17 = false;
        if ((uVar15 & 0xe000000) == 0x4000000) {
          iVar9 = (uVar15 >> 0x17 & 2) - ((int)(uVar15 << 10) >> 0x1f);
          if ((((((uVar15 & 0xf0000) == 0xf0000) && ((uVar15 & 0x100000) != 0)) &&
               (-1 < (int)(uVar15 << 9))) && (iVar9 != 1)) ||
             (((bVar17 = false, (uVar15 & 0xf0000) == 0xf0000 && ((uVar15 & 0x100000) != 0)) &&
              ((uVar15 >> 0x16 & 1) != 0 && iVar9 != 1)))) {
            uVar4 = (uVar15 << 0x10) >> 0x1c;
            iVar9 = *(int *)(param_1 + 0x28);
            uVar10 = uVar15 & 0xfff;
            iVar12 = *(int *)(param_1 + 8);
            iVar14 = *(int *)(param_1 + 0xc);
            iVar16 = *(int *)(param_1 + 0x14);
            puVar5 = (undefined4 *)operator_new(0x1c);
            pvVar6 = operator_new(0x30);
            operator_delete((void *)0x0);
            if (-1 < (int)(uVar15 << 8)) {
              uVar10 = -uVar10;
            }
            iVar8 = 4;
            puVar5[5] = 0;
            if (iVar9 == 0) {
              iVar8 = 8;
            }
            puVar5[4] = ((uVar10 + iVar14) - iVar12) + iVar16 + iVar8;
            puVar5[3] = (int)pvVar6 + 0x30;
            puVar5[6] = 4;
            *puVar5 = 0;
            puVar5[1] = pvVar6;
            puVar5[2] = pvVar6;
            FUN_00010f50(iVar2,puVar5);
            if (uVar4 == 0xf) {
              local_30 = DAT_00011fe4 + 0x11d9c;
              local_2c = 0xc;
              FUN_000131b8(iVar2,&local_30,puVar5);
              uVar3 = *(undefined4 *)(iVar2 + 0x10);
              local_38 = 0xe59cf000;
            }
            else {
              local_30 = DAT_00011fe4 + 0x11d9c;
              local_2c = uVar4;
              FUN_000131b8(iVar2,&local_30,puVar5);
              uVar3 = *(undefined4 *)(iVar2 + 0x10);
              local_38 = uVar4 * 0x11000 | 0xe5900000;
            }
            FUN_0001138c(uVar3,&local_38,4);
            bVar17 = true;
          }
        }
      }
      if (((uVar15 & 0xf000000) == 0x2000000) && (uVar11 != 0xf)) {
        uVar11 = uVar15 >> 7 & 0x1e;
        uVar11 = (uVar15 & 0xff) >> uVar11 | (uVar15 & 0xff) << 0x20 - uVar11;
        uVar10 = (uVar15 << 8) >> 0x1d;
        if ((uVar15 & 0x1f0000) == 0xf0000 && uVar10 == 2) {
          iVar12 = *(int *)(param_1 + 0xc);
          iVar9 = 4;
          if (*(int *)(param_1 + 0x28) == 0) {
            iVar9 = 8;
          }
          iVar14 = *(int *)(param_1 + 8) + uVar11;
        }
        else {
          if ((uVar15 & 0x1f0000) != 0xf0000 || uVar10 != 4) goto LAB_00011efe;
          iVar14 = *(int *)(param_1 + 8);
          iVar12 = *(int *)(param_1 + 0xc) + uVar11;
          iVar9 = 4;
          if (*(int *)(param_1 + 0x28) == 0) {
            iVar9 = 8;
          }
        }
        iVar9 = (iVar12 - iVar14) + iVar9 + *(int *)(param_1 + 0x14);
        if (iVar9 == -1) {
LAB_00011efe:
          if (!bVar17) {
            FUN_000112cc(iVar2,uVar15);
          }
        }
        else {
          puVar5 = (undefined4 *)operator_new(0x1c);
          pvVar6 = operator_new(0x30);
          operator_delete((void *)0x0);
          *puVar5 = 0;
          puVar5[1] = pvVar6;
          puVar5[2] = pvVar6;
          puVar5[3] = (int)pvVar6 + 0x30;
          puVar5[5] = 0;
          puVar5[6] = 4;
          puVar5[4] = iVar9;
          FUN_00010f50(iVar2,puVar5);
          local_38 = DAT_00011fe8 + 0x11ef4;
          local_34 = (uVar15 << 0x10) >> 0x1c;
          FUN_000131b8(iVar2,&local_38,puVar5);
        }
      }
      else {
        if ((uVar15 & 0xe000000) != 0xa000000) goto LAB_00011efe;
        iVar9 = (uVar15 & 0xffffff) * 4;
        if ((int)(uVar15 << 8) < 0) {
          iVar9 = iVar9 + -0x4000000;
        }
        iVar12 = 4;
        uVar10 = ((*(int *)(param_1 + 0xc) + iVar9) - *(int *)(param_1 + 8)) +
                 *(int *)(param_1 + 0x14);
        if (*(int *)(param_1 + 0x28) == 0) {
          iVar12 = 8;
        }
        uVar4 = uVar10 + iVar12;
        if ((uVar11 == 0xf) || (uVar10 = -((int)(uVar15 << 7) >> 0x1f), uVar10 != 0)) {
          if (uVar11 != 0xf) {
            uVar10 = uVar15 >> 0x18;
          }
          if (uVar11 == 0xf || (uVar10 & 1) == 0) {
            if (uVar11 != 0xf) {
                    /* WARNING: Subroutine does not return */
              abort();
            }
            uVar4 = uVar4 | 1;
            uVar11 = 0xe;
          }
          uVar3 = *(undefined4 *)(iVar2 + 0x10);
          local_38 = uVar11 * 0x10000000 + 0xb000000;
        }
        else {
          local_38 = uVar15 & 0xfa000000;
          uVar3 = *(undefined4 *)(iVar2 + 0x10);
        }
        FUN_0001138c(uVar3,&local_38,4);
        local_38 = 0xea000001;
        FUN_0001138c(*(undefined4 *)(iVar2 + 0x10),&local_38,4);
        local_38 = 0xe51ff004;
        FUN_0001138c(*(undefined4 *)(iVar2 + 0x10),&local_38,4);
        FUN_00011304(iVar2,uVar4);
        local_38 = 0xe1a08008;
        FUN_0001138c(*(undefined4 *)(iVar2 + 0x10),&local_38,4);
      }
      iVar9 = *(int *)(param_1 + 8);
      iVar2 = 4;
      uVar11 = *(int *)(param_1 + 0xc) + 4;
      *(uint *)(param_1 + 0xc) = uVar11;
      if (*(int *)(param_1 + 0x28) == 0) {
        iVar2 = 8;
      }
      piVar7 = (int *)**(int **)(param_1 + 0x3c);
      if (piVar7 != (int *)0x0) {
        do {
          if (*piVar7 == *(int *)(param_1 + 0x14) + (uVar11 - iVar9) + iVar2 + -8) {
            iVar2 = *(int *)(param_1 + 0x10);
            goto LAB_00011fb6;
          }
          piVar7 = (int *)piVar7[2];
        } while (piVar7 != (int *)0x0);
      }
      iVar2 = *(int *)(param_1 + 0x10);
    } while (uVar11 < (uint)(iVar9 + iVar2));
  }
LAB_00011fb6:
  uVar15 = iVar2 + iVar9;
  bVar17 = uVar11 < uVar15;
  if (bVar17) {
    uVar15 = 1;
  }
  if (bVar17) {
    *(uint *)(iVar13 + 0x18) = uVar15;
  }
  if (**(int **)(DAT_00011fec + 0x11fca) != local_28) {
                    /* WARNING: Subroutine does not return */
    __stack_chk_fail();
  }
  return;
}


// ===== FUN_00011ff0 @ 00011ff0 =====

void FUN_00011ff0(int param_1)

{
  undefined4 *puVar1;
  undefined8 uVar2;
  undefined8 uVar3;
  undefined8 uVar4;
  undefined8 uVar5;
  undefined4 uVar6;
  int iVar7;
  undefined4 uVar8;
  undefined4 uVar9;
  uint uVar10;
  int *piVar11;
  uint uVar12;
  int iVar13;
  int iVar14;
  uint uVar15;
  int iVar16;
  int iVar17;
  int iVar18;
  uint uVar19;
  undefined4 *puVar20;
  void *pvVar21;
  int iVar22;
  uint uVar23;
  void *pvVar24;
  uint uVar25;
  bool bVar26;
  undefined4 uVar27;
  undefined4 uVar28;
  int iVar29;
  void *local_a4;
  undefined4 local_a0;
  void *local_9c;
  uint local_98;
  int local_94 [2];
  void *local_8c;
  uint local_88;
  void *local_84;
  void *local_80;
  uint local_7c;
  void *local_78;
  undefined4 local_74;
  undefined8 uStack_6c;
  undefined4 local_64;
  undefined4 uStack_60;
  int local_5c;
  
  local_5c = **(int **)(DAT_00012bb0 + 0x12006);
  iVar22 = *(int *)(param_1 + 0x2c);
  uVar6 = FUN_00010eea(iVar22);
  uVar5 = DAT_00012ba8;
  uVar4 = DAT_00012ba0;
  uVar3 = DAT_00012b98;
  uVar2 = DAT_00012b90;
  iVar18 = *(int *)(param_1 + 8);
  uVar19 = *(uint *)(param_1 + 0xc);
  iVar7 = *(int *)(param_1 + 0x10);
  if (uVar19 < (uint)(iVar18 + iVar7)) {
    uVar27 = 0;
    uVar28 = 0;
    iVar29 = 0;
    do {
      uVar8 = FUN_0001139e(uVar6);
      local_88 = 0;
      local_8c = (void *)(uVar19 - iVar18);
      FUN_00013be6(&local_80,param_1 + 0x48,&local_8c);
      uVar9 = *(undefined4 *)(iVar22 + 0x10);
      *(undefined4 *)((int)local_80 + 4) = uVar8;
      FUN_000113a8(uVar9,0xbf00);
      uVar19 = **(uint **)(param_1 + 0xc);
      FUN_0001139e(uVar6);
      if (((uVar19 & 0xe000) == 0xe000) && ((uVar19 & 0x1800) != 0)) {
        puVar20 = *(undefined4 **)(param_1 + 0x2c);
        FUN_00010eea(puVar20);
        iVar7 = FUN_0001139e();
        iVar18 = (**(code **)*puVar20)(puVar20);
        if ((iVar18 + iVar7 & 3U) != 0) {
          FUN_000113a8(puVar20[4],0xbf00);
        }
        uVar23 = uVar19 << 0x10;
        if ((uVar19 & 0xf800) == 0xf000) {
          uVar12 = (int)uVar19 >> 0x10;
          if (-1 < (int)(uVar12 << 0x10)) {
            uVar10 = 0;
            goto LAB_000121b6;
          }
          uVar25 = (uVar19 & 0x380) - 0x380;
          if (uVar25 != 0) {
            uVar25 = 1;
          }
          uVar25 = uVar25 & (uVar19 & 0x50000000) == 0;
          if (uVar25 == 1) {
            iVar7 = *(int *)(param_1 + 8);
            iVar14 = *(int *)(param_1 + 0xc);
            iVar18 = *(int *)(param_1 + 0x14);
            iVar13 = *(int *)(param_1 + 0x28);
            FUN_000113a8(puVar20[4],(uVar19 & 0x3c0) << 2 | 0xe002);
            FUN_000113a8(puVar20[4],0xbf00);
            FUN_000113a8(puVar20[4],0xf000);
            FUN_000113a8(puVar20[4],0xb804);
            local_8c = (void *)(DAT_000124d8 + 0x123b6);
            uStack_6c = CONCAT44(uStack_6c._4_4_,uVar27);
            local_88 = 0xf;
            local_7c = 0xf;
            local_74 = 0;
            local_80 = local_8c;
            local_78 = local_8c;
            local_5c = iVar29;
            uStack_60 = uVar28;
            FUN_00013abe(puVar20,1,&local_8c,&local_80);
            uVar10 = (uVar12 & 0x7ff) * 2 +
                     (uVar23 >> 4 & 0x3f000 | (uVar12 & 0x2000) << 5 | (uVar12 & 0x800) << 8);
            uVar15 = uVar23 >> 6 & 0x100000;
            if (uVar15 != 0) {
              uVar10 = uVar10 | 0xffe00000;
            }
            iVar17 = 4;
            if (iVar13 == 0) {
              iVar17 = 8;
            }
            FUN_000113ec(puVar20[4],iVar17 + (((uVar10 | uVar15) + iVar14) - iVar7) + iVar18 | 1);
          }
          uVar15 = (uint)(short)uVar19;
          uVar10 = uVar12 >> 0xc & 5;
          if (uVar10 != 5) {
            if (uVar10 == 4) {
              iVar7 = *(int *)(param_1 + 8);
              iVar13 = *(int *)(param_1 + 0xc);
              iVar18 = *(int *)(param_1 + 0x14);
              puVar1 = puVar20 + 4;
              iVar14 = *(int *)(param_1 + 0x28);
              FUN_000113a8(*puVar1,0xf000);
              FUN_000113a8(*puVar1,0xf802);
              FUN_000113a8(*puVar1,0xf000);
              FUN_000113a8(*puVar1,0xb804);
              local_8c = (void *)(DAT_00012bb4 + 0x1290e);
              uStack_6c = CONCAT44(uStack_6c._4_4_,uVar27);
              local_88 = 0xf;
              local_7c = 0xf;
              local_74 = 0;
              local_80 = local_8c;
              local_78 = local_8c;
              local_5c = iVar29;
              uStack_60 = uVar28;
              FUN_00013abe(puVar20,1,&local_8c,&local_80);
              uVar19 = ((uVar23 >> 4 & 0x3ff000) + (uVar12 & 0x7fe) * 2 | (uVar15 & 0x400) << 0xe |
                        ((uVar15 >> 10 ^ uVar12 >> 0xd) & 1) << 0x17 |
                       ((uVar15 >> 10 ^ uVar12 >> 0xb) & 1) << 0x16) ^ 0xc00000;
              if ((int)(uVar19 << 8) < 0) {
                uVar19 = uVar19 | 0xff000000;
              }
              iVar17 = 4;
              if (iVar14 == 0) {
                iVar17 = 8;
              }
              uVar19 = (iVar17 + (iVar13 - iVar7) + iVar18 & 0xfffffffcU) + uVar19;
              goto LAB_00012a50;
            }
            if (uVar10 == 1) {
              iVar18 = *(int *)(param_1 + 0x14);
              iVar14 = *(int *)(param_1 + 8);
              iVar13 = *(int *)(param_1 + 0xc);
              iVar7 = *(int *)(param_1 + 0x28);
              local_8c = (void *)(DAT_000124dc + 0x12464);
              uStack_6c = CONCAT44(uStack_6c._4_4_,uVar27);
              local_88 = 0xf;
              local_7c = 0xf;
              local_74 = 0;
              local_80 = local_8c;
              local_78 = local_8c;
              local_5c = iVar29;
              uStack_60 = uVar28;
              FUN_00013abe(puVar20,1,&local_8c,&local_80);
              uVar19 = uVar23 >> 4 & 0x3ff000 | (uVar12 & 0x7ff) << 1 |
                       ((uVar15 >> 10 ^ uVar12 >> 0xb) & 1) << 0x16 |
                       ((uVar15 >> 10 ^ uVar12 >> 0xd) & 1) << 0x17;
              if ((uVar15 & 0x400) != 0) {
                uVar19 = uVar19 + 0xfe000000;
              }
              iVar18 = (((uVar19 + (uVar15 & 0x400) * 0x4000 ^ 0xc00000) + iVar13) - iVar14) +
                       iVar18;
              goto LAB_00012a42;
            }
            goto LAB_000121ce;
          }
          iVar13 = *(int *)(param_1 + 8);
          iVar14 = *(int *)(param_1 + 0xc);
          iVar18 = *(int *)(param_1 + 0x14);
          iVar7 = *(int *)(param_1 + 0x28);
          puVar1 = puVar20 + 4;
          FUN_000113a8(*puVar1,0xf000);
          FUN_000113a8(*puVar1,0xf802);
          FUN_000113a8(*puVar1,0xf000);
          FUN_000113a8(*puVar1,0xb804);
          local_8c = (void *)(DAT_00012bbc + 0x129e0);
          uStack_6c = CONCAT44(uStack_6c._4_4_,uVar27);
          local_88 = 0xf;
          local_7c = 0xf;
          local_74 = 0;
          local_80 = local_8c;
          local_78 = local_8c;
          local_5c = iVar29;
          uStack_60 = uVar28;
          FUN_00013abe(puVar20,1,&local_8c,&local_80);
          uVar19 = uVar23 >> 4 & 0x3ff000 | (uVar12 & 0x7ff) << 1 |
                   ((uVar15 >> 10 ^ uVar12 >> 0xb) & 1) << 0x16 |
                   ((uVar15 >> 10 ^ uVar12 >> 0xd) & 1) << 0x17;
          if ((uVar15 & 0x400) != 0) {
            uVar19 = uVar19 + 0xfe000000;
          }
          iVar18 = (((uVar19 + (uVar15 & 0x400) * 0x4000 ^ 0xc00000) + iVar14) - iVar13) + iVar18;
LAB_00012a42:
          iVar13 = 4;
          if (iVar7 == 0) {
            iVar13 = 8;
          }
          uVar19 = iVar18 + iVar13 | 1;
LAB_00012a50:
          FUN_000113ec(puVar20[4],uVar19);
LAB_00012a56:
          iVar7 = 4;
        }
        else {
          uVar10 = uVar19 >> 0x1f;
          uVar12 = uVar19 >> 0x10;
LAB_000121b6:
          uVar25 = 0;
          if (((uVar19 & 0xfa10) == 0xf200 && uVar10 == 0) &&
             ((uVar19 & 0x100) + (uVar12 & 0x40) == 0)) {
            uVar10 = uVar19 & 0xa0;
            if (uVar10 == 0) {
              if ((uVar19 & 0xf) == 0xf) goto LAB_00012aa8;
              goto LAB_000121ce;
            }
            if ((uVar19 & 0xaf) != 0xaf) goto LAB_000121ce;
LAB_00012aa8:
            iVar7 = (uVar12 >> 4 & 0x700) + (uVar23 >> 0xf & 0x800) + (uVar12 & 0xbf);
            if (uVar10 == 0) {
              iVar18 = *(int *)(param_1 + 0x28);
              iVar14 = *(int *)(param_1 + 8);
              iVar13 = iVar7 + *(int *)(param_1 + 0xc);
            }
            else {
              if (uVar10 != 0xa0) {
                    /* WARNING: Subroutine does not return */
                abort();
              }
              iVar13 = *(int *)(param_1 + 0xc);
              iVar18 = *(int *)(param_1 + 0x28);
              iVar14 = iVar7 + *(int *)(param_1 + 8);
            }
            iVar7 = 4;
            if (iVar18 == 0) {
              iVar7 = 8;
            }
            local_88 = (uVar12 << 0x14) >> 0x1c;
            local_8c = (void *)(DAT_00012bb8 + 0x12b00);
            local_74 = (undefined4)uVar2;
            uStack_6c = uVar3;
            local_7c = 0xf;
            local_64 = 0;
            iVar18 = *(int *)(param_1 + 0x14);
            local_80 = local_8c;
            local_78 = local_8c;
            FUN_00013abe(puVar20,1,&local_8c,&local_80);
            FUN_000113a8(puVar20[4],0xf000);
            FUN_000113a8(puVar20[4],0xb800);
            FUN_000113ec(puVar20[4],(iVar13 - iVar14) + iVar7 + iVar18);
            if ((uVar19 & 0xff7f) != 0xf85f) goto LAB_00012a56;
          }
          else {
LAB_000121ce:
            if ((uVar19 & 0xff7f) != 0xf85f) {
              if (uVar25 == 0) {
                FUN_000113a8(puVar20[4],uVar19 & 0xffff);
                FUN_000113a8(puVar20[4],uVar19 >> 0x10);
              }
              goto LAB_00012a56;
            }
          }
          iVar13 = *(int *)(param_1 + 0x14);
          pvVar24 = (void *)(DAT_000124d0 + 0x121f4);
          iVar14 = *(int *)(param_1 + 0x28);
          local_7c = 0xf;
          local_64 = 0;
          iVar18 = *(int *)(param_1 + 8);
          iVar17 = *(int *)(param_1 + 0xc);
          uVar23 = uVar19 >> 0x1c;
          local_74 = (undefined4)uVar4;
          uStack_6c = uVar5;
          local_8c = pvVar24;
          local_88 = uVar23;
          local_80 = pvVar24;
          local_78 = pvVar24;
          FUN_00013abe(puVar20,1,&local_8c,&local_80);
          uStack_6c = CONCAT44(uStack_6c._4_4_,uVar27);
          local_74 = 0;
          local_8c = pvVar24;
          local_88 = uVar23;
          local_80 = pvVar24;
          local_7c = uVar23;
          local_78 = pvVar24;
          local_5c = iVar29;
          uStack_60 = uVar28;
          FUN_00013abe(puVar20,1,&local_8c,&local_80);
          FUN_000113a8(puVar20[4],0xf000);
          FUN_000113a8(puVar20[4],0xb802);
          if ((uVar19 & 0x80) == 0) {
            iVar18 = iVar18 + (uVar12 & 0xfff);
          }
          else {
            iVar17 = iVar17 + (uVar12 & 0xfff);
          }
          iVar16 = 4;
          iVar7 = 4;
          if (iVar14 == 0) {
            iVar16 = 8;
          }
          FUN_000113ec(puVar20[4],iVar13 + (iVar17 - iVar18) + iVar16);
        }
      }
      else {
        puVar20 = *(undefined4 **)(param_1 + 0x2c);
        FUN_00010eea(puVar20);
        iVar7 = FUN_0001139e();
        iVar18 = (**(code **)*puVar20)(puVar20);
        if ((iVar18 + iVar7 & 3U) != 0) {
          FUN_000113a8(puVar20[4],0xbf00);
        }
        if ((uVar19 & 0xfc00) == 0x4400) {
          uVar23 = uVar19 & 0x78;
          uVar12 = (uVar19 << 0x16) >> 0x1e;
          if ((uVar23 == 0x78) && (uVar12 != 3)) {
            iVar17 = *(int *)(param_1 + 8);
            iVar13 = *(int *)(param_1 + 0xc);
            iVar14 = *(int *)(param_1 + 0x14);
            iVar18 = *(int *)(param_1 + 0x28);
            pvVar24 = operator_new(0x30);
            FUN_000134ac(pvVar24,0);
            iVar7 = 4;
            if (iVar18 == 0) {
              iVar7 = 8;
            }
            *(int *)((int)pvVar24 + 0x20) = iVar7 + (iVar13 - iVar17) + iVar14;
            *(undefined4 *)((int)pvVar24 + 0x28) = 4;
            local_80 = pvVar24;
            FUN_0001355c(puVar20 + 7,&local_80);
            local_94[1] = 0xc;
            local_94[0] = DAT_000124cc + 0x12196;
            FUN_000133f8(puVar20,local_94,pvVar24);
            FUN_000113a8(puVar20[4],(uVar19 & 0x4787) + 0x60);
            bVar26 = true;
          }
          else {
            if (uVar12 != 3) goto LAB_00012586;
            if ((int)(uVar19 << 0x18) < 0) {
              if (uVar23 != 0x78) goto LAB_00012586;
              iVar14 = *(int *)(param_1 + 8);
              iVar17 = *(int *)(param_1 + 0xc);
              iVar18 = *(int *)(param_1 + 0x14);
              iVar13 = *(int *)(param_1 + 0x28);
              pvVar24 = operator_new(0x30);
              FUN_000134ac(pvVar24,1);
              iVar7 = 4;
              if (iVar13 == 0) {
                iVar7 = 8;
              }
              pvVar21 = (void *)((iVar17 - iVar14) + iVar18 + iVar7);
              *(undefined4 *)((int)pvVar24 + 0x28) = 4;
              *(void **)((int)pvVar24 + 0x20) = pvVar21;
              local_80 = pvVar24;
              FUN_0001355c(puVar20 + 7,&local_80);
              FUN_000113a8(puVar20[4],0xf000);
              FUN_000113a8(puVar20[4],0xf802);
              FUN_000113a8(puVar20[4],0xf000);
              FUN_000113a8(puVar20[4],0xb802);
              local_94[0] = DAT_000128a4 + 0x12568;
            }
            else {
              if (uVar23 != 0x78) goto LAB_00012586;
              iVar14 = *(int *)(param_1 + 8);
              iVar17 = *(int *)(param_1 + 0xc);
              iVar18 = *(int *)(param_1 + 0x14);
              iVar13 = *(int *)(param_1 + 0x28);
              pvVar24 = operator_new(0x30);
              FUN_000134ac(pvVar24,1);
              iVar7 = 4;
              if (iVar13 == 0) {
                iVar7 = 8;
              }
              pvVar21 = (void *)((iVar17 - iVar14) + iVar18 + iVar7);
              *(undefined4 *)((int)pvVar24 + 0x28) = 4;
              *(void **)((int)pvVar24 + 0x20) = pvVar21;
              local_80 = pvVar24;
              FUN_0001355c(puVar20 + 7,&local_80);
              local_94[0] = DAT_000124d4 + 0x1231a;
            }
            local_94[1] = 0xf;
            bVar26 = true;
            FUN_000133f8(puVar20,local_94,pvVar24);
            local_88 = 0;
            local_8c = pvVar21;
            FUN_00013838(&local_80,param_1 + 0x38,&local_8c);
            *(undefined4 *)((int)local_80 + 4) = 0;
          }
        }
        else {
LAB_00012586:
          bVar26 = false;
        }
        uVar23 = uVar19 & 0xf800;
        if (uVar23 == 0xa000) {
          iVar17 = *(int *)(param_1 + 8);
          iVar13 = *(int *)(param_1 + 0xc);
          iVar14 = *(int *)(param_1 + 0x14);
          iVar18 = *(int *)(param_1 + 0x28);
          pvVar24 = operator_new(0x30);
          FUN_000134ac(pvVar24,0);
          iVar7 = 4;
          if (iVar18 == 0) {
            iVar7 = 8;
          }
          *(uint *)((int)pvVar24 + 0x20) =
               iVar7 + ((iVar13 + (uVar19 & 0xff) * 4) - iVar17) + iVar14;
          *(undefined4 *)((int)pvVar24 + 0x28) = 4;
          local_8c = pvVar24;
          FUN_0001355c(puVar20 + 7,&local_8c);
          local_7c = (uVar19 << 0x15) >> 0x1d;
          local_80 = (void *)(DAT_000128ac + 0x12688);
          FUN_000133f8(puVar20,&local_80,pvVar24);
          bVar26 = true;
        }
        else if (uVar23 == 0x4800) {
          iVar18 = *(int *)(param_1 + 8);
          iVar13 = *(int *)(param_1 + 0xc);
          iVar17 = *(int *)(param_1 + 0x14);
          iVar14 = *(int *)(param_1 + 0x28);
          pvVar24 = operator_new(0x30);
          FUN_000134ac(pvVar24,0);
          iVar7 = 4;
          *(undefined4 *)((int)pvVar24 + 0x28) = 4;
          if (iVar14 == 0) {
            iVar7 = 8;
          }
          *(uint *)((int)pvVar24 + 0x20) =
               iVar7 + ((iVar13 + (uVar19 & 0xff) * 4) - iVar18) + iVar17 & 0xfffffffc;
          local_80 = pvVar24;
          FUN_0001355c(puVar20 + 7,&local_80);
          uVar12 = (uVar19 << 0x15) >> 0x1d;
          pvVar21 = (void *)(DAT_000128a8 + 0x12602);
          local_9c = pvVar21;
          local_98 = uVar12;
          FUN_000133f8(puVar20,&local_9c,pvVar24);
          bVar26 = true;
          uStack_6c = CONCAT44(uStack_6c._4_4_,uVar27);
          local_74 = 0;
          local_8c = pvVar21;
          local_88 = uVar12;
          local_80 = pvVar21;
          local_7c = uVar12;
          local_78 = pvVar21;
          local_5c = iVar29;
          uStack_60 = uVar28;
          FUN_00013abe(puVar20,1,&local_8c,&local_80);
        }
        if ((uVar19 & 0xf000) == 0xd000) {
          uVar12 = (uVar19 << 0x14) >> 0x1c;
          if (0xd < uVar12) {
                    /* WARNING: Subroutine does not return */
            abort();
          }
          iVar14 = *(int *)(param_1 + 8);
          iVar18 = *(int *)(param_1 + 0xc);
          iVar13 = *(int *)(param_1 + 0x14);
          iVar7 = *(int *)(param_1 + 0x28);
          pvVar24 = operator_new(0x30);
          FUN_000134ac(pvVar24,1);
          uVar10 = (uVar19 << 0x10) >> 0xf & 0x1fe;
          if ((int)(uVar19 << 0x18) < 0) {
            uVar10 = uVar10 | 0xfffffe00;
          }
          *(undefined4 *)((int)pvVar24 + 0x28) = 4;
          iVar17 = 4;
          if (iVar7 == 0) {
            iVar17 = 8;
          }
          *(uint *)((int)pvVar24 + 0x20) = ((uVar10 + iVar18) - iVar14) + iVar13 + iVar17 | 1;
          bVar26 = true;
          local_8c = pvVar24;
          FUN_0001355c(puVar20 + 7,&local_8c);
          FUN_000113a8(puVar20[4],uVar12 << 8 | 0xe002);
          FUN_000113a8(puVar20[4],0xbf00);
          FUN_000113a8(puVar20[4],0xf000);
          FUN_000113a8(puVar20[4],0xb802);
          local_8c = (void *)(DAT_000128b0 + 0x1275c);
          local_88 = 0xf;
          FUN_000133f8(puVar20,&local_8c,pvVar24);
        }
        if ((uVar19 & 0xf500) == 0xb100) {
          iVar18 = *(int *)(param_1 + 8);
          iVar13 = *(int *)(param_1 + 0xc);
          iVar14 = *(int *)(param_1 + 0x14);
          iVar17 = *(int *)(param_1 + 0x28);
          pvVar24 = operator_new(0x30);
          FUN_000134ac(pvVar24,1);
          iVar7 = 4;
          *(undefined4 *)((int)pvVar24 + 0x28) = 4;
          if (iVar17 == 0) {
            iVar7 = 8;
          }
          *(uint *)((int)pvVar24 + 0x20) =
               (((uVar19 >> 3 & 0x40) + (uVar19 >> 2 & 0x3e) + iVar13) - iVar18) + iVar14 + iVar7 +
               1;
          local_a4 = pvVar24;
          FUN_0001355c(puVar20 + 7,&local_a4);
          FUN_000113a8(puVar20[4],uVar19 & 0xb917 | 0x10);
          FUN_000113a8(puVar20[4],0xbf00);
          FUN_000113a8(puVar20[4],0xf000);
          FUN_000113a8(puVar20[4],0xb802);
          local_a4 = (void *)(DAT_00012bc8 + 0x12804);
LAB_00012882:
          local_a0 = 0xf;
          FUN_000133f8(puVar20,&local_a4,pvVar24);
        }
        else {
          if (uVar23 == 0xe000) {
            iVar7 = *(int *)(param_1 + 8);
            iVar18 = *(int *)(param_1 + 0xc);
            iVar13 = *(int *)(param_1 + 0x14);
            iVar14 = *(int *)(param_1 + 0x28);
            pvVar24 = operator_new(0x30);
            FUN_000134ac(pvVar24,1);
            uVar23 = (uVar19 << 0x10) >> 0xf & 0xffe;
            *(undefined4 *)((int)pvVar24 + 0x28) = 4;
            if ((int)(uVar19 << 0x15) < 0) {
              uVar23 = uVar23 | 0xfffff000;
            }
            iVar17 = 4;
            if (iVar14 == 0) {
              iVar17 = 8;
            }
            *(uint *)((int)pvVar24 + 0x20) = (((uVar23 | 1) + iVar18) - iVar7) + iVar13 + iVar17;
            local_84 = pvVar24;
            FUN_0001355c(puVar20 + 7,&local_84);
            local_a4 = (void *)(DAT_00012bc0 + 0x12888);
            goto LAB_00012882;
          }
          if (!bVar26) {
            FUN_000113a8(puVar20[4],uVar19 & 0xffff);
          }
        }
        iVar7 = 2;
      }
      iVar18 = *(int *)(param_1 + 8);
      iVar13 = 4;
      uVar19 = *(int *)(param_1 + 0xc) + iVar7;
      *(uint *)(param_1 + 0xc) = uVar19;
      if (*(int *)(param_1 + 0x28) == 0) {
        iVar13 = 8;
      }
      piVar11 = (int *)**(int **)(param_1 + 0x3c);
      if (piVar11 != (int *)0x0) {
        do {
          if (*piVar11 == *(int *)(param_1 + 0x14) + (uVar19 - iVar18) + iVar13 + -4) {
            iVar7 = *(int *)(param_1 + 0x10);
            goto LAB_00012b56;
          }
          piVar11 = (int *)piVar11[2];
        } while (piVar11 != (int *)0x0);
      }
      iVar7 = *(int *)(param_1 + 0x10);
    } while (uVar19 < (uint)(iVar18 + iVar7));
  }
LAB_00012b56:
  uVar23 = iVar7 + iVar18;
  bVar26 = uVar19 < uVar23;
  if (bVar26) {
    uVar23 = 0;
  }
  if (bVar26) {
    *(uint *)(iVar22 + 0x18) = uVar23;
  }
  if (**(int **)(DAT_00012bc4 + 0x12b6a) != local_5c) {
                    /* WARNING: Subroutine does not return */
    __stack_chk_fail();
  }
  return;
}


// ===== FUN_00012f84 @ 00012f84 =====

int FUN_00012f84(int param_1)

{
  undefined4 uVar1;
  undefined4 uVar2;
  undefined4 uVar3;
  undefined4 uVar4;
  undefined8 *puVar5;
  undefined4 *puVar6;
  undefined4 *puVar7;
  void *pvVar8;
  undefined4 *puVar9;
  undefined8 *puVar10;
  void *pvVar11;
  uint uVar12;
  uint uVar13;
  undefined4 *puVar14;
  uint uVar15;
  
  puVar5 = *(undefined8 **)(param_1 + 0x5c);
  if (puVar5 != *(undefined8 **)(param_1 + 0x60)) {
    pvVar8 = *(void **)puVar5;
    if (pvVar8 != (void *)0x0) {
      do {
        pvVar11 = *(void **)((int)pvVar8 + 8);
        operator_delete(pvVar8);
        pvVar8 = pvVar11;
      } while (pvVar11 != (void *)0x0);
      puVar5 = *(undefined8 **)(param_1 + 0x5c);
    }
    *(undefined8 **)(param_1 + 0x60) = puVar5;
    if (*(uint *)(param_1 + 100) < (int)puVar5 + 0x24U) {
      puVar5 = (undefined8 *)operator_new(0x24);
      puVar14 = *(undefined4 **)(param_1 + 0x5c);
      puVar9 = *(undefined4 **)(param_1 + 0x60);
      if (puVar14 != puVar9) {
        uVar12 = (int)puVar9 + (-4 - (int)puVar14);
        puVar7 = puVar14;
        puVar10 = puVar5;
        if ((0xb < uVar12) && (0xf < (uint)((int)puVar5 - (int)puVar14))) {
          uVar15 = (uVar12 >> 2) + 1;
          uVar13 = uVar15 & 0xfffffffc;
          uVar12 = uVar13;
          do {
            uVar1 = *puVar7;
            uVar2 = puVar7[1];
            uVar3 = puVar7[2];
            uVar4 = puVar7[3];
            puVar7 = puVar7 + 4;
            uVar12 = uVar12 - 4;
            *(undefined4 *)puVar10 = uVar1;
            *(undefined4 *)((int)puVar10 + 4) = uVar2;
            *(undefined4 *)(puVar10 + 2) = uVar3;
            *(undefined4 *)((int)puVar10 + 0x14) = uVar4;
            puVar10 = puVar10 + 2;
          } while (uVar12 != 0);
          puVar7 = puVar14 + uVar13;
          puVar10 = (undefined8 *)((int)puVar5 + uVar13 * 4);
          if (uVar15 == uVar13) goto LAB_00013010;
        }
        do {
          puVar6 = puVar7 + 1;
          *(undefined4 *)puVar10 = *puVar7;
          puVar7 = puVar6;
          puVar10 = (undefined8 *)((int)puVar10 + 4);
        } while (puVar6 != puVar9);
      }
LAB_00013010:
      operator_delete(puVar14);
      *(int *)(param_1 + 100) = (int)puVar5 + 0x24;
      *(undefined8 **)(param_1 + 0x5c) = puVar5;
    }
    *puVar5 = 0;
    puVar5[1] = 0;
    puVar5[2] = 0;
    puVar5[3] = 0;
    *(undefined4 *)(puVar5 + 4) = 0;
    puVar5 = *(undefined8 **)(param_1 + 0x5c);
    *(undefined4 *)(param_1 + 0x58) = 0;
    *(int *)(param_1 + 0x60) = (int)puVar5 + 0x24;
  }
  operator_delete(puVar5);
  puVar5 = *(undefined8 **)(param_1 + 0x4c);
  if (puVar5 != *(undefined8 **)(param_1 + 0x50)) {
    pvVar8 = *(void **)puVar5;
    if (pvVar8 != (void *)0x0) {
      do {
        pvVar11 = *(void **)((int)pvVar8 + 8);
        operator_delete(pvVar8);
        pvVar8 = pvVar11;
      } while (pvVar11 != (void *)0x0);
      puVar5 = *(undefined8 **)(param_1 + 0x4c);
    }
    *(undefined8 **)(param_1 + 0x50) = puVar5;
    if (*(uint *)(param_1 + 0x54) < (int)puVar5 + 0x24U) {
      puVar5 = (undefined8 *)operator_new(0x24);
      puVar14 = *(undefined4 **)(param_1 + 0x4c);
      puVar9 = *(undefined4 **)(param_1 + 0x50);
      if (puVar14 != puVar9) {
        uVar12 = (int)puVar9 + (-4 - (int)puVar14);
        puVar7 = puVar14;
        puVar10 = puVar5;
        if ((0xb < uVar12) && (0xf < (uint)((int)puVar5 - (int)puVar14))) {
          uVar15 = (uVar12 >> 2) + 1;
          uVar13 = uVar15 & 0xfffffffc;
          uVar12 = uVar13;
          do {
            uVar1 = *puVar7;
            uVar2 = puVar7[1];
            uVar3 = puVar7[2];
            uVar4 = puVar7[3];
            puVar7 = puVar7 + 4;
            uVar12 = uVar12 - 4;
            *(undefined4 *)puVar10 = uVar1;
            *(undefined4 *)((int)puVar10 + 4) = uVar2;
            *(undefined4 *)(puVar10 + 2) = uVar3;
            *(undefined4 *)((int)puVar10 + 0x14) = uVar4;
            puVar10 = puVar10 + 2;
          } while (uVar12 != 0);
          puVar7 = puVar14 + uVar13;
          puVar10 = (undefined8 *)((int)puVar5 + uVar13 * 4);
          if (uVar15 == uVar13) goto LAB_000130c6;
        }
        do {
          puVar6 = puVar7 + 1;
          *(undefined4 *)puVar10 = *puVar7;
          puVar7 = puVar6;
          puVar10 = (undefined8 *)((int)puVar10 + 4);
        } while (puVar6 != puVar9);
      }
LAB_000130c6:
      operator_delete(puVar14);
      *(int *)(param_1 + 0x54) = (int)puVar5 + 0x24;
      *(undefined8 **)(param_1 + 0x4c) = puVar5;
    }
    *puVar5 = 0;
    puVar5[1] = 0;
    puVar5[2] = 0;
    puVar5[3] = 0;
    *(undefined4 *)(puVar5 + 4) = 0;
    puVar5 = *(undefined8 **)(param_1 + 0x4c);
    *(undefined4 *)(param_1 + 0x48) = 0;
    *(int *)(param_1 + 0x50) = (int)puVar5 + 0x24;
  }
  operator_delete(puVar5);
  puVar5 = *(undefined8 **)(param_1 + 0x3c);
  if (puVar5 == *(undefined8 **)(param_1 + 0x40)) goto LAB_000131a8;
  pvVar8 = *(void **)puVar5;
  if (pvVar8 != (void *)0x0) {
    do {
      pvVar11 = *(void **)((int)pvVar8 + 8);
      operator_delete(pvVar8);
      pvVar8 = pvVar11;
    } while (pvVar11 != (void *)0x0);
    puVar5 = *(undefined8 **)(param_1 + 0x3c);
  }
  *(undefined8 **)(param_1 + 0x40) = puVar5;
  if (*(uint *)(param_1 + 0x44) < (int)puVar5 + 0x24U) {
    puVar5 = (undefined8 *)operator_new(0x24);
    puVar14 = *(undefined4 **)(param_1 + 0x3c);
    puVar9 = *(undefined4 **)(param_1 + 0x40);
    if (puVar14 != puVar9) {
      uVar12 = (int)puVar9 + (-4 - (int)puVar14);
      puVar7 = puVar14;
      puVar10 = puVar5;
      if ((0xb < uVar12) && (0xf < (uint)((int)puVar5 - (int)puVar14))) {
        uVar15 = (uVar12 >> 2) + 1;
        uVar13 = uVar15 & 0xfffffffc;
        uVar12 = uVar13;
        do {
          uVar1 = *puVar7;
          uVar2 = puVar7[1];
          uVar3 = puVar7[2];
          uVar4 = puVar7[3];
          puVar7 = puVar7 + 4;
          uVar12 = uVar12 - 4;
          *(undefined4 *)puVar10 = uVar1;
          *(undefined4 *)((int)puVar10 + 4) = uVar2;
          *(undefined4 *)(puVar10 + 2) = uVar3;
          *(undefined4 *)((int)puVar10 + 0x14) = uVar4;
          puVar10 = puVar10 + 2;
        } while (uVar12 != 0);
        puVar7 = puVar14 + uVar13;
        puVar10 = (undefined8 *)((int)puVar5 + uVar13 * 4);
        if (uVar15 == uVar13) goto LAB_0001317c;
      }
      do {
        puVar6 = puVar7 + 1;
        *(undefined4 *)puVar10 = *puVar7;
        puVar7 = puVar6;
        puVar10 = (undefined8 *)((int)puVar10 + 4);
      } while (puVar6 != puVar9);
    }
LAB_0001317c:
    operator_delete(puVar14);
    *(int *)(param_1 + 0x44) = (int)puVar5 + 0x24;
    *(undefined8 **)(param_1 + 0x3c) = puVar5;
  }
  *puVar5 = 0;
  puVar5[1] = 0;
  puVar5[2] = 0;
  puVar5[3] = 0;
  *(undefined4 *)(puVar5 + 4) = 0;
  puVar5 = *(undefined8 **)(param_1 + 0x3c);
  *(undefined4 *)(param_1 + 0x38) = 0;
  *(int *)(param_1 + 0x40) = (int)puVar5 + 0x24;
LAB_000131a8:
  operator_delete(puVar5);
  return param_1;
}


// ===== FUN_000131b2 @ 000131b2 =====

void FUN_000131b2(uint param_1,int *param_2,int *param_3)

{
  int *piVar1;
  undefined8 *puVar2;
  undefined4 *puVar3;
  int *piVar4;
  uint uVar5;
  int iVar6;
  int iVar7;
  undefined4 uVar8;
  undefined4 uVar9;
  int *piVar10;
  uint *puVar11;
  uint uVar12;
  undefined4 *puVar13;
  undefined4 uVar14;
  undefined4 uVar15;
  undefined4 *local_114;
  int *local_110;
  int *piStack_10c;
  int *local_104;
  int local_fc;
  undefined4 *local_f8 [4];
  int *local_e8;
  int local_e0;
  int *local_dc;
  int *piStack_d8;
  undefined4 local_d4;
  undefined1 auStack_d0 [8];
  uint local_c8;
  uint uStack_c4;
  int local_c0;
  int iStack_bc;
  undefined4 uStack_b8;
  int *local_b0;
  uint local_ac;
  uint local_a8;
  undefined4 **local_a4;
  undefined4 local_98;
  undefined8 *local_94;
  int iStack_90;
  int local_8c;
  undefined4 uStack_88;
  undefined4 *local_84;
  undefined4 *puStack_80;
  undefined4 *local_7c;
  undefined4 uStack_78;
  undefined4 *local_74;
  undefined4 *puStack_70;
  undefined4 *local_6c;
  undefined4 **local_68;
  undefined4 local_64;
  undefined4 **local_60;
  undefined4 local_5c;
  undefined8 local_58;
  undefined8 uStack_50;
  undefined4 **local_44;
  undefined4 local_40;
  int local_3c;
  
  local_3c = **(int **)(DAT_00012f64 + 0x12be6);
  local_98 = 0;
  puVar2 = (undefined8 *)operator_new(0x24);
  operator_delete((void *)0x0);
  uVar8 = 0;
  uVar9 = 0;
  uVar14 = 0;
  uVar15 = 0;
  *puVar2 = 0;
  puVar2[1] = 0;
  puVar2[2] = 0;
  puVar2[3] = 0;
  *(undefined4 *)(puVar2 + 4) = 0;
  iStack_90 = (int)puVar2 + 0x24;
  uStack_88 = 0;
  local_94 = puVar2;
  local_8c = iStack_90;
  puVar3 = (undefined4 *)operator_new(0x24);
  operator_delete((void *)0x0);
  *puVar3 = uVar8;
  puVar3[1] = uVar9;
  puVar3[4] = uVar14;
  puVar3[5] = uVar15;
  puVar3[4] = uVar8;
  puVar3[5] = uVar9;
  puVar3[8] = uVar14;
  puVar3[9] = uVar15;
  puVar3[8] = 0;
  puStack_80 = puVar3 + 9;
  uStack_78 = 0;
  local_84 = puVar3;
  local_7c = puStack_80;
  puVar3 = (undefined4 *)operator_new(0x24);
  operator_delete((void *)0x0);
  local_c0 = param_2[2];
  iStack_bc = param_2[3];
  *puVar3 = uVar8;
  puVar3[1] = uVar9;
  puVar3[4] = uVar14;
  puVar3[5] = uVar15;
  puVar3[4] = uVar8;
  puVar3[5] = uVar9;
  puVar3[8] = uVar14;
  puVar3[9] = uVar15;
  puVar3[8] = 0;
  puStack_70 = puVar3 + 9;
  local_ac = param_1 & 1;
  if (local_ac != 0) {
    param_1 = param_1 - 1;
  }
  uStack_b8 = 0;
  local_c8 = param_1;
  uStack_c4 = param_1;
  local_a8 = local_ac;
  local_74 = puVar3;
  local_6c = puStack_70;
  piVar4 = (int *)operator_new(0x10);
  iVar6 = DAT_00012f68;
  piVar4[2] = 0;
  piVar4[3] = 0;
  *piVar4 = iVar6 + 0x12ca0;
  piVar4[1] = 0;
  local_b0 = piVar4;
  FUN_00010ea8(local_f8,0);
  piVar1 = local_b0;
  local_e0 = 1;
  puVar3 = (undefined4 *)(DAT_00012f6c + 0x12cc0);
  local_d4 = 0;
  local_dc = (int *)0x0;
  piStack_d8 = (int *)0x0;
  local_f8[0] = puVar3;
  local_e8 = piVar4;
  FUN_00010ea8(&local_114,0);
  local_104 = piVar1;
  local_fc = 0;
  local_114 = (undefined4 *)(DAT_00012f70 + 0x12ce2);
  while( true ) {
    while (local_a8 != 1) {
      local_a4 = &local_114;
      FUN_00011c48(auStack_d0);
      if ((local_fc != 1) || (local_c0 + local_c8 <= uStack_c4)) goto LAB_00012d2e;
    }
    local_a4 = local_f8;
    FUN_00011ff0(auStack_d0);
    if ((local_e0 != 0) || (local_c0 + local_c8 <= uStack_c4)) break;
    uVar5 = FUN_00010ee4(local_f8);
    if ((uVar5 & 3) != 0) {
      FUN_000113a8(local_e8,0xbf00);
    }
  }
LAB_00012d2e:
  param_2[2] = uStack_c4 - local_c8;
  *param_2 = param_2[3];
  param_2[1] = (uStack_c4 - local_c8) + param_2[3];
  if (local_a8 == 1) {
    FUN_00010eea(local_f8);
    iVar6 = FUN_0001139e();
    iVar7 = (*(code *)*local_f8[0])(local_f8);
    if ((iVar7 + iVar6 & 3U) != 0) {
      FUN_000113a8(local_e8,0xbf00);
    }
    local_68 = (undefined4 **)(DAT_00012f74 + 0x12d86);
    local_58 = 0;
    uStack_50 = 0;
    local_40 = 0xf;
    local_64 = 0xf;
    local_5c = 0;
    local_60 = local_68;
    local_44 = local_68;
    FUN_00013abe(local_f8,1,&local_44);
    FUN_000113ec(local_e8,param_2[2] + param_2[3] + 1);
  }
  else {
    local_68 = &local_114;
    FUN_0001130c(&local_68);
  }
  piVar1 = piStack_d8;
  if (local_110 != piStack_10c) {
    do {
      uVar12 = *(uint *)(*local_110 + 0x10);
      uVar5 = (((uVar12 & 0xff) * 0x1003f + (uVar12 >> 8 & 0xff)) * 0x1003f +
              (uVar12 >> 0x10 & 0xff)) * 0x1003f + (uVar12 >> 0x18) &
              ((int)puStack_80 - (int)local_84 >> 2) - 2U;
      for (puVar11 = (uint *)local_84[uVar5]; puVar11 != (uint *)local_84[uVar5 + 1];
          puVar11 = (uint *)puVar11[2]) {
        if (*puVar11 == uVar12) {
          *(uint *)(*local_110 + 0x10) = puVar11[1];
          break;
        }
      }
      local_110 = local_110 + 1;
    } while (local_110 != piStack_10c);
  }
  if (local_dc != piStack_d8) {
    piVar10 = local_dc;
    do {
      uVar5 = *(uint *)(*piVar10 + 0x20);
      uVar12 = (((uVar5 & 0xff) * 0x1003f + (uVar5 >> 8 & 0xff)) * 0x1003f + (uVar5 >> 0x10 & 0xff))
               * 0x1003f + (uVar5 >> 0x18) & ((int)puStack_80 - (int)local_84 >> 2) - 2U;
      for (puVar11 = (uint *)local_84[uVar12]; puVar11 != (uint *)local_84[uVar12 + 1];
          puVar11 = (uint *)puVar11[2]) {
        if (*puVar11 == uVar5) {
          *(uint *)(*piVar10 + 0x20) = puVar11[1];
          break;
        }
      }
      piVar10 = piVar10 + 1;
    } while (piVar10 != piStack_d8);
    piVar10 = local_dc;
    do {
      puVar13 = (undefined4 *)*piVar10;
      uVar8 = FUN_0001139e(local_e8);
      *puVar13 = uVar8;
      if (puVar13[2] != puVar13[1]) {
        uVar8 = FUN_00010eea(local_f8);
        FUN_00013b5c(puVar13,uVar8);
      }
      FUN_0001138c(local_e8,puVar13 + 8,puVar13[10]);
      piVar10 = piVar10 + 1;
    } while (piVar10 != piVar1);
  }
  FUN_00010f12(&local_114);
  uVar8 = FUN_0001181c();
  uVar9 = FUN_0001139e(piVar4);
  iVar6 = FUN_00011bfa(uVar8,uVar9);
  if (iVar6 != 0) {
    FUN_00011264(local_f8,iVar6);
    FUN_00011264(&local_114,iVar6);
    iVar6 = FUN_00011780(local_a4);
    iVar7 = *(int *)(iVar6 + 8);
    iVar6 = *(int *)(iVar6 + 0xc);
    param_3[2] = iVar7;
    param_3[3] = iVar6;
    *param_3 = iVar6;
    param_3[1] = iVar7 + iVar6;
    if (local_ac == 1) {
      iVar6 = iVar6 + 1;
    }
    if (local_ac == 1) {
      param_3[3] = iVar6;
      *param_3 = iVar6;
      param_3[1] = iVar7 + iVar6;
    }
    *piVar4 = *(int *)(DAT_00012f78 + 0x12f10) + 8;
    local_104 = (int *)0x0;
    local_e8 = (int *)0x0;
    operator_delete((void *)piVar4[1]);
    operator_delete(piVar4);
  }
  FUN_00010ec4(&local_114);
  local_f8[0] = puVar3;
  operator_delete(local_dc);
  FUN_00010ec4(local_f8);
  FUN_00012f84(auStack_d0);
  if (**(int **)(DAT_00012f7c + 0x12f4e) != local_3c) {
                    /* WARNING: Subroutine does not return */
    __stack_chk_fail();
  }
  return;
}


// ===== FUN_000131b8 @ 000131b8 =====

void FUN_000131b8(int param_1,int param_2,int *param_3)

{
  uint uVar1;
  int iVar2;
  undefined4 uVar3;
  uint uVar4;
  int iVar5;
  uint local_28;
  int local_24;
  int local_1c;
  
  local_1c = **(int **)(DAT_00013244 + 0x131ca);
  iVar5 = *param_3;
  iVar2 = FUN_0001139e(*(undefined4 *)(param_1 + 0x10));
  if (iVar5 == 0) {
    local_28 = 0;
    local_24 = iVar2;
    FUN_0001325a(param_3 + 1,&local_28);
    uVar3 = *(undefined4 *)(param_1 + 0x10);
    local_28 = *(int *)(param_2 + 4) << 0xc | 0xe59f0000;
  }
  else {
    uVar4 = iVar5 - iVar2;
    uVar3 = *(undefined4 *)(param_1 + 0x10);
    uVar1 = uVar4 >> 8;
    if ((int)uVar4 < 0) {
      uVar4 = -uVar4;
    }
    local_28 = (uVar4 & 0xfff) + (uVar1 & 0x800000) ^ 0x1800000 | *(int *)(param_2 + 4) << 0xc |
               0xe41f0000;
  }
  FUN_0001138c(uVar3,&local_28,4);
  if (**(int **)(DAT_00013248 + 0x13232) != local_1c) {
                    /* WARNING: Subroutine does not return */
    __stack_chk_fail();
  }
  return;
}


// ===== FUN_0001325a @ 0001325a =====

void FUN_0001325a(undefined4 *param_1,undefined8 *param_2)

{
  undefined4 *puVar1;
  undefined8 *puVar2;
  undefined8 *puVar3;
  undefined8 *puVar4;
  int iVar5;
  uint uVar6;
  undefined8 *puVar7;
  undefined8 *puVar8;
  undefined8 *puVar9;
  int iVar10;
  undefined8 uVar11;
  
  puVar4 = (undefined8 *)param_1[1];
  puVar9 = (undefined8 *)param_1[2];
  if (puVar9 != puVar4) {
    uVar11 = *param_2;
    *(undefined4 *)(puVar4 + 1) = *(undefined4 *)(param_2 + 1);
    *puVar4 = uVar11;
    param_1[1] = param_1[1] + 0xc;
    return;
  }
  puVar4 = (undefined8 *)*param_1;
  puVar8 = (undefined8 *)((int)param_2 + 0xc);
  if ((param_2 < puVar4) || (puVar9 < puVar8)) {
    iVar10 = (int)puVar9 - (int)puVar4;
    iVar5 = (iVar10 >> 2) * -0x55555555 + 1;
    if ((puVar9 < (undefined8 *)((int)puVar4 + iVar5 * 0xc)) &&
       (uVar6 = (uint)(iVar5 * 3) >> 1, puVar9 < (undefined8 *)((int)puVar4 + uVar6 * 0xc))) {
      puVar4 = (undefined8 *)operator_new(uVar6 * 0xc);
      puVar3 = (undefined8 *)param_1[1];
      puVar2 = (undefined8 *)*param_1;
      puVar7 = puVar4;
      for (puVar9 = puVar2; puVar9 != puVar3; puVar9 = (undefined8 *)((int)puVar9 + 0xc)) {
        uVar11 = *puVar9;
        *(undefined4 *)(puVar7 + 1) = *(undefined4 *)(puVar9 + 1);
        *puVar7 = uVar11;
        puVar7 = (undefined8 *)((int)puVar7 + 0xc);
      }
      operator_delete(puVar2);
      puVar9 = (undefined8 *)((int)puVar4 + iVar10);
      param_1[2] = (void *)((int)puVar4 + uVar6 * 0xc);
      *param_1 = puVar4;
      param_1[1] = puVar9;
    }
    puVar2 = (undefined8 *)((int)puVar4 + iVar10);
    puVar7 = puVar9;
    if (puVar2 != puVar9) {
      do {
        uVar11 = *(undefined8 *)((int)puVar9 + -0xc);
        puVar1 = (undefined4 *)((int)puVar9 + -4);
        puVar9 = (undefined8 *)((int)puVar9 + -0xc);
        *(undefined4 *)(puVar7 + 1) = *puVar1;
        *puVar7 = uVar11;
        puVar7 = (undefined8 *)((int)puVar7 + -0xc);
      } while (puVar9 != puVar2);
      puVar4 = (undefined8 *)*param_1;
    }
    param_1[1] = (void *)((int)puVar4 + iVar5 * 0xc);
  }
  else {
    iVar10 = (int)puVar9 - (int)puVar4;
    iVar5 = (iVar10 >> 2) * -0x55555555 + 1;
    puVar8 = puVar4;
    if ((puVar9 < (undefined8 *)((int)puVar4 + iVar5 * 0xc)) &&
       (uVar6 = (uint)(iVar5 * 3) >> 1, puVar9 < (undefined8 *)((int)puVar4 + uVar6 * 0xc))) {
      puVar8 = (undefined8 *)operator_new(uVar6 * 0xc);
      puVar3 = (undefined8 *)param_1[1];
      puVar2 = (undefined8 *)*param_1;
      puVar7 = puVar8;
      for (puVar9 = puVar2; puVar9 != puVar3; puVar9 = (undefined8 *)((int)puVar9 + 0xc)) {
        uVar11 = *puVar9;
        *(undefined4 *)(puVar7 + 1) = *(undefined4 *)(puVar9 + 1);
        *puVar7 = uVar11;
        puVar7 = (undefined8 *)((int)puVar7 + 0xc);
      }
      operator_delete(puVar2);
      puVar9 = (undefined8 *)((int)puVar8 + iVar10);
      param_1[2] = (void *)((int)puVar8 + uVar6 * 0xc);
      *param_1 = puVar8;
      param_1[1] = puVar9;
    }
    puVar2 = (undefined8 *)((int)puVar8 + iVar10);
    puVar7 = puVar9;
    if (puVar2 != puVar9) {
      do {
        uVar11 = *(undefined8 *)((int)puVar9 + -0xc);
        puVar1 = (undefined4 *)((int)puVar9 + -4);
        puVar9 = (undefined8 *)((int)puVar9 + -0xc);
        *(undefined4 *)(puVar7 + 1) = *puVar1;
        *puVar7 = uVar11;
        puVar7 = (undefined8 *)((int)puVar7 + -0xc);
      } while (puVar9 != puVar2);
      puVar8 = (undefined8 *)*param_1;
    }
    param_2 = (undefined8 *)(((int)param_2 - (int)puVar4) + (int)puVar8);
    param_1[1] = (void *)((int)puVar8 + iVar5 * 0xc);
    puVar8 = (undefined8 *)((int)param_2 + 0xc);
  }
  do {
    uVar11 = *param_2;
    puVar4 = param_2 + 1;
    param_2 = (undefined8 *)((int)param_2 + 0xc);
    *(undefined4 *)(puVar2 + 1) = *(undefined4 *)puVar4;
    *puVar2 = uVar11;
    puVar2 = (undefined8 *)((int)puVar2 + 0xc);
  } while (param_2 != puVar8);
  return;
}


// ===== FUN_000133f8 @ 000133f8 =====

void FUN_000133f8(int param_1,int param_2,int *param_3)

{
  int iVar1;
  int local_40;
  int local_3c;
  int local_38;
  undefined4 local_34;
  ulonglong local_30;
  undefined8 uStack_28;
  int local_20;
  undefined4 local_1c;
  int local_18;
  
  local_18 = **(int **)(DAT_0001349c + 0x13408);
  iVar1 = *param_3;
  local_3c = FUN_0001139e(*(undefined4 *)(param_1 + 0x10));
  if (iVar1 == 0) {
    local_40 = 1;
    FUN_0001325a(param_3 + 1,&local_40);
    local_1c = *(undefined4 *)(param_2 + 4);
    local_30 = 0;
    local_20 = DAT_000134a4 + 0x1346e;
  }
  else {
    local_1c = *(undefined4 *)(param_2 + 4);
    local_20 = DAT_000134a0 + 0x1342a;
    local_30 = (ulonglong)(uint)(iVar1 - local_3c);
  }
  uStack_28 = 0;
  local_34 = 0;
  local_3c = 0xf;
  local_40 = local_20;
  local_38 = local_20;
  FUN_00013abe(param_1,1,&local_20,&local_40);
  if (**(int **)(DAT_000134a8 + 0x1348c) != local_18) {
                    /* WARNING: Subroutine does not return */
    __stack_chk_fail();
  }
  return;
}


// ===== FUN_000134ac @ 000134ac =====

undefined8 * FUN_000134ac(undefined8 *param_1,undefined1 param_2)

{
  undefined8 *puVar1;
  undefined8 *puVar2;
  undefined8 *puVar3;
  undefined8 *puVar4;
  undefined8 *puVar5;
  undefined4 uVar6;
  undefined4 uVar7;
  undefined4 uVar8;
  undefined4 uVar9;
  undefined8 uVar10;
  
  uVar6 = 0;
  uVar7 = 0;
  uVar8 = 0;
  uVar9 = 0;
  *param_1 = 0;
  param_1[1] = 0;
  puVar1 = (undefined8 *)operator_new(0x30);
  puVar3 = *(undefined8 **)(param_1 + 1);
  puVar2 = *(undefined8 **)((int)param_1 + 4);
  puVar4 = puVar1;
  for (puVar5 = puVar2; puVar5 != puVar3; puVar5 = (undefined8 *)((int)puVar5 + 0xc)) {
    uVar10 = *puVar5;
    *(undefined4 *)(puVar4 + 1) = *(undefined4 *)(puVar5 + 1);
    *puVar4 = uVar10;
    puVar4 = (undefined8 *)((int)puVar4 + 0xc);
  }
  operator_delete(puVar2);
  *(undefined4 *)(param_1 + 2) = uVar6;
  *(undefined4 *)((int)param_1 + 0x14) = uVar7;
  *(undefined4 *)(param_1 + 4) = uVar8;
  *(undefined4 *)((int)param_1 + 0x24) = uVar9;
  *(undefined8 **)(param_1 + 1) = puVar1;
  *(undefined8 **)((int)param_1 + 0xc) = puVar1 + 6;
  *(undefined4 *)param_1 = 0;
  *(undefined8 **)((int)param_1 + 4) = puVar1;
  puVar1 = (undefined8 *)operator_new(0x30);
  puVar3 = *(undefined8 **)(param_1 + 3);
  puVar2 = *(undefined8 **)((int)param_1 + 0x14);
  puVar4 = puVar1;
  for (puVar5 = puVar2; puVar5 != puVar3; puVar5 = (undefined8 *)((int)puVar5 + 0xc)) {
    uVar10 = *puVar5;
    *(undefined4 *)(puVar4 + 1) = *(undefined4 *)(puVar5 + 1);
    *puVar4 = uVar10;
    puVar4 = (undefined8 *)((int)puVar4 + 0xc);
  }
  operator_delete(puVar2);
  *(undefined1 *)((int)param_1 + 0x2c) = param_2;
  *(undefined4 *)(param_1 + 2) = 0;
  *(undefined8 **)((int)param_1 + 0x14) = puVar1;
  *(undefined8 **)(param_1 + 3) = puVar1;
  *(undefined8 **)((int)param_1 + 0x1c) = puVar1 + 6;
  *(undefined4 *)(param_1 + 4) = 0;
  *(undefined4 *)((int)param_1 + 0x24) = 0;
  *(undefined4 *)(param_1 + 5) = 0;
  return param_1;
}


// ===== FUN_0001355c @ 0001355c =====

void FUN_0001355c(undefined4 *param_1,undefined8 *param_2,undefined4 param_3,undefined8 *param_4)

{
  undefined8 *puVar1;
  undefined8 *puVar2;
  undefined8 *puVar3;
  undefined4 *puVar4;
  undefined8 *puVar5;
  int iVar6;
  undefined8 *puVar7;
  uint uVar8;
  undefined4 *puVar9;
  undefined4 *puVar10;
  undefined8 *puVar11;
  undefined8 *puVar12;
  uint uVar13;
  int iVar14;
  undefined8 *puVar15;
  uint uVar16;
  uint uVar17;
  bool bVar18;
  bool bVar19;
  undefined8 uVar20;
  undefined8 uVar21;
  
  puVar15 = (undefined8 *)param_1[2];
  if (puVar15 != (undefined8 *)param_1[1]) {
    *(undefined4 *)param_1[1] = *(undefined4 *)param_2;
    param_1[1] = param_1[1] + 4;
    return;
  }
  puVar11 = (undefined8 *)*param_1;
  puVar7 = (undefined8 *)((int)param_2 + 4);
  if ((param_2 < puVar11) || (puVar15 < puVar7)) {
    iVar6 = (int)puVar15 - (int)puVar11;
    iVar14 = (iVar6 >> 2) + 1;
    param_4 = puVar11;
    puVar1 = puVar15;
    if ((puVar15 < (undefined8 *)((int)puVar11 + iVar14 * 4)) &&
       (uVar13 = (uint)(iVar14 * 3) >> 1, puVar15 < (undefined8 *)((int)puVar11 + uVar13 * 4))) {
      param_4 = (undefined8 *)operator_new(uVar13 << 2);
      puVar2 = (undefined8 *)*param_1;
      puVar1 = (undefined8 *)param_1[1];
      if (puVar2 != puVar1) {
        uVar8 = (int)puVar1 + (-4 - (int)puVar2);
        puVar12 = param_4;
        puVar3 = puVar2;
        if ((0xb < uVar8) && (0xf < (uint)((int)param_4 - (int)puVar2))) {
          uVar16 = (uVar8 >> 2) + 1;
          uVar17 = uVar16 & 0xfffffffc;
          puVar12 = puVar2;
          uVar8 = uVar17;
          puVar3 = param_4;
          do {
            uVar20 = *puVar12;
            uVar21 = puVar12[1];
            puVar12 = puVar12 + 2;
            uVar8 = uVar8 - 4;
            *puVar3 = uVar20;
            puVar3[1] = uVar21;
            puVar3 = puVar3 + 2;
          } while (uVar8 != 0);
          puVar12 = (undefined8 *)((int)param_4 + uVar17 * 4);
          puVar3 = (undefined8 *)((int)puVar2 + uVar17 * 4);
          if (uVar16 == uVar17) goto LAB_00013720;
        }
        do {
          puVar5 = (undefined8 *)((int)puVar3 + 4);
          *(undefined4 *)puVar12 = *(undefined4 *)puVar3;
          puVar12 = (undefined8 *)((int)puVar12 + 4);
          puVar3 = puVar5;
        } while (puVar5 != puVar1);
      }
LAB_00013720:
      operator_delete(puVar2);
      puVar1 = (undefined8 *)((int)param_4 + iVar6);
      param_1[2] = (undefined4 *)((int)param_4 + uVar13 * 4);
      *param_1 = param_4;
      param_1[1] = puVar1;
    }
    puVar2 = (undefined8 *)((int)param_4 + iVar6);
    if (puVar2 != puVar1) {
      puVar12 = (undefined8 *)((int)puVar1 + 4);
      uVar13 = (((int)puVar1 + (int)puVar11) - ((int)param_4 + (int)puVar15)) - 4;
      if (uVar13 < 0xdc) {
LAB_00013772:
        do {
          puVar1 = (undefined8 *)((int)puVar1 - 4);
          *(undefined4 *)((int)puVar12 + -4) = *(undefined4 *)puVar1;
          puVar12 = (undefined8 *)((int)puVar12 + -4);
        } while (puVar1 != puVar2);
      }
      else {
        puVar15 = (undefined8 *)((int)puVar1 - (uVar13 & 0xfffffffc));
        bVar19 = puVar1 <= puVar15;
        bVar18 = puVar15 == puVar1;
        if (!bVar19 || bVar18) {
          puVar4 = (undefined4 *)((int)puVar1 + -4);
          puVar10 = (undefined4 *)((int)puVar4 - (uVar13 & 0xfffffffc));
          bVar19 = puVar4 <= puVar10;
          bVar18 = puVar10 == puVar4;
        }
        if (bVar19 && !bVar18) goto LAB_00013772;
        uVar8 = (uVar13 >> 2) + 1;
        uVar16 = uVar8 & 0xfffffffc;
        uVar13 = uVar16;
        puVar11 = puVar1;
        puVar15 = puVar12;
        do {
          uVar20 = puVar11[-1];
          uVar13 = uVar13 - 4;
          puVar15[-2] = puVar11[-2];
          puVar15[-1] = uVar20;
          puVar11 = puVar11 + -2;
          puVar15 = puVar15 + -2;
        } while (uVar13 != 0);
        puVar1 = (undefined8 *)((int)puVar1 + uVar16 * -4);
        puVar12 = (undefined8 *)((int)puVar12 + uVar16 * -4);
        if (uVar8 != uVar16) goto LAB_00013772;
      }
      param_4 = (undefined8 *)*param_1;
    }
    param_4 = (undefined8 *)((int)param_4 + iVar14 * 4);
    param_1[1] = param_4;
    goto LAB_00013786;
  }
  iVar14 = (int)puVar15 - (int)puVar11;
  iVar6 = (iVar14 >> 2) + 1;
  puVar7 = puVar15;
  puVar1 = puVar11;
  if ((puVar15 < (undefined8 *)((int)puVar11 + iVar6 * 4)) &&
     (uVar13 = (uint)(iVar6 * 3) >> 1, puVar15 < (undefined8 *)((int)puVar11 + uVar13 * 4))) {
    puVar1 = (undefined8 *)operator_new(uVar13 << 2);
    puVar7 = (undefined8 *)*param_1;
    puVar2 = (undefined8 *)param_1[1];
    if (puVar7 != puVar2) {
      uVar8 = (int)puVar2 + (-4 - (int)puVar7);
      puVar12 = puVar1;
      puVar3 = puVar7;
      if ((0xb < uVar8) && (0xf < (uint)((int)puVar1 - (int)puVar7))) {
        uVar16 = (uVar8 >> 2) + 1;
        uVar17 = uVar16 & 0xfffffffc;
        param_4 = (undefined8 *)((int)puVar7 + uVar17 * 4);
        uVar8 = uVar17;
        do {
          uVar20 = *puVar3;
          uVar21 = puVar3[1];
          puVar3 = puVar3 + 2;
          uVar8 = uVar8 - 4;
          *puVar12 = uVar20;
          puVar12[1] = uVar21;
          puVar12 = puVar12 + 2;
        } while (uVar8 != 0);
        puVar12 = (undefined8 *)((int)puVar1 + uVar17 * 4);
        puVar3 = param_4;
        if (uVar16 == uVar17) goto LAB_0001361a;
      }
      do {
        param_4 = (undefined8 *)((int)puVar3 + 4);
        *(undefined4 *)puVar12 = *(undefined4 *)puVar3;
        puVar12 = (undefined8 *)((int)puVar12 + 4);
        puVar3 = param_4;
      } while (param_4 != puVar2);
    }
LAB_0001361a:
    operator_delete(puVar7);
    puVar7 = (undefined8 *)((int)puVar1 + iVar14);
    param_1[2] = (undefined4 *)((int)puVar1 + uVar13 * 4);
    *param_1 = puVar1;
    param_1[1] = puVar7;
  }
  puVar2 = (undefined8 *)((int)puVar1 + iVar14);
  if (puVar2 != puVar7) {
    puVar10 = (undefined4 *)((int)puVar7 + 4);
    uVar13 = (((int)puVar7 + (int)puVar11) - ((int)puVar1 + (int)puVar15)) - 4;
    if (uVar13 < 0xdc) {
LAB_0001366a:
      do {
        puVar10 = puVar10 + -1;
        param_4 = (undefined8 *)((int)puVar7 - 4);
        *puVar10 = *(undefined4 *)param_4;
        puVar7 = param_4;
      } while (param_4 != puVar2);
    }
    else {
      puVar15 = (undefined8 *)((int)puVar7 - (uVar13 & 0xfffffffc));
      bVar19 = puVar7 <= puVar15;
      bVar18 = puVar15 == puVar7;
      if (!bVar19 || bVar18) {
        puVar9 = (undefined4 *)((int)puVar7 + -4);
        puVar4 = (undefined4 *)((int)puVar9 - (uVar13 & 0xfffffffc));
        bVar19 = puVar9 <= puVar4;
        bVar18 = puVar4 == puVar9;
      }
      if (bVar19 && !bVar18) goto LAB_0001366a;
      uVar8 = (uVar13 >> 2) + 1;
      uVar16 = uVar8 & 0xfffffffc;
      puVar10 = puVar10 + -uVar16;
      param_4 = (undefined8 *)((int)puVar7 + uVar16 * -4);
      puVar15 = (undefined8 *)((int)puVar7 + -0xc);
      uVar13 = uVar16;
      do {
        uVar20 = puVar7[-1];
        uVar13 = uVar13 - 4;
        *puVar15 = puVar7[-2];
        puVar15[1] = uVar20;
        puVar15 = puVar15 + -2;
        puVar7 = puVar7 + -2;
      } while (uVar13 != 0);
      puVar7 = param_4;
      if (uVar8 != uVar16) goto LAB_0001366a;
    }
    puVar1 = (undefined8 *)*param_1;
  }
  param_1[1] = (undefined4 *)((int)puVar1 + iVar6 * 4);
  param_2 = (undefined8 *)((int)puVar1 + ((int)param_2 - (int)puVar11));
  puVar7 = (undefined8 *)((int)param_2 + 4);
LAB_00013786:
  uVar13 = (int)puVar7 + (-4 - (int)param_2);
  if (0xb < uVar13) {
    param_4 = (undefined8 *)((int)puVar2 - (int)param_2);
  }
  if (0xb < uVar13 && (undefined8 *)0xf < param_4) {
    uVar16 = (uVar13 >> 2) + 1;
    uVar8 = uVar16 & 0xfffffffc;
    puVar11 = (undefined8 *)((int)param_2 + uVar8 * 4);
    puVar15 = (undefined8 *)((int)puVar2 + uVar8 * 4);
    uVar13 = uVar8;
    do {
      uVar20 = *param_2;
      uVar21 = param_2[1];
      param_2 = param_2 + 2;
      uVar13 = uVar13 - 4;
      *puVar2 = uVar20;
      puVar2[1] = uVar21;
      puVar2 = puVar2 + 2;
    } while (uVar13 != 0);
    puVar2 = puVar15;
    param_2 = puVar11;
    if (uVar16 == uVar8) {
      return;
    }
  }
  do {
    puVar15 = (undefined8 *)((int)param_2 + 4);
    *(undefined4 *)puVar2 = *(undefined4 *)param_2;
    puVar2 = (undefined8 *)((int)puVar2 + 4);
    param_2 = puVar15;
  } while (puVar15 != puVar7);
  return;
}


// ===== FUN_00013838 @ 00013838 =====

void FUN_00013838(int *param_1,int *param_2,uint *param_3)

{
  uint uVar1;
  uint uVar2;
  uint *puVar3;
  int iVar4;
  uint uVar5;
  uint *puVar6;
  uint uVar7;
  int iVar8;
  
  uVar1 = *param_3;
  iVar4 = param_2[1];
  uVar5 = ((uint)(param_2[2] - iVar4) >> 2) - 2 &
          (((uVar1 & 0xff) * 0x1003f + (uVar1 >> 8 & 0xff)) * 0x1003f + (uVar1 >> 0x10 & 0xff)) *
          0x1003f + (uVar1 >> 0x18);
  puVar3 = *(uint **)(iVar4 + uVar5 * 4);
  puVar6 = *(uint **)(iVar4 + uVar5 * 4 + 4);
  *(undefined1 *)(param_1 + 1) = 0;
  for (; puVar3 != puVar6; puVar3 = (uint *)puVar3[2]) {
    if (*puVar3 == uVar1) {
      *param_1 = (int)puVar3;
      return;
    }
  }
  *param_1 = 0;
  puVar6 = (uint *)operator_new(0x10);
  uVar1 = *param_3;
  uVar5 = param_3[1];
  iVar8 = param_2[1];
  iVar4 = param_2[2];
  *puVar6 = uVar1;
  puVar6[1] = uVar5;
  iVar4 = iVar4 - iVar8 >> 2;
  uVar7 = iVar4 - 2U &
          (((uVar1 & 0xff) * 0x1003f + (uVar1 >> 8 & 0xff)) * 0x1003f + (uVar1 >> 0x10 & 0xff)) *
          0x1003f + (uVar1 >> 0x18);
  puVar3 = (uint *)(iVar8 + uVar7 * 4);
  uVar5 = puVar3[1];
  puVar6[2] = uVar5;
  uVar1 = uVar7;
  if (uVar5 == 0) {
    for (; uVar1 != 0; uVar1 = uVar1 - 1) {
      if (*(int *)(iVar8 + uVar1 * 4) != 0) goto LAB_000138f6;
    }
    uVar1 = 0;
LAB_000138f6:
    uVar1 = *(uint *)(iVar8 + uVar1 * 4);
    do {
      uVar2 = uVar1;
      if (uVar2 == 0) {
        puVar6[3] = 0;
        goto LAB_00013910;
      }
      uVar1 = *(uint *)(uVar2 + 8);
    } while (*(uint *)(uVar2 + 8) != 0);
    *(uint **)(uVar2 + 8) = puVar6;
    puVar6[3] = uVar2;
    uVar1 = *puVar3;
  }
  else {
    uVar1 = *(uint *)(uVar5 + 0xc);
    puVar6[3] = uVar1;
    *(uint **)(uVar5 + 0xc) = puVar6;
    if (uVar1 == 0) {
LAB_00013910:
      uVar1 = *puVar3;
    }
    else {
      *(uint **)(uVar1 + 8) = puVar6;
      uVar1 = *puVar3;
    }
  }
  for (; (uVar5 == uVar1 && (*puVar3 = (uint)puVar6, uVar7 != 0)); uVar7 = uVar7 - 1) {
    puVar3 = puVar3 + -1;
    uVar1 = *puVar3;
  }
  *param_2 = *param_2 + 1;
  FUN_00013940(param_2,iVar4);
  *param_1 = (int)puVar6;
  *(undefined1 *)(param_1 + 1) = 1;
  return;
}


// ===== FUN_00013940 @ 00013940 =====

void FUN_00013940(int *param_1,int param_2)

{
  undefined8 *puVar1;
  uint uVar2;
  uint uVar3;
  undefined8 *puVar4;
  undefined4 *puVar5;
  undefined8 *puVar6;
  undefined4 *puVar7;
  undefined8 *puVar8;
  int iVar10;
  uint *puVar11;
  uint *puVar12;
  uint *puVar13;
  uint uVar14;
  undefined8 *puVar15;
  int iVar16;
  int iVar17;
  undefined8 *puVar18;
  uint uVar19;
  undefined8 uVar20;
  undefined8 uVar21;
  undefined8 *puVar9;
  
  if (*param_1 + 1U <= (uint)(param_2 * 4)) {
    return;
  }
  puVar15 = (undefined8 *)param_1[1];
  iVar17 = param_1[2];
  iVar10 = iVar17 - (int)puVar15;
  puVar12 = *(uint **)puVar15;
  iVar16 = iVar10 * 2 + -7;
  param_1[2] = (int)puVar15;
  puVar1 = puVar15;
  if ((undefined4 *)((int)puVar15 + iVar16 * 4) <= (undefined4 *)param_1[3]) goto LAB_000139f0;
  puVar1 = (undefined8 *)operator_new(iVar16 * 4);
  puVar18 = (undefined8 *)param_1[1];
  puVar6 = (undefined8 *)param_1[2];
  if (puVar18 != puVar6) {
    uVar2 = (int)puVar6 + (-4 - (int)puVar18);
    puVar4 = puVar1;
    puVar9 = puVar18;
    if ((0xb < uVar2) && (0xf < (uint)((int)puVar1 - (int)puVar18))) {
      uVar3 = (uVar2 >> 2) + 1;
      uVar19 = uVar3 & 0xfffffffc;
      puVar4 = puVar18;
      puVar9 = puVar1;
      uVar2 = uVar19;
      do {
        uVar20 = *puVar4;
        uVar21 = puVar4[1];
        puVar4 = puVar4 + 2;
        uVar2 = uVar2 - 4;
        *puVar9 = uVar20;
        puVar9[1] = uVar21;
        puVar9 = puVar9 + 2;
      } while (uVar2 != 0);
      puVar4 = (undefined8 *)((int)puVar1 + uVar19 * 4);
      puVar9 = (undefined8 *)((int)puVar18 + uVar19 * 4);
      if (uVar3 == uVar19) goto LAB_000139e0;
    }
    do {
      puVar8 = (undefined8 *)((int)puVar9 + 4);
      *(undefined4 *)puVar4 = *(undefined4 *)puVar9;
      puVar4 = (undefined8 *)((int)puVar4 + 4);
      puVar9 = puVar8;
    } while (puVar8 != puVar6);
  }
LAB_000139e0:
  operator_delete(puVar18);
  param_1[3] = (int)((int)puVar1 + iVar16 * 4);
  param_1[1] = (int)puVar1;
LAB_000139f0:
  if (0 < iVar16) {
    puVar5 = (undefined4 *)((int)puVar1 + (int)puVar15 * -8 + iVar17 * 8 + -0x1c);
    puVar7 = (undefined4 *)((int)puVar1 + 4);
    if ((undefined4 *)((int)puVar1 + 4) < puVar5) {
      puVar7 = puVar5;
    }
    FUN_00015ac0(puVar1,(~(uint)puVar1 + (int)puVar7 & 0xfffffffc) + 4);
    puVar1 = (undefined8 *)param_1[1];
  }
  param_1[2] = (int)((int)puVar1 + iVar16 * 4);
  if (puVar12 != (uint *)0x0) {
    do {
      uVar2 = *puVar12;
      puVar13 = (uint *)puVar12[2];
      puVar12[2] = 0;
      puVar12[3] = 0;
      uVar3 = (((uVar2 & 0xff) * 0x1003f + (uVar2 >> 8 & 0xff)) * 0x1003f + (uVar2 >> 0x10 & 0xff))
              * 0x1003f + (uVar2 >> 0x18) & iVar10 * 2 - 9U;
      puVar11 = (uint *)((int)puVar1 + uVar3 * 4);
      uVar19 = puVar11[1];
      puVar12[2] = uVar19;
      uVar2 = uVar3;
      if (uVar19 == 0) {
        for (; uVar2 != 0; uVar2 = uVar2 - 1) {
          if (*(int *)((int)puVar1 + uVar2 * 4) != 0) goto LAB_00013a88;
        }
        uVar2 = 0;
LAB_00013a88:
        uVar2 = *(uint *)((int)puVar1 + uVar2 * 4);
        do {
          uVar14 = uVar2;
          if (uVar14 == 0) {
            puVar12[3] = 0;
            goto LAB_00013aa0;
          }
          uVar2 = *(uint *)(uVar14 + 8);
        } while (*(uint *)(uVar14 + 8) != 0);
        *(uint **)(uVar14 + 8) = puVar12;
        puVar12[3] = uVar14;
      }
      else {
        puVar12[3] = *(uint *)(uVar19 + 0xc);
        *(uint **)(uVar19 + 0xc) = puVar12;
        if (puVar12[3] != 0) {
          *(uint **)(puVar12[3] + 8) = puVar12;
        }
      }
LAB_00013aa0:
      uVar2 = *puVar11;
      for (; (uVar19 == uVar2 && (*puVar11 = (uint)puVar12, uVar3 != 0)); uVar3 = uVar3 - 1) {
        puVar11 = puVar11 + -1;
        uVar2 = *puVar11;
      }
      puVar12 = puVar13;
    } while (puVar13 != (uint *)0x0);
  }
  return;
}


// ===== FUN_00013abe @ 00013abe =====

void FUN_00013abe(int param_1,undefined4 param_2,int param_3,int param_4)

{
  ushort uVar1;
  short sVar2;
  uint uVar3;
  int iVar4;
  int iVar5;
  
  uVar3 = *(uint *)(param_4 + 4);
  if (uVar3 == 0xf) {
    iVar5 = *(int *)(param_4 + 0x10);
    sVar2 = 0xf;
    iVar4 = *(int *)(param_3 + 4);
    if (0 < iVar5) {
      sVar2 = 0x8f;
    }
    FUN_000113a8(*(undefined4 *)(param_1 + 0x10),sVar2 + -0x7b0);
    if (iVar5 < 0) {
      iVar5 = -iVar5;
    }
    uVar1 = (ushort)iVar5 | (ushort)(iVar4 << 0xc);
  }
  else {
    iVar4 = *(int *)(param_4 + 0x1c);
    iVar5 = *(int *)(param_4 + 0x10);
    if ((iVar4 == 0) && (-1 < iVar5)) {
      FUN_000113a8(*(undefined4 *)(param_1 + 0x10),uVar3 & 0xffff | 0xf8d0);
      uVar1 = (ushort)iVar5 | (ushort)(*(int *)(param_3 + 4) << 0xc);
    }
    else {
      FUN_000113a8(*(undefined4 *)(param_1 + 0x10),uVar3 & 0xffff | 0xf850);
      uVar1 = (short)*(undefined4 *)(param_3 + 4) * 0x1000;
      if (iVar4 == 1) {
        uVar1 = uVar1 + 0x400;
      }
      if (iVar5 < 1) {
        uVar1 = uVar1 + 0x200;
      }
      if (iVar4 - 1U < 2) {
        uVar1 = uVar1 + 0x100;
      }
      if (iVar5 < 0) {
        iVar5 = -iVar5;
      }
      uVar1 = uVar1 | (ushort)iVar5 | 0x800;
    }
  }
  FUN_000113a8(*(undefined4 *)(param_1 + 0x10),uVar1);
  return;
}


// ===== FUN_00013b5c @ 00013b5c =====

void FUN_00013b5c(int *param_1,undefined4 param_2)

{
  ushort uVar1;
  ushort uVar2;
  int iVar3;
  int iVar4;
  int iVar5;
  int *piVar6;
  int *piVar7;
  
  piVar6 = (int *)param_1[1];
  piVar7 = (int *)param_1[2];
  while( true ) {
    if (piVar6 == piVar7) {
      return;
    }
    FUN_0001139a(param_2);
    iVar5 = piVar6[1];
    iVar3 = FUN_0001139a(param_2);
    uVar1 = *(ushort *)(iVar3 + iVar5);
    iVar5 = piVar6[1];
    iVar3 = FUN_0001139a(param_2);
    if (*piVar6 != 1) break;
    iVar4 = piVar6[1];
    uVar2 = *(ushort *)(iVar3 + iVar5 + 2);
    iVar3 = (*param_1 - iVar4) + -4;
    iVar5 = FUN_0001139a(param_2);
    *(ushort *)(iVar5 + iVar4) = uVar1 & 0xff7f | (ushort)(0 < iVar3) << 7;
    iVar5 = piVar6[1];
    if (iVar3 < 0) {
      iVar3 = -iVar3;
    }
    iVar4 = FUN_0001139a(param_2);
    piVar6 = piVar6 + 3;
    *(ushort *)(iVar4 + iVar5 + 2) = uVar2 & 0xf000 | (ushort)iVar3;
  }
  if (*piVar6 == 0) {
                    /* WARNING: Subroutine does not return */
    abort();
  }
                    /* WARNING: Subroutine does not return */
  abort();
}


// ===== FUN_00013be6 @ 00013be6 =====

void FUN_00013be6(int *param_1,int *param_2,uint *param_3)

{
  uint uVar1;
  uint uVar2;
  uint *puVar3;
  int iVar4;
  uint uVar5;
  uint *puVar6;
  uint uVar7;
  int iVar8;
  
  uVar1 = *param_3;
  iVar4 = param_2[1];
  uVar5 = ((uint)(param_2[2] - iVar4) >> 2) - 2 &
          (((uVar1 & 0xff) * 0x1003f + (uVar1 >> 8 & 0xff)) * 0x1003f + (uVar1 >> 0x10 & 0xff)) *
          0x1003f + (uVar1 >> 0x18);
  puVar3 = *(uint **)(iVar4 + uVar5 * 4);
  puVar6 = *(uint **)(iVar4 + uVar5 * 4 + 4);
  *(undefined1 *)(param_1 + 1) = 0;
  for (; puVar3 != puVar6; puVar3 = (uint *)puVar3[2]) {
    if (*puVar3 == uVar1) {
      *param_1 = (int)puVar3;
      return;
    }
  }
  *param_1 = 0;
  puVar6 = (uint *)operator_new(0x10);
  uVar1 = *param_3;
  uVar5 = param_3[1];
  iVar8 = param_2[1];
  iVar4 = param_2[2];
  *puVar6 = uVar1;
  puVar6[1] = uVar5;
  iVar4 = iVar4 - iVar8 >> 2;
  uVar7 = iVar4 - 2U &
          (((uVar1 & 0xff) * 0x1003f + (uVar1 >> 8 & 0xff)) * 0x1003f + (uVar1 >> 0x10 & 0xff)) *
          0x1003f + (uVar1 >> 0x18);
  puVar3 = (uint *)(iVar8 + uVar7 * 4);
  uVar5 = puVar3[1];
  puVar6[2] = uVar5;
  uVar1 = uVar7;
  if (uVar5 == 0) {
    for (; uVar1 != 0; uVar1 = uVar1 - 1) {
      if (*(int *)(iVar8 + uVar1 * 4) != 0) goto LAB_00013ca4;
    }
    uVar1 = 0;
LAB_00013ca4:
    uVar1 = *(uint *)(iVar8 + uVar1 * 4);
    do {
      uVar2 = uVar1;
      if (uVar2 == 0) {
        puVar6[3] = 0;
        goto LAB_00013cbe;
      }
      uVar1 = *(uint *)(uVar2 + 8);
    } while (*(uint *)(uVar2 + 8) != 0);
    *(uint **)(uVar2 + 8) = puVar6;
    puVar6[3] = uVar2;
    uVar1 = *puVar3;
  }
  else {
    uVar1 = *(uint *)(uVar5 + 0xc);
    puVar6[3] = uVar1;
    *(uint **)(uVar5 + 0xc) = puVar6;
    if (uVar1 == 0) {
LAB_00013cbe:
      uVar1 = *puVar3;
    }
    else {
      *(uint **)(uVar1 + 8) = puVar6;
      uVar1 = *puVar3;
    }
  }
  for (; (uVar5 == uVar1 && (*puVar3 = (uint)puVar6, uVar7 != 0)); uVar7 = uVar7 - 1) {
    puVar3 = puVar3 + -1;
    uVar1 = *puVar3;
  }
  *param_2 = *param_2 + 1;
  FUN_00013cee(param_2,iVar4);
  *param_1 = (int)puVar6;
  *(undefined1 *)(param_1 + 1) = 1;
  return;
}


// ===== FUN_00013cee @ 00013cee =====

void FUN_00013cee(int *param_1,int param_2)

{
  undefined8 *puVar1;
  uint uVar2;
  uint uVar3;
  undefined8 *puVar4;
  undefined4 *puVar5;
  undefined8 *puVar6;
  undefined4 *puVar7;
  undefined8 *puVar8;
  int iVar10;
  uint *puVar11;
  uint *puVar12;
  uint *puVar13;
  uint uVar14;
  undefined8 *puVar15;
  int iVar16;
  int iVar17;
  undefined8 *puVar18;
  uint uVar19;
  undefined8 uVar20;
  undefined8 uVar21;
  undefined8 *puVar9;
  
  if (*param_1 + 1U <= (uint)(param_2 * 4)) {
    return;
  }
  puVar15 = (undefined8 *)param_1[1];
  iVar17 = param_1[2];
  iVar10 = iVar17 - (int)puVar15;
  puVar12 = *(uint **)puVar15;
  iVar16 = iVar10 * 2 + -7;
  param_1[2] = (int)puVar15;
  puVar1 = puVar15;
  if ((undefined4 *)((int)puVar15 + iVar16 * 4) <= (undefined4 *)param_1[3]) goto LAB_00013d9e;
  puVar1 = (undefined8 *)operator_new(iVar16 * 4);
  puVar18 = (undefined8 *)param_1[1];
  puVar6 = (undefined8 *)param_1[2];
  if (puVar18 != puVar6) {
    uVar2 = (int)puVar6 + (-4 - (int)puVar18);
    puVar4 = puVar1;
    puVar9 = puVar18;
    if ((0xb < uVar2) && (0xf < (uint)((int)puVar1 - (int)puVar18))) {
      uVar3 = (uVar2 >> 2) + 1;
      uVar19 = uVar3 & 0xfffffffc;
      puVar4 = puVar18;
      puVar9 = puVar1;
      uVar2 = uVar19;
      do {
        uVar20 = *puVar4;
        uVar21 = puVar4[1];
        puVar4 = puVar4 + 2;
        uVar2 = uVar2 - 4;
        *puVar9 = uVar20;
        puVar9[1] = uVar21;
        puVar9 = puVar9 + 2;
      } while (uVar2 != 0);
      puVar4 = (undefined8 *)((int)puVar1 + uVar19 * 4);
      puVar9 = (undefined8 *)((int)puVar18 + uVar19 * 4);
      if (uVar3 == uVar19) goto LAB_00013d8e;
    }
    do {
      puVar8 = (undefined8 *)((int)puVar9 + 4);
      *(undefined4 *)puVar4 = *(undefined4 *)puVar9;
      puVar4 = (undefined8 *)((int)puVar4 + 4);
      puVar9 = puVar8;
    } while (puVar8 != puVar6);
  }
LAB_00013d8e:
  operator_delete(puVar18);
  param_1[3] = (int)((int)puVar1 + iVar16 * 4);
  param_1[1] = (int)puVar1;
LAB_00013d9e:
  if (0 < iVar16) {
    puVar5 = (undefined4 *)((int)puVar1 + (int)puVar15 * -8 + iVar17 * 8 + -0x1c);
    puVar7 = (undefined4 *)((int)puVar1 + 4);
    if ((undefined4 *)((int)puVar1 + 4) < puVar5) {
      puVar7 = puVar5;
    }
    FUN_00015ac0(puVar1,(~(uint)puVar1 + (int)puVar7 & 0xfffffffc) + 4);
    puVar1 = (undefined8 *)param_1[1];
  }
  param_1[2] = (int)((int)puVar1 + iVar16 * 4);
  if (puVar12 != (uint *)0x0) {
    do {
      uVar2 = *puVar12;
      puVar13 = (uint *)puVar12[2];
      puVar12[2] = 0;
      puVar12[3] = 0;
      uVar3 = (((uVar2 & 0xff) * 0x1003f + (uVar2 >> 8 & 0xff)) * 0x1003f + (uVar2 >> 0x10 & 0xff))
              * 0x1003f + (uVar2 >> 0x18) & iVar10 * 2 - 9U;
      puVar11 = (uint *)((int)puVar1 + uVar3 * 4);
      uVar19 = puVar11[1];
      puVar12[2] = uVar19;
      uVar2 = uVar3;
      if (uVar19 == 0) {
        for (; uVar2 != 0; uVar2 = uVar2 - 1) {
          if (*(int *)((int)puVar1 + uVar2 * 4) != 0) goto LAB_00013e36;
        }
        uVar2 = 0;
LAB_00013e36:
        uVar2 = *(uint *)((int)puVar1 + uVar2 * 4);
        do {
          uVar14 = uVar2;
          if (uVar14 == 0) {
            puVar12[3] = 0;
            goto LAB_00013e4e;
          }
          uVar2 = *(uint *)(uVar14 + 8);
        } while (*(uint *)(uVar14 + 8) != 0);
        *(uint **)(uVar14 + 8) = puVar12;
        puVar12[3] = uVar14;
      }
      else {
        puVar12[3] = *(uint *)(uVar19 + 0xc);
        *(uint **)(uVar19 + 0xc) = puVar12;
        if (puVar12[3] != 0) {
          *(uint **)(puVar12[3] + 8) = puVar12;
        }
      }
LAB_00013e4e:
      uVar2 = *puVar11;
      for (; (uVar19 == uVar2 && (*puVar11 = (uint)puVar12, uVar3 != 0)); uVar3 = uVar3 - 1) {
        puVar11 = puVar11 + -1;
        uVar2 = *puVar11;
      }
      puVar12 = puVar13;
    } while (puVar13 != (uint *)0x0);
  }
  return;
}


// ===== FUN_00013e6c @ 00013e6c =====

void FUN_00013e6c(undefined4 param_1,undefined4 param_2)

{
  int iVar1;
  
  iVar1 = **(int **)(DAT_00013eac + 0x13e7c);
  __vsnprintf_chk(param_1,3,0,param_2,DAT_00013ea8 + 0x13e7a,&stack0x00000000,&stack0x00000000);
  if (**(int **)(DAT_00013eb0 + 0x13e98) != iVar1) {
                    /* WARNING: Subroutine does not return */
    __stack_chk_fail();
  }
  return;
}


// ===== FUN_00013eb4 @ 00013eb4 =====

void FUN_00013eb4(void)

{
  return;
}


// ===== FUN_00013ff0 @ 00013ff0 =====

undefined4 FUN_00013ff0(int param_1,undefined4 param_2,undefined4 param_3)

{
  int *piVar1;
  undefined4 uVar2;
  
  piVar1 = (int *)**(int **)(DAT_00014024 + 0x14000);
  if (piVar1 != (int *)0x0) {
    (**(code **)(*piVar1 + 8))(piVar1,param_1,param_2,param_3);
  }
  if (*(int *)(param_1 + 0x14) == 0) {
    uVar2 = FUN_00014144(param_2,param_3);
    *(undefined4 *)(param_1 + 0x14) = uVar2;
  }
  return 1;
}


// ===== FUN_00014028 @ 00014028 =====

void FUN_00014028(int param_1)

{
  undefined4 uVar1;
  undefined4 uVar2;
  undefined4 uVar3;
  
  uVar3 = *(undefined4 *)(*(int *)(param_1 + 4) + 0xc);
  uVar1 = FUN_0001139a(*(undefined4 *)(param_1 + 0x14));
  uVar2 = FUN_0001139e(*(undefined4 *)(param_1 + 0x14));
  (*(code *)PTR_DobbyCodePatch_000170e0)(uVar3,uVar1,uVar2);
  return;
}


// ===== FUN_0001404c @ 0001404c =====

void FUN_0001404c(int *param_1)

{
                    /* WARNING: Could not recover jumptable at 0x00014050. Too many branches */
                    /* WARNING: Treating indirect jump as call */
  (**(code **)(*param_1 + 8))();
  return;
}


// ===== FUN_00014052 @ 00014052 =====

undefined4 FUN_00014052(int param_1)

{
  return *(undefined4 *)(param_1 + 4);
}


// ===== FUN_00014144 @ 00014144 =====

/* WARNING: Restarted to delay deadcode elimination for space: stack */

void FUN_00014144(uint param_1,undefined4 param_2)

{
  int iVar1;
  int iVar2;
  int iVar3;
  undefined4 *puVar4;
  undefined4 *apuStack_70 [4];
  int *piStack_60;
  undefined4 uStack_58;
  void *pvStack_54;
  undefined4 uStack_50;
  undefined4 uStack_4c;
  int iStack_48;
  undefined4 uStack_44;
  int iStack_40;
  undefined4 uStack_3c;
  int *local_34;
  int local_30 [3];
  int iStack_24;
  int *local_20;
  int iStack_1c;
  undefined4 local_18;
  
  iVar3 = **(int **)(DAT_000141dc + 0x14150);
  if ((param_1 & 1) == 0) {
    FUN_00010ea8(local_30,param_1);
    local_18 = 0;
    local_20 = (int *)operator_new(0x10);
    local_30[0] = DAT_000141e4;
    iVar1 = DAT_000141e0;
    local_20[2] = 0;
    local_20[3] = 0;
    *local_20 = iVar1 + 0x1417e;
    local_20[1] = 0;
    local_30[0] = local_30[0] + 0x14184;
    local_34 = local_30;
    FUN_0001130c(&local_34,param_2);
    puVar4 = (undefined4 *)FUN_00010eea(local_30);
    (**(code **)*puVar4)();
    FUN_00010ec4(local_30);
    if (**(int **)(DAT_000141e8 + 0x141ae) == iVar3) {
      return;
    }
  }
  else if (**(int **)(DAT_000141ec + 0x141c4) == iVar3) {
    iStack_1c = **(int **)(DAT_00014130 + 0x1406a);
    FUN_00010ea8(apuStack_70,param_1 - 1);
    piStack_60 = (int *)operator_new(0x10);
    iVar1 = DAT_00014138;
    iVar3 = DAT_00014134;
    piStack_60[2] = 0;
    piStack_60[3] = 0;
    *piStack_60 = iVar1 + 0x14092;
    piStack_60[1] = 0;
    uStack_58 = 1;
    uStack_4c = 0;
    pvStack_54 = (void *)0x0;
    uStack_50 = 0;
    apuStack_70[0] = (undefined4 *)(iVar3 + 0x1408c);
    FUN_00010eea(apuStack_70);
    iVar1 = FUN_0001139e();
    iVar2 = (*(code *)*apuStack_70[0])(apuStack_70);
    if ((iVar2 + iVar1 & 3U) != 0) {
      FUN_000113a8(piStack_60,0xbf00);
    }
    iStack_48 = DAT_0001413c + 0x140dc;
    uStack_44 = 0xf;
    uStack_3c = 0;
    iStack_40 = iStack_48;
    iStack_24 = iStack_48;
    FUN_00013abe(apuStack_70,1,&iStack_24);
    FUN_000113ec(piStack_60,param_2);
    puVar4 = (undefined4 *)FUN_00010eea(apuStack_70);
    (**(code **)*puVar4)();
    apuStack_70[0] = (undefined4 *)(iVar3 + 0x1408c);
    operator_delete(pvStack_54);
    FUN_00010ec4(apuStack_70);
    if (**(int **)(DAT_00014140 + 0x1411e) == iStack_1c) {
      return;
    }
                    /* WARNING: Subroutine does not return */
    __stack_chk_fail(iStack_1c);
  }
                    /* WARNING: Subroutine does not return */
  __stack_chk_fail(iVar3);
}


// ===== FUN_000141f0 @ 000141f0 =====

undefined4 FUN_000141f0(void)

{
  return 0;
}


// ===== common_closure_bridge_handler @ 000141f4 =====

void common_closure_bridge_handler(undefined4 param_1,int param_2)

{
                    /* WARNING: Could not recover jumptable at 0x000141fc. Too many branches */
                    /* WARNING: Treating indirect jump as call */
  (**(code **)(param_2 + 8))(*(undefined4 *)(param_2 + 0xc),param_1);
  return;
}


// ===== FUN_00014204 @ 00014204 =====

void FUN_00014204(void)

{
  int *piVar1;
  undefined4 uVar2;
  int iVar3;
  int *piVar4;
  int local_3c [4];
  int *local_2c;
  undefined4 local_24;
  undefined4 local_20;
  undefined4 local_1c;
  int local_18;
  
  piVar4 = (int *)(DAT_00014560 + 0x1420e);
  local_18 = **(int **)(DAT_00014564 + 0x14216);
  if (*piVar4 == 0) {
    FUN_00010ea8(local_3c,0);
    local_24 = 0;
    local_2c = (int *)operator_new(0x10);
    local_3c[0] = DAT_0001456c;
    iVar3 = DAT_00014568;
    local_2c[2] = 0;
    local_2c[3] = 0;
    *local_2c = iVar3 + 0x14242;
    local_2c[1] = 0;
    local_3c[0] = local_3c[0] + 0x1424a;
    local_1c = 0xe24dd038;
    FUN_0001138c(local_2c,&local_1c,4);
    local_1c = 0xe58de034;
    FUN_0001138c(local_2c,&local_1c,4);
    local_1c = 0xe58dc030;
    FUN_0001138c(local_2c,&local_1c,4);
    local_1c = 0xe58db02c;
    FUN_0001138c(local_2c,&local_1c,4);
    local_1c = 0xe58da028;
    FUN_0001138c(local_2c,&local_1c,4);
    local_1c = 0xe58d9024;
    FUN_0001138c(local_2c,&local_1c,4);
    local_1c = 0xe58d8020;
    FUN_0001138c(local_2c,&local_1c,4);
    local_1c = 0xe58d701c;
    FUN_0001138c(local_2c,&local_1c,4);
    local_1c = 0xe58d6018;
    FUN_0001138c(local_2c,&local_1c,4);
    local_1c = 0xe58d5014;
    FUN_0001138c(local_2c,&local_1c,4);
    local_1c = 0xe58d4010;
    FUN_0001138c(local_2c,&local_1c,4);
    local_1c = 0xe58d300c;
    FUN_0001138c(local_2c,&local_1c,4);
    local_1c = 0xe58d2008;
    FUN_0001138c(local_2c,&local_1c,4);
    local_1c = 0xe58d1004;
    FUN_0001138c(local_2c,&local_1c,4);
    local_1c = 0xe58d0000;
    FUN_0001138c(local_2c,&local_1c,4);
    local_1c = 0xe28d0038;
    FUN_0001138c(local_2c,&local_1c,4);
    local_1c = 0xe24dd008;
    FUN_0001138c(local_2c,&local_1c,4);
    local_1c = 0xe58d0004;
    FUN_0001138c(local_2c,&local_1c,4);
    local_1c = 0xe24dd008;
    FUN_0001138c(local_2c,&local_1c,4);
    local_1c = 0xe1a0000d;
    FUN_0001138c(local_2c,&local_1c,4);
    local_1c = 0xe1a0100c;
    FUN_0001138c(local_2c,&local_1c,4);
    local_20 = *(undefined4 *)(DAT_00014570 + 0x143de);
    local_1c = 0xeb000000;
    FUN_0001138c(local_2c,&local_1c,4);
    local_1c = 0xea000001;
    FUN_0001138c(local_2c,&local_1c,4);
    local_1c = 0xe51ff004;
    FUN_0001138c(local_2c,&local_1c,4);
    piVar1 = local_2c;
    uVar2 = FUN_00010ea4(&local_20);
    FUN_000113ec(piVar1,uVar2);
    local_1c = 0xe28dd008;
    FUN_0001138c(local_2c,&local_1c,4);
    local_1c = 0xe28dd008;
    FUN_0001138c(local_2c,&local_1c,4);
    local_1c = 0xe49d0004;
    FUN_0001138c(local_2c,&local_1c,4);
    local_1c = 0xe49d1004;
    FUN_0001138c(local_2c,&local_1c,4);
    local_1c = 0xe49d2004;
    FUN_0001138c(local_2c,&local_1c,4);
    local_1c = 0xe49d3004;
    FUN_0001138c(local_2c,&local_1c,4);
    local_1c = 0xe49d4004;
    FUN_0001138c(local_2c,&local_1c,4);
    local_1c = 0xe49d5004;
    FUN_0001138c(local_2c,&local_1c,4);
    local_1c = 0xe49d6004;
    FUN_0001138c(local_2c,&local_1c,4);
    local_1c = 0xe49d7004;
    FUN_0001138c(local_2c,&local_1c,4);
    local_1c = 0xe49d8004;
    FUN_0001138c(local_2c,&local_1c,4);
    local_1c = 0xe49d9004;
    FUN_0001138c(local_2c,&local_1c,4);
    local_1c = 0xe49da004;
    FUN_0001138c(local_2c,&local_1c,4);
    local_1c = 0xe49db004;
    FUN_0001138c(local_2c,&local_1c,4);
    local_1c = 0xe49dc004;
    FUN_0001138c(local_2c,&local_1c,4);
    local_1c = 0xe49de004;
    FUN_0001138c(local_2c,&local_1c,4);
    local_1c = 0xe1a0f00c;
    FUN_0001138c(local_2c,&local_1c,4);
    iVar3 = FUN_00011780(local_3c);
    *piVar4 = *(int *)(iVar3 + 0xc);
    FUN_00010ec4(local_3c);
  }
  if (**(int **)(DAT_00014574 + 0x1454e) != local_18) {
                    /* WARNING: Subroutine does not return */
    __stack_chk_fail(local_18);
  }
  return;
}


// ===== FUN_00014578 @ 00014578 =====

void FUN_00014578(undefined4 param_1,undefined4 param_2)

{
  undefined4 *puVar1;
  void *pvVar2;
  undefined4 uVar3;
  undefined4 uVar4;
  int iVar5;
  int local_6c [3];
  undefined4 local_60;
  undefined4 local_5c;
  void *local_58;
  void *local_54;
  int iStack_50;
  undefined4 local_4c;
  void *local_48;
  void *local_44;
  int iStack_40;
  int local_3c [4];
  int *local_2c;
  undefined4 local_24;
  int local_20;
  
  local_20 = **(int **)(DAT_00014688 + 0x14588);
  puVar1 = (undefined4 *)operator_new(0x10);
  FUN_00010ea8(local_3c,0);
  local_24 = 0;
  local_2c = (int *)operator_new(0x10);
  local_3c[0] = DAT_00014690;
  iVar5 = DAT_0001468c;
  local_2c[2] = 0;
  local_2c[3] = 0;
  *local_2c = iVar5 + 0x145b8;
  local_2c[1] = 0;
  local_3c[0] = local_3c[0] + 0x145be;
  pvVar2 = operator_new(0x30);
  operator_delete((void *)0x0);
  iStack_40 = (int)pvVar2 + 0x30;
  local_4c = 0;
  local_48 = pvVar2;
  local_44 = pvVar2;
  pvVar2 = operator_new(0x30);
  operator_delete((void *)0x0);
  iStack_50 = (int)pvVar2 + 0x30;
  local_5c = 0;
  local_60 = 0xc;
  iVar5 = DAT_00014694 + 0x14608;
  local_6c[2] = iVar5;
  local_58 = pvVar2;
  local_54 = pvVar2;
  FUN_000131b8(local_3c,local_6c + 2,&local_4c);
  local_6c[1] = 0xf;
  local_6c[0] = iVar5;
  FUN_000131b8(local_3c,local_6c,&local_5c);
  FUN_00010eee(local_3c,&local_4c);
  FUN_00011304(local_3c,puVar1);
  FUN_00010eee(local_3c,&local_5c);
  uVar3 = FUN_00014204();
  FUN_00011304(local_3c,uVar3);
  pvVar2 = (void *)FUN_00011780(local_3c);
  uVar3 = *(undefined4 *)((int)pvVar2 + 8);
  uVar4 = *(undefined4 *)((int)pvVar2 + 0xc);
  puVar1[2] = param_2;
  puVar1[3] = param_1;
  *puVar1 = uVar4;
  puVar1[1] = uVar3;
  operator_delete(pvVar2);
  operator_delete(local_58);
  operator_delete(local_48);
  FUN_00010ec4(local_3c);
  if (**(int **)(DAT_00014698 + 0x14676) != local_20) {
                    /* WARNING: Subroutine does not return */
    __stack_chk_fail(local_20);
  }
  return;
}


// ===== DobbyInstrument @ 0001469c =====

undefined4 DobbyInstrument(uint param_1,int param_2)

{
  int iVar1;
  undefined4 uVar2;
  void *pvVar3;
  int *piVar4;
  int *piVar5;
  code *pcVar6;
  
  if (param_1 == 0) {
    return 0xffffffff;
  }
  iVar1 = FUN_00015450();
  uVar2 = FUN_00015450();
  iVar1 = FUN_00015490(-iVar1 & param_1,uVar2,4);
  if (iVar1 != 0) {
    uVar2 = FUN_00014bf8();
    iVar1 = FUN_00014c1c(uVar2,param_1);
    if (iVar1 == 0) {
      pvVar3 = operator_new(0x124);
      FUN_00014fa0(pvVar3,1,param_1);
      piVar4 = (int *)operator_new(0x28);
      piVar5 = (int *)(DAT_0001473c + 0x146fe);
      *(int **)((int)pvVar3 + 8) = piVar4;
      piVar4[7] = param_2;
      piVar4[8] = 0;
      iVar1 = *piVar5;
      piVar4[9] = 0;
      *piVar4 = iVar1 + 8;
      piVar4[1] = (int)pvVar3;
      pcVar6 = *(code **)(iVar1 + 0xc);
      piVar4[2] = 0;
      piVar4[3] = 0;
      piVar4[4] = 0;
      piVar4[5] = 0;
      piVar4[6] = 0;
      (*pcVar6)(piVar4);
      (**(code **)*piVar4)(piVar4);
      FUN_0001404c(piVar4);
      uVar2 = FUN_00014bf8();
      FUN_00014c38(uVar2,pvVar3);
      return 0;
    }
  }
  return 0xffffffff;
}


// ===== FUN_00014740 @ 00014740 =====

void FUN_00014740(int param_1)

{
  byte bVar1;
  uint uVar2;
  int iVar3;
  int *piVar4;
  int iVar5;
  undefined8 *puVar6;
  undefined4 *puVar7;
  void *__src;
  size_t __n;
  int iVar8;
  uint uVar9;
  undefined1 auStack_428 [1028];
  int local_24;
  
  puVar7 = (undefined4 *)
           FUN_00014578(*(undefined4 *)(param_1 + 4),*(undefined4 *)(DAT_00014770 + 0x1474c));
  *(undefined4 *)(param_1 + 0x18) = *puVar7;
  FUN_00013ff0(param_1,*(int *)(*(int *)(param_1 + 4) + 0xc) +
                       (uint)*(byte *)(*(int *)(param_1 + 4) + 0x120));
  local_24 = **(int **)(DAT_00013fe8 + 0x13ec8);
  iVar3 = FUN_0001139e(*(undefined4 *)(param_1 + 0x14));
  piVar4 = (int *)operator_new(0x10);
  iVar8 = *(int *)(param_1 + 4);
  iVar5 = *(int *)(iVar8 + 0xc);
  piVar4[3] = iVar5;
  *piVar4 = iVar5;
  piVar4[1] = iVar5 + iVar3;
  piVar4[2] = iVar3;
  *(int **)(param_1 + 8) = piVar4;
  puVar6 = (undefined8 *)operator_new(0x10);
  *puVar6 = 0;
  puVar6[1] = 0;
  bVar1 = *(byte *)(iVar8 + 0x120);
  *(undefined8 **)(param_1 + 0xc) = puVar6;
  FUN_000131b2((uint)bVar1 + *(int *)(iVar8 + 0xc),piVar4);
  if (*(int *)(*(int *)(param_1 + 0xc) + 8) != 0) {
    iVar3 = *(int *)(param_1 + 4);
    __n = *(size_t *)(*(int *)(param_1 + 8) + 8);
    __src = *(void **)(*(int *)(param_1 + 8) + 0xc);
    *(undefined4 *)(iVar3 + 0x14) = *(undefined4 *)(*(int *)(param_1 + 0xc) + 0xc);
    memcpy((void *)(iVar3 + 0x1c),__src,__n);
    uVar9 = *(uint *)(*(int *)(param_1 + 8) + 8);
    *(uint *)(*(int *)(param_1 + 4) + 0x11c) = uVar9;
    FUN_00015ac0(auStack_428,0x400);
    uVar2 = 0x400;
    if (uVar9 < 0x400) {
      uVar2 = uVar9;
    }
    while (uVar9 != 0) {
      iVar3 = __strlen_chk(auStack_428,0x400);
      FUN_00013e6c(auStack_428 + iVar3,0xffffffff);
      uVar9 = uVar2 - 1;
      uVar2 = uVar9;
    }
    uVar9 = *(uint *)(*(int *)(param_1 + 0xc) + 8);
    FUN_00015ac0(auStack_428,0x400);
    uVar2 = 0x400;
    if (uVar9 < 0x400) {
      uVar2 = uVar9;
    }
    while (uVar9 != 0) {
      iVar3 = __strlen_chk(auStack_428,0x400);
      FUN_00013e6c(auStack_428 + iVar3,0xffffffff);
      uVar9 = uVar2 - 1;
      uVar2 = uVar9;
    }
  }
  if (**(int **)(DAT_00013fec + 0x13fd2) == local_24) {
    return;
  }
                    /* WARNING: Subroutine does not return */
  __stack_chk_fail(local_24);
}


// ===== FUN_00014774 @ 00014774 =====

void FUN_00014774(int param_1,int param_2)

{
  code *pcVar1;
  
  pcVar1 = *(code **)(*(int *)(param_1 + 8) + 0x1c);
  if (pcVar1 != (code *)0x0) {
    (*pcVar1)(*(undefined4 *)(param_1 + 0xc),param_2);
  }
  *(undefined4 *)(param_2 + 0x40) = *(undefined4 *)(param_1 + 0x14);
  return;
}


// ===== DobbyHook @ 00014794 =====

undefined4 DobbyHook(uint param_1,int param_2,undefined4 *param_3)

{
  int iVar1;
  undefined4 uVar2;
  void *pvVar3;
  int *piVar4;
  code *pcVar5;
  
  if (param_1 == 0) {
    return 0xffffffff;
  }
  iVar1 = FUN_00015450();
  uVar2 = FUN_00015450();
  iVar1 = FUN_00015490(-iVar1 & param_1,uVar2,4);
  if (iVar1 != 0) {
    uVar2 = FUN_00014bf8();
    iVar1 = FUN_00014c1c(uVar2,param_1);
    if (iVar1 == 0) {
      pvVar3 = operator_new(0x124);
      FUN_00014fa0(pvVar3,0,param_1);
      piVar4 = (int *)operator_new(0x20);
      iVar1 = DAT_00014844;
      *(int **)((int)pvVar3 + 8) = piVar4;
      piVar4[7] = param_2;
      iVar1 = *(int *)(iVar1 + 0x14800);
      *piVar4 = iVar1 + 8;
      piVar4[1] = (int)pvVar3;
      pcVar5 = *(code **)(iVar1 + 0xc);
      piVar4[2] = 0;
      piVar4[3] = 0;
      piVar4[4] = 0;
      piVar4[5] = 0;
      piVar4[6] = 0;
      (*pcVar5)(piVar4);
      (**(code **)*piVar4)(piVar4);
      if (param_3 != (undefined4 *)0x0) {
        *param_3 = *(undefined4 *)((int)pvVar3 + 0x14);
      }
      FUN_0001404c(piVar4);
      uVar2 = FUN_00014bf8();
      FUN_00014c38(uVar2,pvVar3);
      return 0;
    }
  }
  return 0xffffffff;
}


// ===== FUN_00014848 @ 00014848 =====

void FUN_00014848(int param_1)

{
  byte bVar1;
  uint uVar2;
  int iVar3;
  int *piVar4;
  int iVar5;
  undefined8 *puVar6;
  void *__src;
  size_t __n;
  int iVar7;
  uint uVar8;
  undefined1 auStack_428 [1028];
  int iStack_24;
  
  *(undefined4 *)(param_1 + 0x18) = *(undefined4 *)(param_1 + 0x1c);
  FUN_00013ff0(param_1,(uint)*(byte *)(*(int *)(param_1 + 4) + 0x120) +
                       *(int *)(*(int *)(param_1 + 4) + 0xc));
  iStack_24 = **(int **)(DAT_00013fe8 + 0x13ec8);
  iVar3 = FUN_0001139e(*(undefined4 *)(param_1 + 0x14));
  piVar4 = (int *)operator_new(0x10);
  iVar7 = *(int *)(param_1 + 4);
  iVar5 = *(int *)(iVar7 + 0xc);
  piVar4[3] = iVar5;
  *piVar4 = iVar5;
  piVar4[1] = iVar5 + iVar3;
  piVar4[2] = iVar3;
  *(int **)(param_1 + 8) = piVar4;
  puVar6 = (undefined8 *)operator_new(0x10);
  *puVar6 = 0;
  puVar6[1] = 0;
  bVar1 = *(byte *)(iVar7 + 0x120);
  *(undefined8 **)(param_1 + 0xc) = puVar6;
  FUN_000131b2((uint)bVar1 + *(int *)(iVar7 + 0xc),piVar4);
  if (*(int *)(*(int *)(param_1 + 0xc) + 8) != 0) {
    iVar3 = *(int *)(param_1 + 4);
    __n = *(size_t *)(*(int *)(param_1 + 8) + 8);
    __src = *(void **)(*(int *)(param_1 + 8) + 0xc);
    *(undefined4 *)(iVar3 + 0x14) = *(undefined4 *)(*(int *)(param_1 + 0xc) + 0xc);
    memcpy((void *)(iVar3 + 0x1c),__src,__n);
    uVar8 = *(uint *)(*(int *)(param_1 + 8) + 8);
    *(uint *)(*(int *)(param_1 + 4) + 0x11c) = uVar8;
    FUN_00015ac0(auStack_428,0x400);
    uVar2 = 0x400;
    if (uVar8 < 0x400) {
      uVar2 = uVar8;
    }
    while (uVar8 != 0) {
      iVar3 = __strlen_chk(auStack_428,0x400);
      FUN_00013e6c(auStack_428 + iVar3,0xffffffff);
      uVar8 = uVar2 - 1;
      uVar2 = uVar8;
    }
    uVar8 = *(uint *)(*(int *)(param_1 + 0xc) + 8);
    FUN_00015ac0(auStack_428,0x400);
    uVar2 = 0x400;
    if (uVar8 < 0x400) {
      uVar2 = uVar8;
    }
    while (uVar8 != 0) {
      iVar3 = __strlen_chk(auStack_428,0x400);
      FUN_00013e6c(auStack_428 + iVar3,0xffffffff);
      uVar8 = uVar2 - 1;
      uVar2 = uVar8;
    }
  }
  if (**(int **)(DAT_00013fec + 0x13fd2) == iStack_24) {
    return;
  }
                    /* WARNING: Subroutine does not return */
  __stack_chk_fail(iStack_24);
}


// ===== FUN_0001486a @ 0001486a =====

undefined4 * FUN_0001486a(undefined4 *param_1)

{
  operator_delete((void *)*param_1);
  return param_1;
}


// ===== FUN_00014878 @ 00014878 =====

void FUN_00014878(undefined4 param_1,undefined4 param_2)

{
  undefined4 local_10;
  int local_c;
  
  local_c = **(int **)(DAT_000148ac + 0x14886);
  local_10 = param_2;
  FUN_000148b4(DAT_000148a8 + 0x14884,&local_10);
  if (**(int **)(DAT_000148b0 + 0x1489a) != local_c) {
                    /* WARNING: Subroutine does not return */
    __stack_chk_fail();
  }
  return;
}


// ===== FUN_000148b4 @ 000148b4 =====

void FUN_000148b4(undefined4 *param_1,undefined8 *param_2,undefined4 param_3,undefined8 *param_4)

{
  undefined8 *puVar1;
  undefined8 *puVar2;
  undefined8 *puVar3;
  undefined4 *puVar4;
  undefined8 *puVar5;
  int iVar6;
  undefined8 *puVar7;
  uint uVar8;
  undefined4 *puVar9;
  undefined4 *puVar10;
  undefined8 *puVar11;
  undefined8 *puVar12;
  uint uVar13;
  int iVar14;
  undefined8 *puVar15;
  uint uVar16;
  uint uVar17;
  bool bVar18;
  bool bVar19;
  undefined8 uVar20;
  undefined8 uVar21;
  
  puVar15 = (undefined8 *)param_1[2];
  if (puVar15 != (undefined8 *)param_1[1]) {
    *(undefined4 *)param_1[1] = *(undefined4 *)param_2;
    param_1[1] = param_1[1] + 4;
    return;
  }
  puVar11 = (undefined8 *)*param_1;
  puVar7 = (undefined8 *)((int)param_2 + 4);
  if ((param_2 < puVar11) || (puVar15 < puVar7)) {
    iVar6 = (int)puVar15 - (int)puVar11;
    iVar14 = (iVar6 >> 2) + 1;
    param_4 = puVar11;
    puVar1 = puVar15;
    if ((puVar15 < (undefined8 *)((int)puVar11 + iVar14 * 4)) &&
       (uVar13 = (uint)(iVar14 * 3) >> 1, puVar15 < (undefined8 *)((int)puVar11 + uVar13 * 4))) {
      param_4 = (undefined8 *)operator_new(uVar13 << 2);
      puVar2 = (undefined8 *)*param_1;
      puVar1 = (undefined8 *)param_1[1];
      if (puVar2 != puVar1) {
        uVar8 = (int)puVar1 + (-4 - (int)puVar2);
        puVar12 = param_4;
        puVar3 = puVar2;
        if ((0xb < uVar8) && (0xf < (uint)((int)param_4 - (int)puVar2))) {
          uVar16 = (uVar8 >> 2) + 1;
          uVar17 = uVar16 & 0xfffffffc;
          puVar12 = puVar2;
          uVar8 = uVar17;
          puVar3 = param_4;
          do {
            uVar20 = *puVar12;
            uVar21 = puVar12[1];
            puVar12 = puVar12 + 2;
            uVar8 = uVar8 - 4;
            *puVar3 = uVar20;
            puVar3[1] = uVar21;
            puVar3 = puVar3 + 2;
          } while (uVar8 != 0);
          puVar12 = (undefined8 *)((int)param_4 + uVar17 * 4);
          puVar3 = (undefined8 *)((int)puVar2 + uVar17 * 4);
          if (uVar16 == uVar17) goto LAB_00014a78;
        }
        do {
          puVar5 = (undefined8 *)((int)puVar3 + 4);
          *(undefined4 *)puVar12 = *(undefined4 *)puVar3;
          puVar12 = (undefined8 *)((int)puVar12 + 4);
          puVar3 = puVar5;
        } while (puVar5 != puVar1);
      }
LAB_00014a78:
      operator_delete(puVar2);
      puVar1 = (undefined8 *)((int)param_4 + iVar6);
      param_1[2] = (undefined4 *)((int)param_4 + uVar13 * 4);
      *param_1 = param_4;
      param_1[1] = puVar1;
    }
    puVar2 = (undefined8 *)((int)param_4 + iVar6);
    if (puVar2 != puVar1) {
      puVar12 = (undefined8 *)((int)puVar1 + 4);
      uVar13 = (((int)puVar1 + (int)puVar11) - ((int)param_4 + (int)puVar15)) - 4;
      if (uVar13 < 0xdc) {
LAB_00014aca:
        do {
          puVar1 = (undefined8 *)((int)puVar1 - 4);
          *(undefined4 *)((int)puVar12 + -4) = *(undefined4 *)puVar1;
          puVar12 = (undefined8 *)((int)puVar12 + -4);
        } while (puVar1 != puVar2);
      }
      else {
        puVar15 = (undefined8 *)((int)puVar1 - (uVar13 & 0xfffffffc));
        bVar19 = puVar1 <= puVar15;
        bVar18 = puVar15 == puVar1;
        if (!bVar19 || bVar18) {
          puVar4 = (undefined4 *)((int)puVar1 + -4);
          puVar10 = (undefined4 *)((int)puVar4 - (uVar13 & 0xfffffffc));
          bVar19 = puVar4 <= puVar10;
          bVar18 = puVar10 == puVar4;
        }
        if (bVar19 && !bVar18) goto LAB_00014aca;
        uVar8 = (uVar13 >> 2) + 1;
        uVar16 = uVar8 & 0xfffffffc;
        uVar13 = uVar16;
        puVar11 = puVar1;
        puVar15 = puVar12;
        do {
          uVar20 = puVar11[-1];
          uVar13 = uVar13 - 4;
          puVar15[-2] = puVar11[-2];
          puVar15[-1] = uVar20;
          puVar11 = puVar11 + -2;
          puVar15 = puVar15 + -2;
        } while (uVar13 != 0);
        puVar1 = (undefined8 *)((int)puVar1 + uVar16 * -4);
        puVar12 = (undefined8 *)((int)puVar12 + uVar16 * -4);
        if (uVar8 != uVar16) goto LAB_00014aca;
      }
      param_4 = (undefined8 *)*param_1;
    }
    param_4 = (undefined8 *)((int)param_4 + iVar14 * 4);
    param_1[1] = param_4;
    goto LAB_00014ade;
  }
  iVar14 = (int)puVar15 - (int)puVar11;
  iVar6 = (iVar14 >> 2) + 1;
  puVar7 = puVar15;
  puVar1 = puVar11;
  if ((puVar15 < (undefined8 *)((int)puVar11 + iVar6 * 4)) &&
     (uVar13 = (uint)(iVar6 * 3) >> 1, puVar15 < (undefined8 *)((int)puVar11 + uVar13 * 4))) {
    puVar1 = (undefined8 *)operator_new(uVar13 << 2);
    puVar7 = (undefined8 *)*param_1;
    puVar2 = (undefined8 *)param_1[1];
    if (puVar7 != puVar2) {
      uVar8 = (int)puVar2 + (-4 - (int)puVar7);
      puVar12 = puVar1;
      puVar3 = puVar7;
      if ((0xb < uVar8) && (0xf < (uint)((int)puVar1 - (int)puVar7))) {
        uVar16 = (uVar8 >> 2) + 1;
        uVar17 = uVar16 & 0xfffffffc;
        param_4 = (undefined8 *)((int)puVar7 + uVar17 * 4);
        uVar8 = uVar17;
        do {
          uVar20 = *puVar3;
          uVar21 = puVar3[1];
          puVar3 = puVar3 + 2;
          uVar8 = uVar8 - 4;
          *puVar12 = uVar20;
          puVar12[1] = uVar21;
          puVar12 = puVar12 + 2;
        } while (uVar8 != 0);
        puVar12 = (undefined8 *)((int)puVar1 + uVar17 * 4);
        puVar3 = param_4;
        if (uVar16 == uVar17) goto LAB_00014972;
      }
      do {
        param_4 = (undefined8 *)((int)puVar3 + 4);
        *(undefined4 *)puVar12 = *(undefined4 *)puVar3;
        puVar12 = (undefined8 *)((int)puVar12 + 4);
        puVar3 = param_4;
      } while (param_4 != puVar2);
    }
LAB_00014972:
    operator_delete(puVar7);
    puVar7 = (undefined8 *)((int)puVar1 + iVar14);
    param_1[2] = (undefined4 *)((int)puVar1 + uVar13 * 4);
    *param_1 = puVar1;
    param_1[1] = puVar7;
  }
  puVar2 = (undefined8 *)((int)puVar1 + iVar14);
  if (puVar2 != puVar7) {
    puVar10 = (undefined4 *)((int)puVar7 + 4);
    uVar13 = (((int)puVar7 + (int)puVar11) - ((int)puVar1 + (int)puVar15)) - 4;
    if (uVar13 < 0xdc) {
LAB_000149c2:
      do {
        puVar10 = puVar10 + -1;
        param_4 = (undefined8 *)((int)puVar7 - 4);
        *puVar10 = *(undefined4 *)param_4;
        puVar7 = param_4;
      } while (param_4 != puVar2);
    }
    else {
      puVar15 = (undefined8 *)((int)puVar7 - (uVar13 & 0xfffffffc));
      bVar19 = puVar7 <= puVar15;
      bVar18 = puVar15 == puVar7;
      if (!bVar19 || bVar18) {
        puVar9 = (undefined4 *)((int)puVar7 + -4);
        puVar4 = (undefined4 *)((int)puVar9 - (uVar13 & 0xfffffffc));
        bVar19 = puVar9 <= puVar4;
        bVar18 = puVar4 == puVar9;
      }
      if (bVar19 && !bVar18) goto LAB_000149c2;
      uVar8 = (uVar13 >> 2) + 1;
      uVar16 = uVar8 & 0xfffffffc;
      puVar10 = puVar10 + -uVar16;
      param_4 = (undefined8 *)((int)puVar7 + uVar16 * -4);
      puVar15 = (undefined8 *)((int)puVar7 + -0xc);
      uVar13 = uVar16;
      do {
        uVar20 = puVar7[-1];
        uVar13 = uVar13 - 4;
        *puVar15 = puVar7[-2];
        puVar15[1] = uVar20;
        puVar15 = puVar15 + -2;
        puVar7 = puVar7 + -2;
      } while (uVar13 != 0);
      puVar7 = param_4;
      if (uVar8 != uVar16) goto LAB_000149c2;
    }
    puVar1 = (undefined8 *)*param_1;
  }
  param_1[1] = (undefined4 *)((int)puVar1 + iVar6 * 4);
  param_2 = (undefined8 *)((int)puVar1 + ((int)param_2 - (int)puVar11));
  puVar7 = (undefined8 *)((int)param_2 + 4);
LAB_00014ade:
  uVar13 = (int)puVar7 + (-4 - (int)param_2);
  if (0xb < uVar13) {
    param_4 = (undefined8 *)((int)puVar2 - (int)param_2);
  }
  if (0xb < uVar13 && (undefined8 *)0xf < param_4) {
    uVar16 = (uVar13 >> 2) + 1;
    uVar8 = uVar16 & 0xfffffffc;
    puVar11 = (undefined8 *)((int)param_2 + uVar8 * 4);
    puVar15 = (undefined8 *)((int)puVar2 + uVar8 * 4);
    uVar13 = uVar8;
    do {
      uVar20 = *param_2;
      uVar21 = param_2[1];
      param_2 = param_2 + 2;
      uVar13 = uVar13 - 4;
      *puVar2 = uVar20;
      puVar2[1] = uVar21;
      puVar2 = puVar2 + 2;
    } while (uVar13 != 0);
    puVar2 = puVar15;
    param_2 = puVar11;
    if (uVar16 == uVar8) {
      return;
    }
  }
  do {
    puVar15 = (undefined8 *)((int)param_2 + 4);
    *(undefined4 *)puVar2 = *(undefined4 *)param_2;
    puVar2 = (undefined8 *)((int)puVar2 + 4);
    param_2 = puVar15;
  } while (puVar15 != puVar7);
  return;
}


// ===== _INIT_0 @ 00014b90 =====

void _INIT_0(void)

{
  int iVar1;
  int iVar2;
  undefined4 *puVar3;
  int iVar4;
  
  iVar1 = DAT_00014ba8;
  puVar3 = (undefined4 *)(DAT_00014ba8 + 0x14b9c);
  iVar2 = DAT_00014bac + 0x14b9e;
  iVar4 = DAT_00014bb0 + 0x14ba0;
  *puVar3 = 0;
  *(undefined4 *)(iVar1 + 0x14ba0) = 0;
  *(undefined4 *)(iVar1 + 0x14ba4) = 0;
  (*(code *)PTR___cxa_atexit_000170cc)(iVar2,puVar3,iVar4);
  return;
}


// ===== DobbyGetVersion @ 00014bb4 =====

undefined * DobbyGetVersion(void)

{
  return &UNK_00014bba + DAT_00014bbc;
}


// ===== DobbyDestroy @ 00014bc0 =====

undefined4 DobbyDestroy(uint param_1)

{
  undefined4 uVar1;
  int iVar2;
  
  if ((param_1 & 1) != 0) {
    param_1 = param_1 - 1;
  }
  uVar1 = FUN_00014bf8();
  iVar2 = FUN_00014c1c(uVar1,param_1);
  if (iVar2 != 0) {
    DobbyCodePatch(param_1,iVar2 + 0x1c,*(undefined4 *)(iVar2 + 0x11c));
    uVar1 = FUN_00014bf8();
    FUN_00014f48(uVar1,param_1);
    return 0;
  }
  return 0xffffffff;
}


// ===== FUN_00014bf8 @ 00014bf8 =====

void FUN_00014bf8(void)

{
  undefined4 *puVar1;
  int *piVar2;
  
  piVar2 = (int *)(DAT_00014c18 + 0x14c00);
  if (*piVar2 != 0) {
    return;
  }
  puVar1 = (undefined4 *)operator_new(0xc);
  *piVar2 = (int)puVar1;
  *puVar1 = 0;
  puVar1[1] = 0;
  puVar1[2] = 0;
  return;
}


// ===== FUN_00014c1c @ 00014c1c =====

int FUN_00014c1c(undefined4 *param_1,int param_2)

{
  int *piVar1;
  
  piVar1 = (int *)*param_1;
  while( true ) {
    if (piVar1 == (int *)param_1[1]) {
      return 0;
    }
    if (*(int *)(*piVar1 + 0xc) == param_2) break;
    piVar1 = piVar1 + 1;
  }
  return *piVar1;
}


// ===== FUN_00014c38 @ 00014c38 =====

void FUN_00014c38(undefined4 param_1,undefined4 param_2)

{
  undefined4 local_10;
  int local_c;
  
  local_c = **(int **)(DAT_00014c64 + 0x14c42);
  local_10 = param_2;
  FUN_00014c6c(param_1,&local_10);
  if (**(int **)(DAT_00014c68 + 0x14c56) != local_c) {
                    /* WARNING: Subroutine does not return */
    __stack_chk_fail();
  }
  return;
}


// ===== FUN_00014c6c @ 00014c6c =====

void FUN_00014c6c(undefined4 *param_1,undefined8 *param_2,undefined4 param_3,undefined8 *param_4)

{
  undefined8 *puVar1;
  undefined8 *puVar2;
  undefined8 *puVar3;
  undefined4 *puVar4;
  undefined8 *puVar5;
  int iVar6;
  undefined8 *puVar7;
  uint uVar8;
  undefined4 *puVar9;
  undefined4 *puVar10;
  undefined8 *puVar11;
  undefined8 *puVar12;
  uint uVar13;
  int iVar14;
  undefined8 *puVar15;
  uint uVar16;
  uint uVar17;
  bool bVar18;
  bool bVar19;
  undefined8 uVar20;
  undefined8 uVar21;
  
  puVar15 = (undefined8 *)param_1[2];
  if (puVar15 != (undefined8 *)param_1[1]) {
    *(undefined4 *)param_1[1] = *(undefined4 *)param_2;
    param_1[1] = param_1[1] + 4;
    return;
  }
  puVar11 = (undefined8 *)*param_1;
  puVar7 = (undefined8 *)((int)param_2 + 4);
  if ((param_2 < puVar11) || (puVar15 < puVar7)) {
    iVar6 = (int)puVar15 - (int)puVar11;
    iVar14 = (iVar6 >> 2) + 1;
    param_4 = puVar11;
    puVar1 = puVar15;
    if ((puVar15 < (undefined8 *)((int)puVar11 + iVar14 * 4)) &&
       (uVar13 = (uint)(iVar14 * 3) >> 1, puVar15 < (undefined8 *)((int)puVar11 + uVar13 * 4))) {
      param_4 = (undefined8 *)operator_new(uVar13 << 2);
      puVar2 = (undefined8 *)*param_1;
      puVar1 = (undefined8 *)param_1[1];
      if (puVar2 != puVar1) {
        uVar8 = (int)puVar1 + (-4 - (int)puVar2);
        puVar12 = param_4;
        puVar3 = puVar2;
        if ((0xb < uVar8) && (0xf < (uint)((int)param_4 - (int)puVar2))) {
          uVar16 = (uVar8 >> 2) + 1;
          uVar17 = uVar16 & 0xfffffffc;
          puVar12 = puVar2;
          uVar8 = uVar17;
          puVar3 = param_4;
          do {
            uVar20 = *puVar12;
            uVar21 = puVar12[1];
            puVar12 = puVar12 + 2;
            uVar8 = uVar8 - 4;
            *puVar3 = uVar20;
            puVar3[1] = uVar21;
            puVar3 = puVar3 + 2;
          } while (uVar8 != 0);
          puVar12 = (undefined8 *)((int)param_4 + uVar17 * 4);
          puVar3 = (undefined8 *)((int)puVar2 + uVar17 * 4);
          if (uVar16 == uVar17) goto LAB_00014e30;
        }
        do {
          puVar5 = (undefined8 *)((int)puVar3 + 4);
          *(undefined4 *)puVar12 = *(undefined4 *)puVar3;
          puVar12 = (undefined8 *)((int)puVar12 + 4);
          puVar3 = puVar5;
        } while (puVar5 != puVar1);
      }
LAB_00014e30:
      operator_delete(puVar2);
      puVar1 = (undefined8 *)((int)param_4 + iVar6);
      param_1[2] = (undefined4 *)((int)param_4 + uVar13 * 4);
      *param_1 = param_4;
      param_1[1] = puVar1;
    }
    puVar2 = (undefined8 *)((int)param_4 + iVar6);
    if (puVar2 != puVar1) {
      puVar12 = (undefined8 *)((int)puVar1 + 4);
      uVar13 = (((int)puVar1 + (int)puVar11) - ((int)param_4 + (int)puVar15)) - 4;
      if (uVar13 < 0xdc) {
LAB_00014e82:
        do {
          puVar1 = (undefined8 *)((int)puVar1 - 4);
          *(undefined4 *)((int)puVar12 + -4) = *(undefined4 *)puVar1;
          puVar12 = (undefined8 *)((int)puVar12 + -4);
        } while (puVar1 != puVar2);
      }
      else {
        puVar15 = (undefined8 *)((int)puVar1 - (uVar13 & 0xfffffffc));
        bVar19 = puVar1 <= puVar15;
        bVar18 = puVar15 == puVar1;
        if (!bVar19 || bVar18) {
          puVar4 = (undefined4 *)((int)puVar1 + -4);
          puVar10 = (undefined4 *)((int)puVar4 - (uVar13 & 0xfffffffc));
          bVar19 = puVar4 <= puVar10;
          bVar18 = puVar10 == puVar4;
        }
        if (bVar19 && !bVar18) goto LAB_00014e82;
        uVar8 = (uVar13 >> 2) + 1;
        uVar16 = uVar8 & 0xfffffffc;
        uVar13 = uVar16;
        puVar11 = puVar1;
        puVar15 = puVar12;
        do {
          uVar20 = puVar11[-1];
          uVar13 = uVar13 - 4;
          puVar15[-2] = puVar11[-2];
          puVar15[-1] = uVar20;
          puVar11 = puVar11 + -2;
          puVar15 = puVar15 + -2;
        } while (uVar13 != 0);
        puVar1 = (undefined8 *)((int)puVar1 + uVar16 * -4);
        puVar12 = (undefined8 *)((int)puVar12 + uVar16 * -4);
        if (uVar8 != uVar16) goto LAB_00014e82;
      }
      param_4 = (undefined8 *)*param_1;
    }
    param_4 = (undefined8 *)((int)param_4 + iVar14 * 4);
    param_1[1] = param_4;
    goto LAB_00014e96;
  }
  iVar14 = (int)puVar15 - (int)puVar11;
  iVar6 = (iVar14 >> 2) + 1;
  puVar7 = puVar15;
  puVar1 = puVar11;
  if ((puVar15 < (undefined8 *)((int)puVar11 + iVar6 * 4)) &&
     (uVar13 = (uint)(iVar6 * 3) >> 1, puVar15 < (undefined8 *)((int)puVar11 + uVar13 * 4))) {
    puVar1 = (undefined8 *)operator_new(uVar13 << 2);
    puVar7 = (undefined8 *)*param_1;
    puVar2 = (undefined8 *)param_1[1];
    if (puVar7 != puVar2) {
      uVar8 = (int)puVar2 + (-4 - (int)puVar7);
      puVar12 = puVar1;
      puVar3 = puVar7;
      if ((0xb < uVar8) && (0xf < (uint)((int)puVar1 - (int)puVar7))) {
        uVar16 = (uVar8 >> 2) + 1;
        uVar17 = uVar16 & 0xfffffffc;
        param_4 = (undefined8 *)((int)puVar7 + uVar17 * 4);
        uVar8 = uVar17;
        do {
          uVar20 = *puVar3;
          uVar21 = puVar3[1];
          puVar3 = puVar3 + 2;
          uVar8 = uVar8 - 4;
          *puVar12 = uVar20;
          puVar12[1] = uVar21;
          puVar12 = puVar12 + 2;
        } while (uVar8 != 0);
        puVar12 = (undefined8 *)((int)puVar1 + uVar17 * 4);
        puVar3 = param_4;
        if (uVar16 == uVar17) goto LAB_00014d2a;
      }
      do {
        param_4 = (undefined8 *)((int)puVar3 + 4);
        *(undefined4 *)puVar12 = *(undefined4 *)puVar3;
        puVar12 = (undefined8 *)((int)puVar12 + 4);
        puVar3 = param_4;
      } while (param_4 != puVar2);
    }
LAB_00014d2a:
    operator_delete(puVar7);
    puVar7 = (undefined8 *)((int)puVar1 + iVar14);
    param_1[2] = (undefined4 *)((int)puVar1 + uVar13 * 4);
    *param_1 = puVar1;
    param_1[1] = puVar7;
  }
  puVar2 = (undefined8 *)((int)puVar1 + iVar14);
  if (puVar2 != puVar7) {
    puVar10 = (undefined4 *)((int)puVar7 + 4);
    uVar13 = (((int)puVar7 + (int)puVar11) - ((int)puVar1 + (int)puVar15)) - 4;
    if (uVar13 < 0xdc) {
LAB_00014d7a:
      do {
        puVar10 = puVar10 + -1;
        param_4 = (undefined8 *)((int)puVar7 - 4);
        *puVar10 = *(undefined4 *)param_4;
        puVar7 = param_4;
      } while (param_4 != puVar2);
    }
    else {
      puVar15 = (undefined8 *)((int)puVar7 - (uVar13 & 0xfffffffc));
      bVar19 = puVar7 <= puVar15;
      bVar18 = puVar15 == puVar7;
      if (!bVar19 || bVar18) {
        puVar9 = (undefined4 *)((int)puVar7 + -4);
        puVar4 = (undefined4 *)((int)puVar9 - (uVar13 & 0xfffffffc));
        bVar19 = puVar9 <= puVar4;
        bVar18 = puVar4 == puVar9;
      }
      if (bVar19 && !bVar18) goto LAB_00014d7a;
      uVar8 = (uVar13 >> 2) + 1;
      uVar16 = uVar8 & 0xfffffffc;
      puVar10 = puVar10 + -uVar16;
      param_4 = (undefined8 *)((int)puVar7 + uVar16 * -4);
      puVar15 = (undefined8 *)((int)puVar7 + -0xc);
      uVar13 = uVar16;
      do {
        uVar20 = puVar7[-1];
        uVar13 = uVar13 - 4;
        *puVar15 = puVar7[-2];
        puVar15[1] = uVar20;
        puVar15 = puVar15 + -2;
        puVar7 = puVar7 + -2;
      } while (uVar13 != 0);
      puVar7 = param_4;
      if (uVar8 != uVar16) goto LAB_00014d7a;
    }
    puVar1 = (undefined8 *)*param_1;
  }
  param_1[1] = (undefined4 *)((int)puVar1 + iVar6 * 4);
  param_2 = (undefined8 *)((int)puVar1 + ((int)param_2 - (int)puVar11));
  puVar7 = (undefined8 *)((int)param_2 + 4);
LAB_00014e96:
  uVar13 = (int)puVar7 + (-4 - (int)param_2);
  if (0xb < uVar13) {
    param_4 = (undefined8 *)((int)puVar2 - (int)param_2);
  }
  if (0xb < uVar13 && (undefined8 *)0xf < param_4) {
    uVar16 = (uVar13 >> 2) + 1;
    uVar8 = uVar16 & 0xfffffffc;
    puVar11 = (undefined8 *)((int)param_2 + uVar8 * 4);
    puVar15 = (undefined8 *)((int)puVar2 + uVar8 * 4);
    uVar13 = uVar8;
    do {
      uVar20 = *param_2;
      uVar21 = param_2[1];
      param_2 = param_2 + 2;
      uVar13 = uVar13 - 4;
      *puVar2 = uVar20;
      puVar2[1] = uVar21;
      puVar2 = puVar2 + 2;
    } while (uVar13 != 0);
    puVar2 = puVar15;
    param_2 = puVar11;
    if (uVar16 == uVar8) {
      return;
    }
  }
  do {
    puVar15 = (undefined8 *)((int)param_2 + 4);
    *(undefined4 *)puVar2 = *(undefined4 *)param_2;
    puVar2 = (undefined8 *)((int)puVar2 + 4);
    param_2 = puVar15;
  } while (puVar15 != puVar7);
  return;
}


// ===== FUN_00014f48 @ 00014f48 =====

void FUN_00014f48(int *param_1,int param_2)

{
  int *__dest;
  int *__src;
  uint uVar1;
  int *piVar2;
  
  __dest = (int *)*param_1;
  piVar2 = (int *)param_1[1];
  if (__dest == piVar2) {
    return;
  }
  uVar1 = (int)piVar2 - (int)__dest;
  do {
    __src = __dest + 1;
    if (*(int *)(*__dest + 0xc) == param_2) {
      if (__src != piVar2) {
        memmove(__dest,__src,(uVar1 & 0xfffffffc) - 4);
        piVar2 = (int *)param_1[1];
      }
      param_1[1] = (int)(piVar2 + -1);
      return;
    }
    uVar1 = uVar1 - 4;
    __dest = __src;
  } while (__src != piVar2);
  return;
}


// ===== FUN_00014f96 @ 00014f96 =====

int FUN_00014f96(int *param_1)

{
  return param_1[1] - *param_1 >> 2;
}


// ===== FUN_00014fa0 @ 00014fa0 =====

undefined4 * FUN_00014fa0(undefined4 *param_1,undefined4 param_2,uint param_3)

{
  undefined4 uVar1;
  
  param_1[1] = param_2;
  if ((param_3 & 1) != 0) {
    *(undefined1 *)(param_1 + 0x48) = 1;
    param_3 = param_3 - 1;
  }
  param_1[3] = param_3;
  FUN_00014bf8();
  uVar1 = FUN_00014f96();
  *param_1 = uVar1;
  return param_1;
}


// ===== FUN_00014fc2 @ 00014fc2 =====

undefined4 * FUN_00014fc2(undefined4 *param_1)

{
  operator_delete((void *)*param_1);
  return param_1;
}


// ===== FUN_00014fd0 @ 00014fd0 =====

/* WARNING: Type propagation algorithm not settling */

void FUN_00014fd0(void)

{
  char cVar1;
  undefined4 *puVar2;
  FILE *__stream;
  int iVar3;
  char *__format;
  void *__s2;
  size_t sVar4;
  char *__s;
  int *piVar5;
  char *__s_00;
  int local_c50 [2];
  undefined1 local_c46;
  undefined1 local_c45;
  undefined1 auStack_c44 [4];
  undefined1 auStack_c40 [4];
  int *local_c3c;
  undefined4 local_c38;
  undefined1 local_c34;
  char acStack_c30 [1024];
  int *local_830;
  undefined1 auStack_82c [2];
  char acStack_82a [2049];
  char local_29;
  int local_28;
  
  piVar5 = (int *)(DAT_00015178 + 0x14fde);
  local_28 = **(int **)(DAT_0001517c + 0x14fe4);
  if (*piVar5 == 0) {
    puVar2 = (undefined4 *)operator_new(0xc);
    *piVar5 = (int)puVar2;
    *puVar2 = 0;
    puVar2[1] = 0;
    puVar2[2] = 0;
  }
  __stream = fopen((char *)(DAT_00015180 + 0x15004),(char *)(DAT_00015184 + 0x15006));
  if (__stream != (FILE *)0x0) {
    iVar3 = feof(__stream);
    if (iVar3 == 0) {
      __s_00 = acStack_82a + 1;
      __format = (char *)(DAT_00015188 + 0x15054);
      __s2 = (void *)(DAT_0001518c + 0x1505e);
      do {
        fgets(__s_00,0x800,__stream);
        iVar3 = __strlen_chk(__s_00,0x801);
        if ((iVar3 == 0x800) && (local_29 != '\n')) {
          while (iVar3 = getc(__stream), iVar3 != 10) {
            if (iVar3 == -1) goto LAB_00015012;
          }
        }
        local_c34 = 0;
        local_c38 = 0;
        local_c45 = 0;
        local_c46 = 0;
        local_c50[0] = 0;
        local_c50[1] = 0;
        iVar3 = sscanf(__s_00,__format,&local_c3c,auStack_c40,&local_c38,auStack_c44,&local_c45,
                       &local_c46,local_c50 + 1,local_c50);
        if (iVar3 < 7) break;
        iVar3 = memcmp(&local_c38,__s2,5);
        if ((((iVar3 == 0) ||
             (iVar3 = memcmp(&local_c38,(void *)(DAT_00015190 + 0x150fe),5), iVar3 == 0)) &&
            (*local_c3c == 0x464c457f)) &&
           ((cVar1 = __s_00[local_c50[0]], cVar1 != '\0' && (cVar1 != '\n' && cVar1 != '[')))) {
          __s = __s_00 + local_c50[0];
          sVar4 = strlen(__s);
          if (__s[sVar4 - 1] == '\n') {
            sVar4 = strlen(__s);
            __s[sVar4 - 1] = '\0';
          }
          strncpy(acStack_c30,__s,0x3ff);
          iVar3 = *piVar5;
          local_830 = local_c3c;
          if (*(void **)(iVar3 + 8) == *(void **)(iVar3 + 4)) {
            FUN_00015244(iVar3,*(void **)(iVar3 + 8),acStack_c30,auStack_82c);
          }
          else {
            memcpy(*(void **)(iVar3 + 4),acStack_c30,0x404);
            *(int *)(iVar3 + 4) = *(int *)(iVar3 + 4) + 0x404;
          }
        }
        iVar3 = feof(__stream);
      } while (iVar3 == 0);
    }
LAB_00015012:
    fclose(__stream);
  }
  if (**(int **)(DAT_00015194 + 0x15024) != local_28) {
                    /* WARNING: Subroutine does not return */
    __stack_chk_fail(*piVar5);
  }
  return;
}


// ===== FUN_00015198 @ 00015198 =====

void FUN_00015198(char *param_1,char *param_2)

{
  void *pvVar1;
  void *pvVar2;
  int *piVar3;
  void *pvVar4;
  char *pcVar5;
  int iVar6;
  int iVar7;
  uint uVar8;
  void *local_28;
  void *pvStack_24;
  int local_20;
  int local_1c;
  
  local_1c = **(int **)(DAT_0001523c + 0x151a8);
  piVar3 = (int *)FUN_00014fd0();
  iVar6 = piVar3[1];
  local_20 = 0;
  local_28 = (void *)0x0;
  pvStack_24 = (void *)0x0;
  iVar7 = iVar6;
  if (iVar6 != *piVar3) {
    uVar8 = iVar6 - *piVar3;
    pvVar4 = operator_new(uVar8);
    operator_delete((void *)0x0);
    iVar6 = *piVar3;
    local_20 = (int)pvVar4 + uVar8;
    iVar7 = piVar3[1];
    pvStack_24 = pvVar4;
  }
  local_28 = pvStack_24;
  FUN_00015244(&local_28,pvStack_24,iVar6,iVar7);
  pvVar2 = pvStack_24;
  pvVar1 = local_28;
  for (pvVar4 = local_28; pvVar4 != pvVar2; pvVar4 = (void *)((int)pvVar4 + 0x404)) {
    memcpy(param_1,pvVar4,0x404);
    pcVar5 = strstr(param_1,param_2);
    if (pcVar5 != (char *)0x0) goto LAB_0001521e;
  }
  FUN_00015ac0(param_1,0x404);
LAB_0001521e:
  operator_delete(pvVar1);
  if (**(int **)(DAT_00015240 + 0x1522c) != local_1c) {
                    /* WARNING: Subroutine does not return */
    __stack_chk_fail();
  }
  return;
}


// ===== FUN_00015244 @ 00015244 =====

void FUN_00015244(undefined4 *param_1,void *param_2,void *param_3,void *param_4)

{
  uint uVar1;
  void *pvVar2;
  void *pvVar3;
  int iVar4;
  void *pvVar5;
  void *pvVar6;
  void *pvVar7;
  int iVar8;
  void *pvVar9;
  int iVar10;
  void *pvVar11;
  int iVar12;
  
  iVar12 = (int)param_4 - (int)param_3;
  iVar4 = (iVar12 >> 2) * -0xff00ff;
  pvVar9 = (void *)*param_1;
  pvVar5 = (void *)param_1[1];
  if ((param_3 < pvVar9) || (pvVar5 < param_4)) {
    iVar10 = (int)pvVar5 - (int)pvVar9;
    iVar8 = (int)param_2 - (int)pvVar9;
    iVar4 = (iVar10 >> 2) * -0xff00ff + iVar4;
    if (((void *)param_1[2] < (void *)((int)pvVar9 + iVar4 * 0x404)) &&
       (uVar1 = (uint)(iVar4 * 3) >> 1, (void *)param_1[2] < (void *)((int)pvVar9 + uVar1 * 0x404)))
    {
      pvVar9 = operator_new(uVar1 * 0x404);
      pvVar7 = (void *)param_1[1];
      pvVar2 = (void *)*param_1;
      pvVar6 = pvVar9;
      for (pvVar5 = pvVar2; pvVar5 != pvVar7; pvVar5 = (void *)((int)pvVar5 + 0x404)) {
        memcpy(pvVar6,pvVar5,0x404);
        pvVar6 = (void *)((int)pvVar6 + 0x404);
      }
      operator_delete(pvVar2);
      pvVar5 = (void *)((int)pvVar9 + iVar10);
      *param_1 = pvVar9;
      param_1[1] = pvVar5;
      param_1[2] = (void *)((int)pvVar9 + uVar1 * 0x404);
    }
    pvVar6 = (void *)(iVar8 + (int)pvVar9);
    if (pvVar6 != pvVar5) {
      pvVar9 = (void *)(iVar12 + (int)pvVar5);
      do {
        pvVar9 = (void *)((int)pvVar9 + -0x404);
        pvVar5 = (void *)((int)pvVar5 + -0x404);
        memcpy(pvVar9,pvVar5,0x404);
      } while (pvVar5 != pvVar6);
      pvVar9 = (void *)*param_1;
    }
    param_1[1] = (void *)((int)pvVar9 + iVar4 * 0x404);
  }
  else {
    iVar10 = iVar12;
    if (param_3 < param_2) {
      iVar10 = 0;
    }
    iVar4 = ((int)pvVar5 - (int)pvVar9 >> 2) * -0xff00ff + iVar4;
    pvVar2 = pvVar9;
    if (((void *)param_1[2] < (void *)((int)pvVar9 + iVar4 * 0x404)) &&
       (uVar1 = (uint)(iVar4 * 3) >> 1, (void *)param_1[2] < (void *)((int)pvVar9 + uVar1 * 0x404)))
    {
      pvVar2 = operator_new(uVar1 * 0x404);
      pvVar11 = (void *)param_1[1];
      pvVar3 = (void *)*param_1;
      pvVar7 = pvVar2;
      for (pvVar6 = pvVar3; pvVar6 != pvVar11; pvVar6 = (void *)((int)pvVar6 + 0x404)) {
        memcpy(pvVar7,pvVar6,0x404);
        pvVar7 = (void *)((int)pvVar7 + 0x404);
      }
      operator_delete(pvVar3);
      pvVar5 = (void *)((int)pvVar2 + ((int)pvVar5 - (int)pvVar9));
      *param_1 = pvVar2;
      param_1[1] = pvVar5;
      param_1[2] = (void *)((int)pvVar2 + uVar1 * 0x404);
    }
    pvVar6 = (void *)(((int)param_2 - (int)pvVar9) + (int)pvVar2);
    if (pvVar6 != pvVar5) {
      pvVar2 = (void *)(iVar12 + (int)pvVar5);
      do {
        pvVar2 = (void *)((int)pvVar2 + -0x404);
        pvVar5 = (void *)((int)pvVar5 + -0x404);
        memcpy(pvVar2,pvVar5,0x404);
      } while (pvVar5 != pvVar6);
      pvVar2 = (void *)*param_1;
    }
    param_1[1] = (void *)((int)pvVar2 + iVar4 * 0x404);
    param_3 = (void *)((int)pvVar2 + (int)param_3 + (iVar10 - (int)pvVar9));
    param_4 = (void *)((int)param_3 + iVar12);
  }
  for (; param_3 != param_4; param_3 = (void *)((int)param_3 + 0x404)) {
    memcpy(pvVar6,param_3,0x404);
    pvVar6 = (void *)((int)pvVar6 + 0x404);
  }
  return;
}


// ===== _INIT_1 @ 0001542c =====

void _INIT_1(void)

{
  int iVar1;
  int iVar2;
  undefined4 *puVar3;
  int iVar4;
  
  iVar1 = DAT_00015444;
  puVar3 = (undefined4 *)(DAT_00015444 + 0x15438);
  iVar2 = DAT_00015448 + 0x1543a;
  iVar4 = DAT_0001544c + 0x1543c;
  *puVar3 = 0;
  *(undefined4 *)(iVar1 + 0x1543c) = 0;
  *(undefined4 *)(iVar1 + 0x15440) = 0;
  (*(code *)PTR___cxa_atexit_000170cc)(iVar2,puVar3,iVar4);
  return;
}


// ===== FUN_00015450 @ 00015450 =====

void FUN_00015450(void)

{
  (*(code *)PTR_sysconf_00017114)(0x27);
  return;
}


// ===== FUN_00015458 @ 00015458 =====

void * FUN_00015458(size_t param_1,uint param_2)

{
  void *pvVar1;
  
  if (param_2 < 5) {
    pvVar1 = mmap((void *)0x0,param_1,*(int *)(DAT_0001548c + 0x15468 + param_2 * 4),0x22,-1,0);
    if (pvVar1 == (void *)0xffffffff) {
      pvVar1 = (void *)0x0;
    }
    return pvVar1;
  }
                    /* WARNING: Subroutine does not return */
  abort();
}


// ===== FUN_00015490 @ 00015490 =====

bool FUN_00015490(void *param_1,size_t param_2,uint param_3)

{
  int iVar1;
  
  if (param_3 < 5) {
    iVar1 = mprotect(param_1,param_2,*(int *)(DAT_000154b0 + 0x1549c + param_3 * 4));
    return iVar1 == 0;
  }
                    /* WARNING: Subroutine does not return */
  abort();
}


// ===== DobbyCodePatch @ 000154b4 =====

/* WARNING: Control flow encountered bad instruction data */

void DobbyCodePatch(int param_1,undefined4 param_2,uint param_3)

{
  uint unaff_r4;
  uint *unaff_r5;
  int unaff_r6;
  uint unaff_r7;
  uint unaff_r9;
  uint in_lr;
  bool in_NG;
  bool in_ZR;
  bool in_CY;
  undefined4 in_cr15;
  
  if (in_NG) {
    in_lr = (uint)*(byte *)(param_1 + ((uint)&stack0x00000000 >> 0x12));
  }
  if (in_CY) {
    unaff_r4 = unaff_r7 ^ unaff_r4 << 0xc;
  }
  if (in_NG) {
    unaff_r4 = (unaff_r9 & 0xffff) + (param_3 & 0x7fff8) * 0x2000;
  }
  coprocessor_load(0,in_cr15,in_lr);
  if (in_NG) {
    *unaff_r5 = unaff_r4;
  }
  if (in_ZR) {
    *(uint *)(unaff_r4 + unaff_r6 * -0x100000) = in_lr;
  }
                    /* WARNING: Bad instruction - Truncating control flow here */
  halt_baddata();
}


// ===== dobby_enable_near_branch_trampoline @ 00015534 =====

void dobby_enable_near_branch_trampoline(void)

{
  int *piVar1;
  int iVar2;
  
  piVar1 = (int *)operator_new(0x104);
  iVar2 = DAT_00015560 + 0x1554c;
  *piVar1 = DAT_0001555c + 0x15550;
  FUN_00014878(iVar2,piVar1);
  **(undefined4 **)(DAT_00015564 + 0x15558) = piVar1;
  return;
}


// ===== dobby_disable_near_branch_trampoline @ 00015568 =====

void dobby_disable_near_branch_trampoline(void)

{
  void *pvVar1;
  undefined4 *puVar2;
  
  puVar2 = *(undefined4 **)(DAT_00015580 + 0x15570);
  pvVar1 = (void *)*puVar2;
  if (pvVar1 != (void *)0x0) {
    operator_delete(pvVar1);
  }
  *puVar2 = 0;
  return;
}


// ===== FUN_00015584 @ 00015584 =====

int FUN_00015584(undefined4 param_1,int param_2,undefined4 param_3,undefined4 param_4)

{
  int iVar1;
  
  iVar1 = FUN_000141f0(param_2,param_3,param_4);
  if (iVar1 != 0) {
    *(int *)(param_2 + 0x14) = iVar1;
    iVar1 = 1;
  }
  return iVar1;
}


// ===== FUN_000155a0 @ 000155a0 =====

undefined4 FUN_000155a0(undefined4 param_1,undefined4 param_2)

{
  FUN_00014052(param_2);
  return 1;
}


// ===== FUN_000155b0 @ 000155b0 =====

undefined4 FUN_000155b0(int *param_1,int param_2)

{
  int *piVar1;
  uint uVar2;
  int iVar3;
  int *piVar4;
  int *piVar5;
  char *__s1;
  int iVar6;
  bool bVar7;
  
  iVar3 = *(int *)(param_2 + 0x1c);
  *param_1 = param_2;
  uVar2 = (uint)*(ushort *)(param_2 + 0x2c);
  if (uVar2 != 0) {
    iVar3 = iVar3 + param_2;
    piVar5 = (int *)(iVar3 + 8);
    do {
      iVar6 = piVar5[-2];
      if (iVar6 == 6) {
        iVar6 = iVar3 - *piVar5;
LAB_000155f0:
        param_1[1] = iVar6;
      }
      else {
        bVar7 = iVar6 == 1;
        if (bVar7) {
          iVar6 = param_1[1];
        }
        if (bVar7 && iVar6 == 0) {
          iVar6 = (param_2 - *piVar5) + piVar5[-1];
          goto LAB_000155f0;
        }
      }
      piVar5 = piVar5 + 8;
      uVar2 = uVar2 - 1;
    } while (uVar2 != 0);
  }
  uVar2 = (uint)*(ushort *)(param_2 + 0x30);
  if (uVar2 != 0) {
    piVar5 = (int *)(*(int *)(param_2 + 0x20) + param_2);
    iVar3 = piVar5[(uint)*(ushort *)(param_2 + 0x32) * 10 + 4];
    do {
      iVar6 = piVar5[1];
      piVar1 = param_1 + 5;
      piVar4 = param_1 + 2;
      if ((iVar6 == 2) || (piVar1 = param_1 + 7, piVar4 = param_1 + 3, iVar6 == 0xb)) {
        *piVar4 = (int)piVar5;
LAB_00015636:
        *piVar1 = piVar5[4] + param_2;
      }
      else if (iVar6 == 3) {
        __s1 = (char *)(iVar3 + param_2 + *piVar5);
        iVar6 = strcmp(__s1,(char *)(DAT_0001568c + 0x15664));
        piVar1 = param_1 + 4;
        if ((iVar6 == 0) ||
           (iVar6 = strcmp(__s1,(char *)(DAT_00015690 + 0x15678)), piVar1 = param_1 + 6, iVar6 == 0)
           ) goto LAB_00015636;
      }
      uVar2 = uVar2 - 1;
      piVar5 = piVar5 + 10;
    } while (uVar2 != 0);
  }
  return 0;
}


// ===== FUN_00015694 @ 00015694 =====

int FUN_00015694(int param_1,char *param_2)

{
  int iVar1;
  int *unaff_r5;
  int iVar2;
  uint unaff_r7;
  int *piVar3;
  bool bVar4;
  
  if (*(int *)(param_1 + 0x14) != 0) {
    iVar2 = *(int *)(param_1 + 0x10);
    bVar4 = iVar2 == 0;
    if (!bVar4) {
      unaff_r7 = *(uint *)(*(int *)(param_1 + 8) + 0x14) >> 4;
      bVar4 = unaff_r7 == 0;
    }
    if (!bVar4) {
      unaff_r5 = (int *)(*(int *)(param_1 + 0x14) + 4);
      do {
        iVar1 = strcmp((char *)(unaff_r5[-1] + iVar2),param_2);
        if (iVar1 == 0) {
          if (*unaff_r5 != 0) {
            return *unaff_r5;
          }
          break;
        }
        unaff_r7 = unaff_r7 - 1;
        unaff_r5 = unaff_r5 + 4;
      } while (unaff_r7 != 0);
    }
  }
  if (*(int *)(param_1 + 0x1c) != 0) {
    iVar2 = *(int *)(param_1 + 0x18);
    bVar4 = iVar2 == 0;
    if (!bVar4) {
      unaff_r5 = (int *)(*(uint *)(*(int *)(param_1 + 0xc) + 0x14) >> 4);
      bVar4 = unaff_r5 == (int *)0x0;
    }
    if (!bVar4) {
      piVar3 = (int *)(*(int *)(param_1 + 0x1c) + 4);
      do {
        iVar1 = strcmp((char *)(piVar3[-1] + iVar2),param_2);
        if (iVar1 == 0) {
          iVar2 = *piVar3;
          if (iVar2 == 0) {
            iVar2 = 0;
          }
          return iVar2;
        }
        unaff_r5 = (int *)((int)unaff_r5 + -1);
        piVar3 = piVar3 + 4;
      } while (unaff_r5 != (int *)0x0);
    }
  }
  return 0;
}


// ===== FUN_000158f4 @ 000158f4 =====

undefined4 * FUN_000158f4(undefined4 *param_1,undefined4 *param_2)

{
  int iVar1;
  void *pvVar2;
  void *pvVar3;
  void *pvVar4;
  void *pvVar5;
  void *pvVar6;
  uint uVar7;
  int iVar8;
  void *pvVar9;
  void *pvVar10;
  
  pvVar2 = (void *)0x0;
  *param_1 = 0;
  param_1[1] = 0;
  pvVar5 = (void *)*param_2;
  pvVar6 = (void *)param_2[1];
  param_1[2] = 0;
  if (pvVar6 == pvVar5) {
    pvVar3 = (void *)0x0;
    pvVar5 = pvVar6;
  }
  else {
    uVar7 = (int)pvVar6 - (int)pvVar5;
    pvVar3 = operator_new(uVar7);
    pvVar6 = (void *)param_1[1];
    pvVar9 = (void *)*param_1;
    pvVar5 = pvVar3;
    for (pvVar2 = pvVar9; pvVar2 != pvVar6; pvVar2 = (void *)((int)pvVar2 + 0x404)) {
      memcpy(pvVar5,pvVar2,0x404);
      pvVar5 = (void *)((int)pvVar5 + 0x404);
    }
    operator_delete(pvVar9);
    *param_1 = pvVar3;
    param_1[1] = pvVar3;
    pvVar2 = (void *)((int)pvVar3 + uVar7);
    pvVar6 = (void *)*param_2;
    pvVar5 = (void *)param_2[1];
    param_1[2] = pvVar2;
  }
  iVar8 = (int)pvVar5 - (int)pvVar6;
  iVar1 = iVar8 >> 2;
  pvVar9 = pvVar3;
  if ((pvVar6 < pvVar3) || (pvVar3 < pvVar5)) {
    if ((pvVar2 < (void *)((int)pvVar3 + iVar1 * 4)) &&
       (uVar7 = (uint)(iVar1 * -0x2fd02fd) >> 1, pvVar2 < (void *)((int)pvVar3 + uVar7 * 0x404))) {
      pvVar9 = operator_new(uVar7 * 0x404);
      pvVar10 = (void *)param_1[1];
      pvVar4 = (void *)*param_1;
      pvVar3 = pvVar9;
      for (pvVar2 = pvVar4; pvVar2 != pvVar10; pvVar2 = (void *)((int)pvVar2 + 0x404)) {
        memcpy(pvVar3,pvVar2,0x404);
        pvVar3 = (void *)((int)pvVar3 + 0x404);
      }
      operator_delete(pvVar4);
      *param_1 = pvVar9;
      param_1[2] = (void *)((int)pvVar9 + uVar7 * 0x404);
    }
    param_1[1] = (void *)((int)pvVar9 + iVar1 * 4);
  }
  else {
    if ((pvVar2 < (void *)((int)pvVar3 + iVar1 * 4)) &&
       (uVar7 = (uint)(iVar1 * -0x2fd02fd) >> 1, pvVar2 < (void *)((int)pvVar3 + uVar7 * 0x404))) {
      pvVar9 = operator_new(uVar7 * 0x404);
      pvVar10 = (void *)param_1[1];
      pvVar4 = (void *)*param_1;
      pvVar5 = pvVar9;
      for (pvVar2 = pvVar4; pvVar2 != pvVar10; pvVar2 = (void *)((int)pvVar2 + 0x404)) {
        memcpy(pvVar5,pvVar2,0x404);
        pvVar5 = (void *)((int)pvVar5 + 0x404);
      }
      operator_delete(pvVar4);
      *param_1 = pvVar9;
      param_1[2] = (void *)((int)pvVar9 + uVar7 * 0x404);
    }
    param_1[1] = (void *)((int)pvVar9 + iVar1 * 4);
    pvVar6 = (void *)((int)pvVar9 + (int)pvVar6 + (iVar8 - (int)pvVar3));
    pvVar5 = (void *)((int)pvVar6 + iVar8);
  }
  for (; pvVar6 != pvVar5; pvVar6 = (void *)((int)pvVar6 + 0x404)) {
    memcpy(pvVar9,pvVar6,0x404);
    pvVar9 = (void *)((int)pvVar9 + 0x404);
  }
  return param_1;
}


// ===== DobbySymbolResolver @ 00015a86 =====

void DobbySymbolResolver(int param_1,undefined4 param_2)

{
  int iVar1;
  __blksize_t _Var2;
  undefined4 uVar3;
  int iVar4;
  void *__addr;
  int iVar5;
  void *pvVar6;
  __mode_t _Var7;
  __nlink_t _Var8;
  void *local_4b4;
  void *pvStack_4b0;
  stat local_4a8;
  char acStack_440 [1024];
  int local_40;
  int local_3c;
  
  iVar5 = dlsym(0xffffffff);
  if (iVar5 != 0) {
    return;
  }
  local_3c = **(int **)(DAT_000158ec + 0x15734);
  if (((param_1 != 0) && (FUN_00015198(acStack_440), local_40 != 0)) &&
     (iVar5 = stat(acStack_440,&local_4a8), iVar5 == 0)) {
    _Var2 = local_4a8.st_blksize;
    iVar5 = open(acStack_440,0,0);
    if ((-1 < iVar5) && (pvVar6 = mmap((void *)0x0,_Var2,3,2,iVar5,0), pvVar6 != (void *)0xffffffff)
       ) {
      close(iVar5);
      local_4a8.st_mtim.tv_nsec = 0;
      local_4a8.st_dev = 0;
      local_4a8.__pad1 = 0;
      local_4a8._10_2_ = 0;
      local_4a8.st_ino = 0;
      local_4a8.st_mode = 0;
      local_4a8.st_nlink = 0;
      local_4a8.st_uid = 0;
      local_4a8.st_gid = 0;
      local_4a8.st_rdev = 0;
      local_4a8.__pad2 = 0;
      local_4a8._42_2_ = 0;
      local_4a8.st_size = 0;
      local_4a8.st_blksize = 0;
      local_4a8.st_blocks = 0;
      local_4a8.st_atim.tv_sec = 0;
      local_4a8.st_atim.tv_nsec = 0;
      local_4a8.st_mtim.tv_sec = 0;
      if (pvVar6 != (void *)0x0) {
        FUN_000155b0(&local_4a8,pvVar6);
        iVar4 = FUN_00015694(&local_4a8,param_2);
        iVar5 = local_40;
        if (iVar4 == 0) {
          munmap(pvVar6,_Var2);
        }
        else {
          iVar1 = local_4a8.st_dev._4_4_;
          munmap(pvVar6,_Var2);
          if ((iVar1 - (int)pvVar6) + iVar5 + iVar4 != 0) goto LAB_00015834;
        }
      }
    }
  }
  uVar3 = FUN_00014fd0();
  FUN_000158f4(&local_4b4,uVar3);
  if (local_4b4 != pvStack_4b0) {
    _Var7 = 0;
    _Var8 = 0;
    pvVar6 = local_4b4;
    do {
      memcpy(acStack_440,pvVar6,0x404);
      iVar5 = local_40;
      if ((local_40 != 0) && (iVar4 = stat(acStack_440,&local_4a8), iVar4 == 0)) {
        _Var2 = local_4a8.st_blksize;
        iVar4 = open(acStack_440,0,0);
        if ((-1 < iVar4) &&
           (__addr = mmap((void *)0x0,_Var2,3,2,iVar4,0), __addr != (void *)0xffffffff)) {
          close(iVar4);
          local_4a8.st_dev = CONCAT44(_Var8,_Var7);
          local_4a8.st_nlink = _Var8;
          local_4a8.st_mode = _Var7;
          local_4a8.st_rdev = CONCAT44(_Var8,_Var7);
          local_4a8.st_blocks = _Var8;
          local_4a8.st_blksize = _Var7;
          local_4a8.st_mtim.tv_sec = 0;
          local_4a8.st_mtim.tv_nsec = 0;
          if (__addr != (void *)0x0) {
            FUN_000155b0(&local_4a8,__addr);
            iVar4 = FUN_00015694(&local_4a8,param_2);
            if (iVar4 == 0) {
              munmap(__addr,_Var2);
            }
            else {
              iVar1 = local_4a8.st_dev._4_4_;
              munmap(__addr,_Var2);
              if (iVar4 + iVar5 + (iVar1 - (int)__addr) != 0) break;
            }
          }
        }
      }
      pvVar6 = (void *)((int)pvVar6 + 0x404);
    } while (pvVar6 != pvStack_4b0);
  }
  operator_delete(local_4b4);
LAB_00015834:
  if (**(int **)(DAT_000158f0 + 0x1583e) == local_3c) {
    return;
  }
                    /* WARNING: Subroutine does not return */
  __stack_chk_fail(local_3c);
}


// ===== memcpy @ 00015aa8 =====

/* WARNING: Unknown calling convention -- yet parameter storage is locked */

void * memcpy(void *__dest,void *__src,size_t __n)

{
  void *pvVar1;
  
  pvVar1 = (void *)(*(code *)PTR_memcpy_00017138)();
  return pvVar1;
}


// ===== memmove @ 00015aac =====

/* WARNING: Unknown calling convention -- yet parameter storage is locked */

void * memmove(void *__dest,void *__src,size_t __n)

{
  void *pvVar1;
  
  pvVar1 = (void *)(*(code *)PTR_memmove_0001713c)();
  return pvVar1;
}


// ===== FUN_00015ac0 @ 00015ac0 =====

void FUN_00015ac0(undefined4 param_1,undefined4 param_2)

{
  (*DAT_00017140)(param_1,0,param_2);
  return;
}


// ===== FUN_00015acc @ 00015acc =====

void FUN_00015acc(undefined4 param_1,undefined4 param_2)

{
  undefined1 local_8 [8];
  
  FUN_00015ae8(param_1,param_2,local_8);
  return;
}


// ===== FUN_00015ae8 @ 00015ae8 =====

uint FUN_00015ae8(uint param_1,uint param_2,uint *param_3)

{
  uint uVar1;
  
  if (param_2 == 0) {
    return 0;
  }
  if (param_2 != 1) {
    if (param_2 <= param_1) {
                    /* WARNING: Could not recover jumptable at 0x00015b18. Too many branches */
                    /* WARNING: Treating indirect jump as call */
      uVar1 = (*(code *)(&UNK_00015c90 + (LZCOUNT(param_2) - LZCOUNT(param_1)) * -0xc))();
      return uVar1;
    }
    *param_3 = param_1;
    return 0;
  }
  *param_3 = 0;
  return param_1;
}


// ===== abort @ 00015d30 =====

/* WARNING: Unknown calling convention -- yet parameter storage is locked */

void abort(void)

{
  (*(code *)PTR_abort_000170d0)();
  return;
}


// ===== operator.delete @ 00015d40 =====

/* WARNING: Unknown calling convention -- yet parameter storage is locked */

void operator_delete(void *param_1)

{
  (*(code *)PTR_operator_delete_000170d4)();
  return;
}


// ===== __stack_chk_fail @ 00015d50 =====

void __stack_chk_fail(void)

{
  (*(code *)PTR___stack_chk_fail_000170d8)();
  return;
}


// ===== operator.new @ 00015d60 =====

/* WARNING: Unknown calling convention -- yet parameter storage is locked */

void * operator_new(uint param_1)

{
  void *pvVar1;
  
  pvVar1 = (void *)(*(code *)PTR_operator_new_000170dc)();
  return pvVar1;
}


// ===== DobbyCodePatch @ 00015d70 =====

void DobbyCodePatch(void)

{
  (*(code *)PTR_DobbyCodePatch_000170e0)();
  return;
}


// ===== __strlen_chk @ 00015d80 =====

void __strlen_chk(void)

{
  (*(code *)PTR___strlen_chk_000170e4)();
  return;
}


// ===== __vsnprintf_chk @ 00015d90 =====

void __vsnprintf_chk(void)

{
  (*(code *)PTR___vsnprintf_chk_000170e8)();
  return;
}


// ===== fopen @ 00015da0 =====

/* WARNING: Unknown calling convention -- yet parameter storage is locked */

FILE * fopen(char *__filename,char *__modes)

{
  FILE *pFVar1;
  
  pFVar1 = (FILE *)(*(code *)PTR_fopen_000170ec)();
  return pFVar1;
}


// ===== feof @ 00015db0 =====

/* WARNING: Unknown calling convention -- yet parameter storage is locked */

int feof(FILE *__stream)

{
  int iVar1;
  
  iVar1 = (*(code *)PTR_feof_000170f0)();
  return iVar1;
}


// ===== fclose @ 00015dc0 =====

/* WARNING: Unknown calling convention -- yet parameter storage is locked */

int fclose(FILE *__stream)

{
  int iVar1;
  
  iVar1 = (*(code *)PTR_fclose_000170f4)();
  return iVar1;
}


// ===== fgets @ 00015dd0 =====

/* WARNING: Unknown calling convention -- yet parameter storage is locked */

char * fgets(char *__s,int __n,FILE *__stream)

{
  char *pcVar1;
  
  pcVar1 = (char *)(*(code *)PTR_fgets_000170f8)();
  return pcVar1;
}


// ===== getc @ 00015de0 =====

/* WARNING: Unknown calling convention -- yet parameter storage is locked */

int getc(FILE *__stream)

{
  int iVar1;
  
  iVar1 = (*(code *)PTR_getc_000170fc)();
  return iVar1;
}


// ===== sscanf @ 00015df0 =====

/* WARNING: Unknown calling convention -- yet parameter storage is locked */

int sscanf(char *__s,char *__format,...)

{
  int iVar1;
  
  iVar1 = (*(code *)PTR_sscanf_00017100)();
  return iVar1;
}


// ===== memcmp @ 00015e00 =====

/* WARNING: Unknown calling convention -- yet parameter storage is locked */

int memcmp(void *__s1,void *__s2,size_t __n)

{
  int iVar1;
  
  iVar1 = (*(code *)PTR_memcmp_00017104)();
  return iVar1;
}


// ===== strlen @ 00015e10 =====

/* WARNING: Unknown calling convention -- yet parameter storage is locked */

size_t strlen(char *__s)

{
  size_t sVar1;
  
  sVar1 = (*(code *)PTR_strlen_00017108)();
  return sVar1;
}


// ===== strncpy @ 00015e20 =====

/* WARNING: Unknown calling convention -- yet parameter storage is locked */

char * strncpy(char *__dest,char *__src,size_t __n)

{
  char *pcVar1;
  
  pcVar1 = (char *)(*(code *)PTR_strncpy_0001710c)();
  return pcVar1;
}


// ===== strstr @ 00015e30 =====

/* WARNING: Unknown calling convention -- yet parameter storage is locked */

char * strstr(char *__haystack,char *__needle)

{
  char *pcVar1;
  
  pcVar1 = (char *)(*(code *)PTR_strstr_00017110)();
  return pcVar1;
}


// ===== mmap @ 00015e50 =====

/* WARNING: Unknown calling convention -- yet parameter storage is locked */

void * mmap(void *__addr,size_t __len,int __prot,int __flags,int __fd,__off_t __offset)

{
  void *pvVar1;
  
  pvVar1 = (void *)(*(code *)PTR_mmap_00017118)();
  return pvVar1;
}


// ===== munmap @ 00015e60 =====

/* WARNING: Unknown calling convention -- yet parameter storage is locked */

int munmap(void *__addr,size_t __len)

{
  int iVar1;
  
  iVar1 = (*(code *)PTR_munmap_0001711c)();
  return iVar1;
}


// ===== mprotect @ 00015e70 =====

/* WARNING: Unknown calling convention -- yet parameter storage is locked */

int mprotect(void *__addr,size_t __len,int __prot)

{
  int iVar1;
  
  iVar1 = (*(code *)PTR_mprotect_00017120)();
  return iVar1;
}


// ===== strcmp @ 00015e80 =====

/* WARNING: Unknown calling convention -- yet parameter storage is locked */

int strcmp(char *__s1,char *__s2)

{
  int iVar1;
  
  iVar1 = (*(code *)PTR_strcmp_00017124)();
  return iVar1;
}


// ===== stat @ 00015e90 =====

/* WARNING: Unknown calling convention -- yet parameter storage is locked */

int stat(char *__file,stat *__buf)

{
  int iVar1;
  
  iVar1 = (*(code *)PTR_stat_00017128)();
  return iVar1;
}


// ===== open @ 00015ea0 =====

/* WARNING: Unknown calling convention -- yet parameter storage is locked */

int open(char *__file,int __oflag,...)

{
  int iVar1;
  
  iVar1 = (*(code *)PTR_open_0001712c)();
  return iVar1;
}


// ===== close @ 00015eb0 =====

/* WARNING: Unknown calling convention -- yet parameter storage is locked */

int close(int __fd)

{
  int iVar1;
  
  iVar1 = (*(code *)PTR_close_00017130)();
  return iVar1;
}


// ===== dlsym @ 00015ec0 =====

void dlsym(void)

{
  (*(code *)PTR_dlsym_00017134)();
  return;
}


// ===== memcpy @ 00015ed0 =====

/* WARNING: Unknown calling convention -- yet parameter storage is locked */

void * memcpy(void *__dest,void *__src,size_t __n)

{
  void *pvVar1;
  
  pvVar1 = (void *)(*(code *)PTR_memcpy_00017138)();
  return pvVar1;
}


// ===== memmove @ 00015ee0 =====

/* WARNING: Unknown calling convention -- yet parameter storage is locked */

void * memmove(void *__dest,void *__src,size_t __n)

{
  void *pvVar1;
  
  pvVar1 = (void *)(*(code *)PTR_memmove_0001713c)();
  return pvVar1;
}


// ===== __cxa_finalize @ 00019000 =====

/* WARNING: Control flow encountered bad instruction data */

void __cxa_finalize(void)

{
                    /* WARNING: Bad instruction - Truncating control flow here */
  halt_baddata();
}


// ===== __cxa_atexit @ 00019004 =====

/* WARNING: Control flow encountered bad instruction data */

void __cxa_atexit(void)

{
                    /* WARNING: Bad instruction - Truncating control flow here */
  halt_baddata();
}


// ===== abort @ 00019008 =====

/* WARNING: Control flow encountered bad instruction data */
/* WARNING: Unknown calling convention -- yet parameter storage is locked */

void abort(void)

{
                    /* WARNING: Bad instruction - Truncating control flow here */
  halt_baddata();
}


// ===== operator.delete @ 0001900c =====

/* WARNING: Control flow encountered bad instruction data */
/* WARNING: Unknown calling convention -- yet parameter storage is locked */

void operator_delete(void *param_1)

{
                    /* WARNING: Bad instruction - Truncating control flow here */
  halt_baddata();
}


// ===== __stack_chk_fail @ 00019010 =====

/* WARNING: Control flow encountered bad instruction data */

void __stack_chk_fail(void)

{
                    /* WARNING: Bad instruction - Truncating control flow here */
  halt_baddata();
}


// ===== operator.new @ 00019018 =====

/* WARNING: Control flow encountered bad instruction data */
/* WARNING: Unknown calling convention -- yet parameter storage is locked */

void * operator_new(uint param_1)

{
                    /* WARNING: Bad instruction - Truncating control flow here */
  halt_baddata();
}


// ===== __strlen_chk @ 0001901c =====

/* WARNING: Control flow encountered bad instruction data */

void __strlen_chk(void)

{
                    /* WARNING: Bad instruction - Truncating control flow here */
  halt_baddata();
}


// ===== __vsnprintf_chk @ 00019020 =====

/* WARNING: Control flow encountered bad instruction data */

void __vsnprintf_chk(void)

{
                    /* WARNING: Bad instruction - Truncating control flow here */
  halt_baddata();
}


// ===== fopen @ 00019024 =====

/* WARNING: Control flow encountered bad instruction data */
/* WARNING: Unknown calling convention -- yet parameter storage is locked */

FILE * fopen(char *__filename,char *__modes)

{
                    /* WARNING: Bad instruction - Truncating control flow here */
  halt_baddata();
}


// ===== feof @ 00019028 =====

/* WARNING: Control flow encountered bad instruction data */
/* WARNING: Unknown calling convention -- yet parameter storage is locked */

int feof(FILE *__stream)

{
                    /* WARNING: Bad instruction - Truncating control flow here */
  halt_baddata();
}


// ===== fclose @ 0001902c =====

/* WARNING: Control flow encountered bad instruction data */
/* WARNING: Unknown calling convention -- yet parameter storage is locked */

int fclose(FILE *__stream)

{
                    /* WARNING: Bad instruction - Truncating control flow here */
  halt_baddata();
}


// ===== fgets @ 00019030 =====

/* WARNING: Control flow encountered bad instruction data */
/* WARNING: Unknown calling convention -- yet parameter storage is locked */

char * fgets(char *__s,int __n,FILE *__stream)

{
                    /* WARNING: Bad instruction - Truncating control flow here */
  halt_baddata();
}


// ===== getc @ 00019034 =====

/* WARNING: Control flow encountered bad instruction data */
/* WARNING: Unknown calling convention -- yet parameter storage is locked */

int getc(FILE *__stream)

{
                    /* WARNING: Bad instruction - Truncating control flow here */
  halt_baddata();
}


// ===== sscanf @ 00019038 =====

/* WARNING: Control flow encountered bad instruction data */
/* WARNING: Unknown calling convention -- yet parameter storage is locked */

int sscanf(char *__s,char *__format,...)

{
                    /* WARNING: Bad instruction - Truncating control flow here */
  halt_baddata();
}


// ===== memcmp @ 0001903c =====

/* WARNING: Control flow encountered bad instruction data */
/* WARNING: Unknown calling convention -- yet parameter storage is locked */

int memcmp(void *__s1,void *__s2,size_t __n)

{
                    /* WARNING: Bad instruction - Truncating control flow here */
  halt_baddata();
}


// ===== strlen @ 00019040 =====

/* WARNING: Control flow encountered bad instruction data */
/* WARNING: Unknown calling convention -- yet parameter storage is locked */

size_t strlen(char *__s)

{
                    /* WARNING: Bad instruction - Truncating control flow here */
  halt_baddata();
}


// ===== strncpy @ 00019044 =====

/* WARNING: Control flow encountered bad instruction data */
/* WARNING: Unknown calling convention -- yet parameter storage is locked */

char * strncpy(char *__dest,char *__src,size_t __n)

{
                    /* WARNING: Bad instruction - Truncating control flow here */
  halt_baddata();
}


// ===== strstr @ 00019048 =====

/* WARNING: Control flow encountered bad instruction data */
/* WARNING: Unknown calling convention -- yet parameter storage is locked */

char * strstr(char *__haystack,char *__needle)

{
                    /* WARNING: Bad instruction - Truncating control flow here */
  halt_baddata();
}


// ===== sysconf @ 0001904c =====

/* WARNING: Control flow encountered bad instruction data */
/* WARNING: Unknown calling convention -- yet parameter storage is locked */

long sysconf(int __name)

{
                    /* WARNING: Bad instruction - Truncating control flow here */
  halt_baddata();
}


// ===== mmap @ 00019050 =====

/* WARNING: Control flow encountered bad instruction data */
/* WARNING: Unknown calling convention -- yet parameter storage is locked */

void * mmap(void *__addr,size_t __len,int __prot,int __flags,int __fd,__off_t __offset)

{
                    /* WARNING: Bad instruction - Truncating control flow here */
  halt_baddata();
}


// ===== munmap @ 00019054 =====

/* WARNING: Control flow encountered bad instruction data */
/* WARNING: Unknown calling convention -- yet parameter storage is locked */

int munmap(void *__addr,size_t __len)

{
                    /* WARNING: Bad instruction - Truncating control flow here */
  halt_baddata();
}


// ===== mprotect @ 00019058 =====

/* WARNING: Control flow encountered bad instruction data */
/* WARNING: Unknown calling convention -- yet parameter storage is locked */

int mprotect(void *__addr,size_t __len,int __prot)

{
                    /* WARNING: Bad instruction - Truncating control flow here */
  halt_baddata();
}


// ===== strcmp @ 0001905c =====

/* WARNING: Control flow encountered bad instruction data */
/* WARNING: Unknown calling convention -- yet parameter storage is locked */

int strcmp(char *__s1,char *__s2)

{
                    /* WARNING: Bad instruction - Truncating control flow here */
  halt_baddata();
}


// ===== stat @ 00019060 =====

/* WARNING: Control flow encountered bad instruction data */
/* WARNING: Unknown calling convention -- yet parameter storage is locked */

int stat(char *__file,stat *__buf)

{
                    /* WARNING: Bad instruction - Truncating control flow here */
  halt_baddata();
}


// ===== open @ 00019064 =====

/* WARNING: Control flow encountered bad instruction data */
/* WARNING: Unknown calling convention -- yet parameter storage is locked */

int open(char *__file,int __oflag,...)

{
                    /* WARNING: Bad instruction - Truncating control flow here */
  halt_baddata();
}


// ===== close @ 00019068 =====

/* WARNING: Control flow encountered bad instruction data */
/* WARNING: Unknown calling convention -- yet parameter storage is locked */

int close(int __fd)

{
                    /* WARNING: Bad instruction - Truncating control flow here */
  halt_baddata();
}


// ===== dlsym @ 0001906c =====

/* WARNING: Control flow encountered bad instruction data */

void dlsym(void)

{
                    /* WARNING: Bad instruction - Truncating control flow here */
  halt_baddata();
}


// ===== memcpy @ 00019070 =====

/* WARNING: Control flow encountered bad instruction data */
/* WARNING: Unknown calling convention -- yet parameter storage is locked */

void * memcpy(void *__dest,void *__src,size_t __n)

{
                    /* WARNING: Bad instruction - Truncating control flow here */
  halt_baddata();
}


// ===== memmove @ 00019074 =====

/* WARNING: Control flow encountered bad instruction data */
/* WARNING: Unknown calling convention -- yet parameter storage is locked */

void * memmove(void *__dest,void *__src,size_t __n)

{
                    /* WARNING: Bad instruction - Truncating control flow here */
  halt_baddata();
}


// ===== memset @ 00019078 =====

/* WARNING: Control flow encountered bad instruction data */
/* WARNING: Unknown calling convention -- yet parameter storage is locked */

void * memset(void *__s,int __c,size_t __n)

{
                    /* WARNING: Bad instruction - Truncating control flow here */
  halt_baddata();
}



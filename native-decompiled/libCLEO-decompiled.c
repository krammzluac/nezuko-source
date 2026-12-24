// ===== puts @ 00014618 =====

/* WARNING: Unknown calling convention -- yet parameter storage is locked */

int puts(char *__s)

{
  int iVar1;
  
  iVar1 = (*(code *)PTR_puts_00027f18)();
  return iVar1;
}


// ===== abort @ 00014624 =====

/* WARNING: Unknown calling convention -- yet parameter storage is locked */

void abort(void)

{
  (*(code *)PTR_abort_00027f1c)();
  return;
}


// ===== strcmp @ 00014630 =====

/* WARNING: Unknown calling convention -- yet parameter storage is locked */

int strcmp(char *__s1,char *__s2)

{
  int iVar1;
  
  iVar1 = (*(code *)PTR_strcmp_00027f20)();
  return iVar1;
}


// ===== memcpy @ 0001463c =====

/* WARNING: Unknown calling convention -- yet parameter storage is locked */

void * memcpy(void *__dest,void *__src,size_t __n)

{
  void *pvVar1;
  
  pvVar1 = (void *)(*(code *)PTR_memcpy_00027f24)();
  return pvVar1;
}


// ===== strlen @ 00014648 =====

/* WARNING: Unknown calling convention -- yet parameter storage is locked */

size_t strlen(char *__s)

{
  size_t sVar1;
  
  sVar1 = (*(code *)PTR_strlen_00027f28)();
  return sVar1;
}


// ===== memcmp @ 00014654 =====

/* WARNING: Unknown calling convention -- yet parameter storage is locked */

int memcmp(void *__s1,void *__s2,size_t __n)

{
  int iVar1;
  
  iVar1 = (*(code *)PTR_memcmp_00027f2c)();
  return iVar1;
}


// ===== memmove @ 00014660 =====

/* WARNING: Unknown calling convention -- yet parameter storage is locked */

void * memmove(void *__dest,void *__src,size_t __n)

{
  void *pvVar1;
  
  pvVar1 = (void *)(*(code *)PTR_memmove_00027f30)();
  return pvVar1;
}


// ===== getenv @ 0001466c =====

/* WARNING: Unknown calling convention -- yet parameter storage is locked */

char * getenv(char *__name)

{
  char *pcVar1;
  
  pcVar1 = (char *)(*(code *)PTR_getenv_00027f34)();
  return pcVar1;
}


// ===== sprintf @ 00014678 =====

/* WARNING: Unknown calling convention -- yet parameter storage is locked */

int sprintf(char *__s,char *__format,...)

{
  int iVar1;
  
  iVar1 = (*(code *)PTR_sprintf_00027f38)();
  return iVar1;
}


// ===== fopen @ 00014684 =====

/* WARNING: Unknown calling convention -- yet parameter storage is locked */

FILE * fopen(char *__filename,char *__modes)

{
  FILE *pFVar1;
  
  pFVar1 = (FILE *)(*(code *)PTR_fopen_00027f3c)();
  return pFVar1;
}


// ===== malloc @ 00014690 =====

/* WARNING: Unknown calling convention -- yet parameter storage is locked */

void * malloc(size_t __size)

{
  void *pvVar1;
  
  pvVar1 = (void *)(*(code *)PTR_malloc_00027f40)();
  return pvVar1;
}


// ===== memset @ 0001469c =====

/* WARNING: Unknown calling convention -- yet parameter storage is locked */

void * memset(void *__s,int __c,size_t __n)

{
  void *pvVar1;
  
  pvVar1 = (void *)(*(code *)PTR_memset_00027f44)();
  return pvVar1;
}


// ===== free @ 000146a8 =====

/* WARNING: Unknown calling convention -- yet parameter storage is locked */

void free(void *__ptr)

{
  (*(code *)PTR_free_00027f48)();
  return;
}


// ===== exit @ 000146b4 =====

/* WARNING: Unknown calling convention -- yet parameter storage is locked */

void exit(int __status)

{
  (*(code *)PTR_exit_00027f4c)();
  return;
}


// ===== strstr @ 000146c0 =====

/* WARNING: Unknown calling convention -- yet parameter storage is locked */

char * strstr(char *__haystack,char *__needle)

{
  char *pcVar1;
  
  pcVar1 = (char *)(*(code *)PTR_strstr_00027f50)();
  return pcVar1;
}


// ===== __aeabi_atexit @ 000146cc =====

void __aeabi_atexit(void)

{
  (*(code *)PTR___aeabi_atexit_00027f54)();
  return;
}


// ===== mmap @ 000146d8 =====

/* WARNING: Unknown calling convention -- yet parameter storage is locked */

void * mmap(void *__addr,size_t __len,int __prot,int __flags,int __fd,__off_t __offset)

{
  void *pvVar1;
  
  pvVar1 = (void *)(*(code *)PTR_mmap_00027f58)();
  return pvVar1;
}


// ===== gettimeofday @ 000146e4 =====

/* WARNING: Unknown calling convention -- yet parameter storage is locked */

int gettimeofday(timeval *__tv,__timezone_ptr_t __tz)

{
  int iVar1;
  
  iVar1 = (*(code *)PTR_gettimeofday_00027f5c)();
  return iVar1;
}


// ===== __android_log_vprint @ 000146f0 =====

void __android_log_vprint(void)

{
  (*(code *)PTR___android_log_vprint_00027f60)();
  return;
}


// ===== remove @ 000146fc =====

/* WARNING: Unknown calling convention -- yet parameter storage is locked */

int remove(char *__filename)

{
  int iVar1;
  
  iVar1 = (*(code *)PTR_remove_00027f64)();
  return iVar1;
}


// ===== fprintf @ 00014708 =====

/* WARNING: Unknown calling convention -- yet parameter storage is locked */

int fprintf(FILE *__stream,char *__format,...)

{
  int iVar1;
  
  iVar1 = (*(code *)PTR_fprintf_00027f68)();
  return iVar1;
}


// ===== vfprintf @ 00014714 =====

/* WARNING: Unknown calling convention -- yet parameter storage is locked */

int vfprintf(FILE *__s,char *__format,__gnuc_va_list __arg)

{
  int iVar1;
  
  iVar1 = (*(code *)PTR_vfprintf_00027f6c)();
  return iVar1;
}


// ===== fputc @ 00014720 =====

/* WARNING: Unknown calling convention -- yet parameter storage is locked */

int fputc(int __c,FILE *__stream)

{
  int iVar1;
  
  iVar1 = (*(code *)PTR_fputc_00027f70)();
  return iVar1;
}


// ===== fflush @ 0001472c =====

/* WARNING: Unknown calling convention -- yet parameter storage is locked */

int fflush(FILE *__stream)

{
  int iVar1;
  
  iVar1 = (*(code *)PTR_fflush_00027f74)();
  return iVar1;
}


// ===== fseek @ 00014738 =====

/* WARNING: Unknown calling convention -- yet parameter storage is locked */

int fseek(FILE *__stream,long __off,int __whence)

{
  int iVar1;
  
  iVar1 = (*(code *)PTR_fseek_00027f78)();
  return iVar1;
}


// ===== ftell @ 00014744 =====

/* WARNING: Unknown calling convention -- yet parameter storage is locked */

long ftell(FILE *__stream)

{
  long lVar1;
  
  lVar1 = (*(code *)PTR_ftell_00027f7c)();
  return lVar1;
}


// ===== fread @ 00014750 =====

/* WARNING: Unknown calling convention -- yet parameter storage is locked */

size_t fread(void *__ptr,size_t __size,size_t __n,FILE *__stream)

{
  size_t sVar1;
  
  sVar1 = (*(code *)PTR_fread_00027f80)();
  return sVar1;
}


// ===== fclose @ 0001475c =====

/* WARNING: Unknown calling convention -- yet parameter storage is locked */

int fclose(FILE *__stream)

{
  int iVar1;
  
  iVar1 = (*(code *)PTR_fclose_00027f84)();
  return iVar1;
}


// ===== opendir @ 00014768 =====

/* WARNING: Unknown calling convention -- yet parameter storage is locked */

DIR * opendir(char *__name)

{
  DIR *pDVar1;
  
  pDVar1 = (DIR *)(*(code *)PTR_opendir_00027f88)();
  return pDVar1;
}


// ===== readdir @ 00014774 =====

/* WARNING: Unknown calling convention -- yet parameter storage is locked */

dirent * readdir(DIR *__dirp)

{
  dirent *pdVar1;
  
  pdVar1 = (dirent *)(*(code *)PTR_readdir_00027f8c)();
  return pdVar1;
}


// ===== closedir @ 00014780 =====

/* WARNING: Unknown calling convention -- yet parameter storage is locked */

int closedir(DIR *__dirp)

{
  int iVar1;
  
  iVar1 = (*(code *)PTR_closedir_00027f90)();
  return iVar1;
}


// ===== strchr @ 0001478c =====

/* WARNING: Unknown calling convention -- yet parameter storage is locked */

char * strchr(char *__s,int __c)

{
  char *pcVar1;
  
  pcVar1 = (char *)(*(code *)PTR_strchr_00027f94)();
  return pcVar1;
}


// ===== fgets @ 00014798 =====

/* WARNING: Unknown calling convention -- yet parameter storage is locked */

char * fgets(char *__s,int __n,FILE *__stream)

{
  char *pcVar1;
  
  pcVar1 = (char *)(*(code *)PTR_fgets_00027f98)();
  return pcVar1;
}


// ===== sscanf @ 000147a4 =====

/* WARNING: Unknown calling convention -- yet parameter storage is locked */

int sscanf(char *__s,char *__format,...)

{
  int iVar1;
  
  iVar1 = (*(code *)PTR_sscanf_00027f9c)();
  return iVar1;
}


// ===== sqrtf @ 000147b0 =====

/* WARNING: Unknown calling convention -- yet parameter storage is locked */

float sqrtf(float __x)

{
  float fVar1;
  
  fVar1 = (float)(*(code *)PTR_sqrtf_00027fa0)();
  return fVar1;
}


// ===== dlopen @ 000147bc =====

void dlopen(void)

{
  (*(code *)PTR_dlopen_00027fa4)();
  return;
}


// ===== dlsym @ 000147c8 =====

void dlsym(void)

{
  (*(code *)PTR_dlsym_00027fa8)();
  return;
}


// ===== fwrite @ 000147d4 =====

/* WARNING: Unknown calling convention -- yet parameter storage is locked */

size_t fwrite(void *__ptr,size_t __size,size_t __n,FILE *__s)

{
  size_t sVar1;
  
  sVar1 = (*(code *)PTR_fwrite_00027fac)();
  return sVar1;
}


// ===== pthread_mutexattr_init @ 000147e0 =====

/* WARNING: Unknown calling convention -- yet parameter storage is locked */

int pthread_mutexattr_init(pthread_mutexattr_t *__attr)

{
  int iVar1;
  
  iVar1 = (*(code *)PTR_pthread_mutexattr_init_00027fb0)();
  return iVar1;
}


// ===== pthread_mutexattr_settype @ 000147ec =====

/* WARNING: Unknown calling convention -- yet parameter storage is locked */

int pthread_mutexattr_settype(pthread_mutexattr_t *__attr,int __kind)

{
  int iVar1;
  
  iVar1 = (*(code *)PTR_pthread_mutexattr_settype_00027fb4)();
  return iVar1;
}


// ===== pthread_mutex_init @ 000147f8 =====

/* WARNING: Unknown calling convention -- yet parameter storage is locked */

int pthread_mutex_init(pthread_mutex_t *__mutex,pthread_mutexattr_t *__mutexattr)

{
  int iVar1;
  
  iVar1 = (*(code *)PTR_pthread_mutex_init_00027fb8)();
  return iVar1;
}


// ===== pthread_mutexattr_destroy @ 00014804 =====

/* WARNING: Unknown calling convention -- yet parameter storage is locked */

int pthread_mutexattr_destroy(pthread_mutexattr_t *__attr)

{
  int iVar1;
  
  iVar1 = (*(code *)PTR_pthread_mutexattr_destroy_00027fbc)();
  return iVar1;
}


// ===== pthread_mutex_lock @ 00014810 =====

/* WARNING: Unknown calling convention -- yet parameter storage is locked */

int pthread_mutex_lock(pthread_mutex_t *__mutex)

{
  int iVar1;
  
  iVar1 = (*(code *)PTR_pthread_mutex_lock_00027fc0)();
  return iVar1;
}


// ===== pthread_mutex_unlock @ 0001481c =====

/* WARNING: Unknown calling convention -- yet parameter storage is locked */

int pthread_mutex_unlock(pthread_mutex_t *__mutex)

{
  int iVar1;
  
  iVar1 = (*(code *)PTR_pthread_mutex_unlock_00027fc4)();
  return iVar1;
}


// ===== mprotect @ 00014828 =====

/* WARNING: Unknown calling convention -- yet parameter storage is locked */

int mprotect(void *__addr,size_t __len,int __prot)

{
  int iVar1;
  
  iVar1 = (*(code *)PTR_mprotect_00027fc8)();
  return iVar1;
}


// ===== pthread_cond_wait @ 00014834 =====

/* WARNING: Unknown calling convention -- yet parameter storage is locked */

int pthread_cond_wait(pthread_cond_t *__cond,pthread_mutex_t *__mutex)

{
  int iVar1;
  
  iVar1 = (*(code *)PTR_pthread_cond_wait_00027fcc)();
  return iVar1;
}


// ===== pthread_cond_broadcast @ 00014840 =====

/* WARNING: Unknown calling convention -- yet parameter storage is locked */

int pthread_cond_broadcast(pthread_cond_t *__cond)

{
  int iVar1;
  
  iVar1 = (*(code *)PTR_pthread_cond_broadcast_00027fd0)();
  return iVar1;
}


// ===== strncpy @ 0001484c =====

/* WARNING: Unknown calling convention -- yet parameter storage is locked */

char * strncpy(char *__dest,char *__src,size_t __n)

{
  char *pcVar1;
  
  pcVar1 = (char *)(*(code *)PTR_strncpy_00027fd4)();
  return pcVar1;
}


// ===== pthread_setspecific @ 00014858 =====

/* WARNING: Unknown calling convention -- yet parameter storage is locked */

int pthread_setspecific(pthread_key_t __key,void *__pointer)

{
  int iVar1;
  
  iVar1 = (*(code *)PTR_pthread_setspecific_00027fd8)();
  return iVar1;
}


// ===== pthread_getspecific @ 00014864 =====

/* WARNING: Unknown calling convention -- yet parameter storage is locked */

void * pthread_getspecific(pthread_key_t __key)

{
  void *pvVar1;
  
  pvVar1 = (void *)(*(code *)PTR_pthread_getspecific_00027fdc)();
  return pvVar1;
}


// ===== pthread_key_create @ 00014870 =====

/* WARNING: Unknown calling convention -- yet parameter storage is locked */

int pthread_key_create(pthread_key_t *__key,__destr_function *__destr_function)

{
  int iVar1;
  
  iVar1 = (*(code *)PTR_pthread_key_create_00027fe0)();
  return iVar1;
}


// ===== realloc @ 0001487c =====

/* WARNING: Unknown calling convention -- yet parameter storage is locked */

void * realloc(void *__ptr,size_t __size)

{
  void *pvVar1;
  
  pvVar1 = (void *)(*(code *)PTR_realloc_00027fe4)();
  return pvVar1;
}


// ===== pthread_mutex_destroy @ 00014888 =====

/* WARNING: Unknown calling convention -- yet parameter storage is locked */

int pthread_mutex_destroy(pthread_mutex_t *__mutex)

{
  int iVar1;
  
  iVar1 = (*(code *)PTR_pthread_mutex_destroy_00027fe8)();
  return iVar1;
}


// ===== pthread_key_delete @ 00014894 =====

/* WARNING: Unknown calling convention -- yet parameter storage is locked */

int pthread_key_delete(pthread_key_t __key)

{
  int iVar1;
  
  iVar1 = (*(code *)PTR_pthread_key_delete_00027fec)();
  return iVar1;
}


// ===== __assert2 @ 000148a0 =====

void __assert2(void)

{
  (*(code *)PTR___assert2_00027ff0)();
  return;
}


// ===== dlclose @ 000148ac =====

void dlclose(void)

{
  (*(code *)PTR_dlclose_00027ff4)();
  return;
}


// ===== raise @ 000148b8 =====

/* WARNING: Unknown calling convention -- yet parameter storage is locked */

int raise(int __sig)

{
  int iVar1;
  
  iVar1 = (*(code *)PTR_raise_00027ff8)();
  return iVar1;
}


// ===== __gnu_Unwind_Find_exidx @ 000148c4 =====

void __gnu_Unwind_Find_exidx(void)

{
  (*DAT_00027ffc)();
  return;
}


// ===== _FINI_0 @ 000148e4 =====

void _FINI_0(void)

{
  (*(code *)PTR___cxa_finalize_00027f14)((int)&DAT_000148f0 + DAT_000148f0);
  return;
}


// ===== loader_JNI_OnLoad @ 000148f4 =====

void loader_JNI_OnLoad(int *param_1,undefined4 param_2)

{
  char cVar1;
  int *piVar2;
  undefined4 uVar3;
  undefined4 uVar4;
  undefined4 uVar5;
  uint uVar6;
  int iVar7;
  bool bVar8;
  int iVar9;
  char *pcVar10;
  uint uVar11;
  code *pcVar12;
  int *local_8ec;
  undefined1 local_8e8;
  undefined1 local_8e7;
  undefined1 local_8e6;
  undefined1 local_8e5;
  undefined1 local_8dc;
  undefined1 local_8db;
  undefined1 local_8da;
  undefined1 local_8d9;
  undefined1 local_8d0;
  undefined1 local_8cf;
  undefined1 local_8ce;
  undefined1 local_8cd;
  undefined1 local_8cc;
  undefined1 local_8c4;
  undefined1 local_8c3;
  undefined1 local_8c2;
  undefined1 local_8c1;
  undefined1 local_8c0;
  undefined1 local_8b8;
  undefined1 local_8b7;
  undefined1 local_8b6;
  undefined1 local_8b5;
  undefined1 local_8b4;
  undefined1 local_8b3;
  undefined1 local_8a8;
  undefined1 local_8a7;
  undefined1 local_8a6;
  undefined1 local_8a5;
  undefined1 local_8a4;
  undefined1 local_8a3;
  undefined1 local_8a2;
  undefined1 local_898;
  undefined1 local_897;
  undefined1 local_896;
  undefined1 local_895;
  undefined1 local_894;
  undefined1 local_893;
  undefined1 local_892;
  undefined1 local_891;
  undefined1 local_890;
  undefined1 local_88f;
  undefined1 local_88e;
  undefined1 local_88d;
  undefined1 local_88c;
  undefined1 local_88b;
  undefined1 local_88a;
  undefined1 local_889;
  undefined1 local_880;
  undefined1 local_87f;
  undefined1 local_87e;
  undefined1 local_87d;
  undefined1 local_87c;
  undefined1 local_87b;
  undefined1 local_87a;
  undefined1 local_879;
  undefined1 local_878;
  undefined1 local_877;
  undefined1 local_876;
  undefined1 local_875;
  undefined1 local_874;
  undefined1 local_873;
  undefined1 local_872;
  undefined1 local_871;
  undefined1 local_870;
  undefined1 local_868;
  undefined1 local_867;
  undefined1 local_866;
  undefined1 local_865;
  undefined1 local_864;
  undefined1 local_863;
  undefined1 local_862;
  undefined1 local_861;
  undefined1 local_860;
  undefined1 local_85f;
  undefined1 local_85e;
  undefined1 local_85d;
  undefined1 local_85c;
  undefined1 local_85b;
  undefined1 local_85a;
  undefined1 local_859;
  undefined1 local_858;
  undefined1 local_857;
  undefined1 local_856;
  undefined1 local_855;
  undefined1 local_854;
  undefined1 local_853;
  undefined1 local_848;
  undefined1 local_847;
  undefined1 local_846;
  undefined1 local_845;
  undefined1 local_844;
  undefined1 local_843;
  undefined1 local_842;
  undefined1 local_841;
  undefined1 local_840;
  undefined1 local_83f;
  undefined1 local_83e;
  undefined1 local_83d;
  undefined1 local_83c;
  undefined1 local_83b;
  undefined1 local_83a;
  undefined1 local_839;
  undefined1 local_838;
  undefined1 local_837;
  undefined1 local_836;
  undefined1 local_835;
  undefined1 local_834;
  undefined1 local_833;
  undefined1 local_832;
  undefined1 local_831;
  char local_828 [1021];
  char acStack_42b [1031];
  
  local_83c = 0x49;
  local_832 = 0x6d;
  local_848 = 0x6a;
  local_846 = 0x76;
  local_840 = 0x46;
  local_839 = 0x75;
  uVar11 = 0;
  local_837 = 0x53;
  local_8a8 = 0x3c;
  local_847 = 0x61;
  local_845 = 0x61;
  local_844 = 0x2f;
  local_843 = 0x69;
  local_842 = 0x6f;
  local_841 = 0x2f;
  local_83f = 0x69;
  local_83e = 0x6c;
  local_83d = 0x65;
  local_83b = 0x6e;
  local_838 = 0x74;
  local_836 = 0x74;
  local_835 = 0x72;
  local_834 = 0x65;
  local_833 = 0x61;
  local_8a7 = 0x69;
  local_8a6 = 0x6e;
  local_8a5 = 0x69;
  local_8a4 = 0x74;
  local_8a3 = 0x3e;
  local_83a = 0x70;
  local_831 = 0;
  local_8a2 = 0;
  local_866 = 0x6a;
  local_867 = 0x4c;
  local_85e = 0x67;
  local_859 = 0x69;
  local_857 = 0x67;
  local_864 = 0x76;
  local_856 = 0x3b;
  local_894 = 99;
  local_85c = 0x53;
  local_854 = 0x56;
  local_88f = 0x66;
  local_892 = 0x73;
  local_865 = 0x61;
  local_863 = 0x61;
  local_862 = 0x2f;
  local_861 = 0x6c;
  local_860 = 0x61;
  local_85f = 0x6e;
  local_85d = 0x2f;
  local_85b = 0x74;
  local_85a = 0x72;
  local_858 = 0x6e;
  local_855 = 0x29;
  local_898 = 0x2f;
  local_896 = 0x72;
  local_895 = 0x6f;
  local_893 = 0x2f;
  local_891 = 0x65;
  local_890 = 0x6c;
  local_88e = 0x2f;
  local_868 = 0x28;
  local_853 = 0;
  local_897 = 0x70;
  local_88d = 0x6d;
  local_8e6 = 0x49;
  local_8e7 = 0x29;
  local_8b8 = 99;
  local_8db = 0x29;
  local_8d0 = 0x72;
  local_8da = 0x56;
  local_880 = 0x6a;
  local_879 = 0x6e;
  local_88a = 0x73;
  local_8cd = 100;
  local_8b5 = 0x73;
  local_88c = 0x61;
  local_8cf = 0x65;
  local_8ce = 0x61;
  local_8b7 = 0x6c;
  local_8b6 = 0x6f;
  local_8b4 = 0x65;
  local_87f = 0x61;
  local_87e = 0x76;
  local_87d = 0x61;
  local_87c = 0x2f;
  local_87b = 0x6c;
  local_87a = 0x61;
  local_878 = 0x67;
  local_877 = 0x2f;
  local_88b = 0x70;
  local_889 = 0;
  local_8cc = 0;
  local_8e8 = 0x28;
  local_8e5 = 0;
  local_8b3 = 0;
  local_8dc = 0x28;
  local_8d9 = 0;
  local_876 = 0x53;
  local_8c2 = 0x61;
  local_874 = 0x73;
  local_875 = 0x79;
  local_873 = 0x74;
  local_872 = 0x65;
  local_871 = 0x6d;
  local_870 = 0;
  local_8c1 = 100;
  local_8c4 = 0x6c;
  local_8c3 = 0x6f;
  local_8c0 = 0;
  (**(code **)(*param_1 + 0x18))(param_1,&local_8ec,DAT_00014d64);
  uVar3 = (**(code **)(*local_8ec + 0x18))(local_8ec,&local_848);
  uVar4 = (**(code **)(*local_8ec + 0x84))(local_8ec,uVar3,&local_8a8,&local_868);
  piVar2 = local_8ec;
  pcVar12 = *(code **)(*local_8ec + 0x70);
  uVar5 = (**(code **)(*local_8ec + 0x29c))(local_8ec,&local_898);
  uVar4 = (*pcVar12)(piVar2,uVar3,uVar4,uVar5);
  uVar5 = (**(code **)(*local_8ec + 0x84))(local_8ec,uVar3,&local_8d0,&local_8e8);
LAB_00014bac:
  do {
    do {
      uVar6 = (**(code **)(*local_8ec + 0xc4))(local_8ec,uVar4,uVar5);
      local_828[uVar11] = (char)uVar6;
      if (uVar6 == 0xffffffff) {
        local_828[uVar11] = '\0';
        bVar8 = true;
      }
      else {
        if ((uVar6 & 0xff) != 10 && (uVar6 & 0xff) != 0xd) {
          uVar11 = uVar11 + 1;
          goto LAB_00014bac;
        }
        local_828[uVar11] = '\0';
        bVar8 = false;
      }
      if (uVar11 == 0) {
        iVar7 = 0;
        if (bVar8) goto LAB_00014d02;
        goto LAB_00014bac;
      }
      iVar9 = 0;
      iVar7 = 0;
      bVar8 = false;
      do {
        cVar1 = local_828[iVar9];
        if ((cVar1 == '/') || ((bVar8 && (cVar1 != '\0')))) {
          acStack_42b[iVar7 + 3] = cVar1;
          bVar8 = true;
          iVar7 = iVar7 + 1;
        }
        iVar9 = iVar9 + 1;
      } while (iVar9 < (int)uVar11);
      uVar11 = 0;
      acStack_42b[iVar7 + 3] = '\0';
    } while (iVar7 < 0x11);
    iVar9 = 0;
    pcVar10 = acStack_42b + 2;
    do {
      if ((((((pcVar10[1] == 'c') && (pcVar10[2] == 'o')) && (pcVar10[3] == 'm')) &&
           (((pcVar10[4] == '.' && (pcVar10[5] == 'r')) &&
            ((pcVar10[6] == 'o' && ((pcVar10[7] == 'c' && (pcVar10[8] == 'k')))))))) &&
          (pcVar10[9] == 's')) &&
         (((pcVar10[10] == 't' && (pcVar10[0xb] == 'a')) && (pcVar10[0xc] == 'r')))) {
        bVar8 = true;
        goto LAB_00014c80;
      }
      iVar9 = iVar9 + 1;
      pcVar10 = pcVar10 + 1;
    } while (iVar9 != iVar7);
    bVar8 = false;
LAB_00014c80:
    if ((acStack_42b[iVar7] == '.') && (acStack_42b[iVar7 + 1] == 's')) {
      uVar11 = (uint)(acStack_42b[iVar7 + 2] == 'o');
    }
    else {
      uVar11 = 0;
    }
    if (!bVar8) {
      uVar11 = 0;
      goto LAB_00014bac;
    }
  } while (uVar11 == 0);
  iVar7 = iVar7 + -1;
  do {
    if (acStack_42b[iVar7 + 3] == '/') {
      builtin_strncpy(acStack_42b + iVar7 + 4,"libcleo.so",0xb);
      break;
    }
    iVar7 = iVar7 + -1;
  } while (-1 < iVar7);
  iVar7 = (**(code **)(*local_8ec + 0x29c))(local_8ec,acStack_42b + 3);
LAB_00014d02:
  uVar3 = (**(code **)(*local_8ec + 0x84))(local_8ec,uVar3,&local_8b8,&local_8dc);
  (**(code **)(*local_8ec + 0xf4))(local_8ec,uVar4,uVar3);
  if (iVar7 != 0) {
    uVar3 = (**(code **)(*local_8ec + 0x18))(local_8ec,&local_880);
    uVar4 = (**(code **)(*local_8ec + 0x1c4))(local_8ec,uVar3,&local_8c4,&local_868);
    (**(code **)(*local_8ec + 0x234))(local_8ec,uVar3,uVar4,iVar7);
  }
  pcVar12 = (code *)loader_getOrigJniProcAddr();
  (*pcVar12)(param_1,param_2);
  return;
}


// ===== loader_getOrigJniProcAddr @ 00014d68 =====

undefined8 loader_getOrigJniProcAddr(undefined4 param_1,undefined4 param_2)

{
  return CONCAT44(param_2,loader_getOrigJniProcAddr + DAT_00014d6c);
}


// ===== loader_end @ 00014d80 =====

void loader_end(void)

{
  return;
}


// ===== JNI_OnLoad @ 00014d84 =====

undefined4 JNI_OnLoad(void)

{
  FUN_00015a3c();
  return DAT_00014d90;
}


// ===== FUN_00014dc4 @ 00014dc4 =====

void FUN_00014dc4(undefined4 param_1,undefined4 param_2,undefined4 param_3,undefined4 param_4)

{
  undefined4 uVar1;
  undefined4 uVar2;
  
  if (*(int *)(DAT_00014e08 + 0x14dd8) == 3) {
    uVar1 = (*(undefined4 **)(DAT_00014e08 + 0x14de0))[1];
    uVar2 = **(undefined4 **)(DAT_00014e08 + 0x14de0);
  }
  else {
    uVar1 = **(undefined4 **)(DAT_00014e08 + 0x14ddc);
    uVar2 = (*(undefined4 **)(DAT_00014e08 + 0x14ddc))[1];
  }
  FUN_00019bb0(param_1,param_2,param_3,param_4,uVar1,uVar2);
  (**(code **)((int)&DAT_00014e0c + DAT_00014e0c))(param_1,param_2,param_3,param_4);
  return;
}


// ===== FUN_00014e10 @ 00014e10 =====

undefined4 FUN_00014e10(void)

{
  return 0xfffffffe;
}


// ===== FUN_00014e18 @ 00014e18 =====

undefined4 FUN_00014e18(void)

{
  return DAT_00014e1c;
}


// ===== FUN_00014e20 @ 00014e20 =====

void FUN_00014e20(int *param_1,undefined4 param_2,undefined4 param_3,undefined4 param_4)

{
  undefined4 uStack_4;
  
  uStack_4 = param_4;
  (**(code **)(*param_1 + 0x8c))(param_1,param_2,param_3,&uStack_4,param_1,&uStack_4);
  return;
}


// ===== allocate @ 00014e3c =====

/* std::__node_alloc::allocate(unsigned int&) */

void std::__node_alloc::allocate(uint *param_1)

{
  if (0x80 < *param_1) {
    operator_new(*param_1);
    return;
  }
  _M_allocate(param_1);
  return;
}


// ===== FUN_00014e4c @ 00014e4c =====

void FUN_00014e4c(int param_1,uint *param_2)

{
  uint *local_c;
  
  if (param_1 < 0) {
    local_c = param_2;
    puts((char *)(DAT_00014e78 + 0x14e5a));
                    /* WARNING: Subroutine does not return */
    abort();
  }
  if (param_1 != 0) {
    local_c = (uint *)(param_1 << 1);
    std::__node_alloc::allocate((uint *)&local_c);
    *param_2 = (uint)local_c >> 1;
  }
  return;
}


// ===== deallocate @ 00014e7c =====

/* std::__node_alloc::deallocate(void*, unsigned int) */

void std::__node_alloc::deallocate(void *param_1,uint param_2)

{
  if (0x80 < param_2) {
    operator_delete(param_1);
    return;
  }
  _M_deallocate(param_1,param_2);
  return;
}


// ===== FUN_00014e88 @ 00014e88 =====

undefined4 * FUN_00014e88(undefined4 *param_1)

{
  void *pvVar1;
  
  pvVar1 = (void *)*param_1;
  if (pvVar1 != (void *)0x0) {
    std::__node_alloc::deallocate(pvVar1,param_1[2] - (int)pvVar1 & 0xfffffffc);
  }
  return param_1;
}


// ===== FUN_00014ea0 @ 00014ea0 =====

undefined4 * FUN_00014ea0(undefined4 *param_1)

{
  void *pvVar1;
  
  pvVar1 = (void *)*param_1;
  if (pvVar1 != (void *)0x0) {
    std::__node_alloc::deallocate(pvVar1,param_1[2] - (int)pvVar1 & 0xfffffff8);
  }
  return param_1;
}


// ===== asm_call @ 00014eb8 =====

undefined8 asm_call(undefined4 *param_1,code *param_2,undefined4 param_3,undefined4 param_4)

{
  undefined4 uVar1;
  undefined4 *puVar2;
  
  puVar2 = param_1;
  uVar1 = (*param_2)(*param_1,param_1[1],param_1[2],param_1[3],param_1,param_2,param_3,param_4);
  *param_1 = uVar1;
  return CONCAT44(param_2,puVar2);
}


// ===== FUN_00014eec @ 00014eec =====

undefined4 FUN_00014eec(void)

{
  return *(undefined4 *)((int)&DAT_00014ef4 + DAT_00014ef4 + 2);
}


// ===== FUN_00014f28 @ 00014f28 =====

int FUN_00014f28(int param_1)

{
  int iVar1;
  int iVar2;
  
  iVar2 = 0;
  while( true ) {
    if (iVar2 == *(int *)(DAT_00014f50 + 0x14f80) - *(int *)(DAT_00014f50 + 0x14f7c) >> 2) {
      return 0;
    }
    iVar1 = *(int *)(*(int *)(DAT_00014f50 + 0x14f7c) + iVar2 * 4);
    if (*(int *)(iVar1 + 0x1c) == param_1) break;
    iVar2 = iVar2 + 1;
  }
  return iVar1;
}


// ===== FUN_00014f60 @ 00014f60 =====

void FUN_00014f60(undefined4 param_1,undefined4 param_2)

{
  if (*(uint *)(DAT_00014fa4 + 0x14f6e) < 5) {
                    /* WARNING: Could not recover jumptable at 0x00014f6e. Too many branches */
                    /* WARNING: Treating indirect jump as call */
    (*(code *)(&switchD_00014f6e::switchdataD_00014f72 +
              (uint)(&switchD_00014f6e::switchdataD_00014f72)[*(uint *)(DAT_00014fa4 + 0x14f6e)] * 2
              ))(param_1,param_2,param_2);
    return;
  }
  return;
}


// ===== FUN_00014fb8 @ 00014fb8 =====

void FUN_00014fb8(undefined4 param_1,undefined4 param_2)

{
  if (*(uint *)(DAT_0001500c + 0x14fc6) < 5) {
                    /* WARNING: Could not recover jumptable at 0x00014fc6. Too many branches */
                    /* WARNING: Treating indirect jump as call */
    (*(code *)(&switchD_00014fc6::switchdataD_00014fca +
              (uint)(&switchD_00014fc6::switchdataD_00014fca)[*(uint *)(DAT_0001500c + 0x14fc6)] * 2
              ))(param_1,param_2,param_2);
    return;
  }
  return;
}


// ===== FUN_00015020 @ 00015020 =====

undefined8 FUN_00015020(int param_1,undefined4 param_2,undefined4 param_3)

{
  int iVar1;
  uint uVar2;
  int iVar3;
  undefined4 *puVar4;
  int *piVar5;
  undefined4 uVar6;
  uint uVar7;
  int *piVar8;
  int *piVar9;
  char *__s2;
  undefined8 uVar10;
  undefined4 uStack_24;
  int local_20 [3];
  
  local_20[0] = param_1;
  local_20[1] = param_2;
  local_20[2] = param_3;
  if (*(uint *)(DAT_00015464 + 0x1502e) < 4) {
                    /* WARNING: Could not recover jumptable at 0x00015030. Too many branches */
                    /* WARNING: Treating indirect jump as call */
    uVar10 = (*(code *)(&switchD_00015030::switchdataD_00015034 +
                       (&switchD_00015030::switchdataD_00015034)[*(uint *)(DAT_00015464 + 0x1502e)])
             )();
    return uVar10;
  }
  if (*(uint *)(DAT_0001548c + 0x1532e) < 3) {
    iVar1 = FUN_0001a548(DAT_00015490 + 0x15334);
    uVar2 = FUN_0001a548(DAT_00015494 + 0x1533e);
    iVar3 = FUN_0001a548(DAT_00015498 + 0x15348);
    if (iVar1 != 0) {
      uVar7 = 1 - uVar2;
      if (1 < uVar2) {
        uVar7 = 0;
      }
      if (iVar3 == 0) {
        uVar7 = uVar7 & 1;
      }
      else {
        uVar7 = 0;
      }
      if (uVar7 == 0) {
        local_20[0] = iVar3;
        local_20[1] = uVar2;
        puVar4 = &uStack_24;
        piVar9 = (int *)0x0;
        for (iVar3 = 0; piVar9 == (int *)0x0 && iVar3 < 2; iVar3 = iVar3 + 1) {
          puVar4 = puVar4 + 1;
          piVar5 = (int *)*puVar4;
          piVar9 = piVar5;
          if (piVar5 != (int *)0x0) {
            piVar9 = (int *)0x0;
            for (piVar8 = piVar5 + -0x40; piVar9 == (int *)0x0 && piVar8 < piVar5;
                piVar8 = piVar8 + 1) {
              piVar9 = piVar8;
              if (*piVar8 != iVar1) {
                piVar9 = (int *)0x0;
              }
            }
          }
        }
        if (piVar9 == (int *)0x0) {
          FUN_0001858c(DAT_000154a0 + 0x153cc,0x27d);
          uVar6 = 0;
          goto LAB_00015426;
        }
        __s2 = (char *)(DAT_000154a4 + 0x153da);
        piVar5 = (int *)0x0;
        for (iVar1 = 0; piVar5 == (int *)0x0 && iVar1 < 0x10; iVar1 = iVar1 + 1) {
          piVar5 = (int *)piVar9[-2];
          if ((piVar5 != (int *)0x0) &&
             (iVar3 = strcmp((char *)piVar5,__s2), piVar5 = piVar9, iVar3 != 0)) {
            piVar5 = (int *)0x0;
          }
          piVar9 = piVar9 + -3;
        }
        if (piVar5 == (int *)0x0) {
          FUN_0001858c(DAT_000154a8 + 0x15416,0x284);
          uVar6 = 0;
          goto LAB_00015426;
        }
        *(int **)((int)&DAT_000154a0 + DAT_000154ac + 2) = piVar5;
        goto LAB_00015424;
      }
    }
    FUN_0001858c(DAT_0001549c + 0x1536a,0x274);
    uVar6 = 0;
  }
  else {
LAB_00015424:
    uVar6 = 1;
  }
LAB_00015426:
  return CONCAT44(local_20[0],uVar6);
}


// ===== FUN_000154c4 @ 000154c4 =====

undefined8 FUN_000154c4(undefined4 param_1,undefined4 param_2,undefined4 param_3,undefined4 param_4)

{
  int iVar1;
  uint uVar2;
  undefined1 local_1c;
  undefined1 local_1b;
  undefined2 uStack_1a;
  undefined4 local_18;
  undefined4 uStack_14;
  
  iVar1 = DAT_00015550;
  local_1c = (undefined1)param_2;
  local_1b = (undefined1)((uint)param_2 >> 8);
  uStack_1a = (undefined2)((uint)param_2 >> 0x10);
  local_18 = param_3;
  uStack_14 = param_4;
  if (*(int *)(DAT_00015550 + 0x154e0) - 8U < 3 || *(int *)(DAT_00015550 + 0x154e0) == 0xd) {
    memcpy(&local_18,(void *)(DAT_00015554 + 0x154ee),8);
    FUN_0001df48(*(int *)((int)&DAT_00015550 + iVar1) + -1,&local_18,8,1);
  }
  iVar1 = DAT_00015558;
  if (*(int *)(DAT_00015558 + 0x1551a) == 0x11) {
    for (uVar2 = *(uint *)(DAT_00015558 + 0x1557e); uVar2 < *(uint *)(iVar1 + 0x15582);
        uVar2 = uVar2 + 2) {
      local_1c = 0xc0;
      local_1b = 0x46;
      FUN_0001df48(uVar2,&local_1c,2,1);
    }
    local_18 = CONCAT22(local_18._2_2_,0x4620);
    FUN_0001df48(*(undefined4 *)(iVar1 + 0x1557e),&local_18,2,1);
    *(int *)(iVar1 + 0x1557e) = *(int *)(iVar1 + 0x1557e) + 2;
  }
  return CONCAT26(uStack_1a,CONCAT15(local_1b,CONCAT14(local_1c,param_1)));
}


// ===== FUN_0001555c @ 0001555c =====

undefined8 FUN_0001555c(undefined4 param_1,int param_2,undefined4 param_3)

{
  int iVar1;
  int iVar2;
  undefined4 uVar3;
  int iVar4;
  int local_14;
  undefined4 uStack_10;
  
  local_14 = param_2;
  uStack_10 = param_3;
  iVar2 = FUN_00015020();
  iVar1 = DAT_0001592c;
  if (iVar2 == 0) goto LAB_00015928;
  if (*(uint *)(DAT_0001592c + 0x15572) < 3) {
    uVar3 = FUN_0001a548(DAT_00015930 + 0x1557a);
    *(undefined4 *)(iVar1 + 0x15576) = uVar3;
    uVar3 = FUN_0001a548(DAT_00015934 + 0x15584);
    *(undefined4 *)(iVar1 + 0x155c6) = uVar3;
    uVar3 = FUN_0001a548(DAT_00015938 + 0x1558e);
    *(undefined4 *)(iVar1 + 0x155f6) = uVar3;
    uVar3 = FUN_0001a548(DAT_0001593c + 0x1559a);
    *(undefined4 *)(iVar1 + 0x155fa) = uVar3;
    uVar3 = FUN_0001a548(DAT_00015940 + 0x155a6);
    *(undefined4 *)(iVar1 + 0x155fe) = uVar3;
    uVar3 = FUN_0001a548(DAT_00015944 + 0x155b2);
    *(undefined4 *)(iVar1 + 0x15602) = uVar3;
    uVar3 = FUN_0001a548(DAT_00015948 + 0x155be);
    *(undefined4 *)(iVar1 + 0x155f2) = uVar3;
    uVar3 = FUN_0001a548(DAT_0001594c + 0x155ca);
    *(undefined4 *)(iVar1 + 0x15606) = uVar3;
    uVar3 = FUN_0001a548(DAT_00015950 + 0x155d6);
    *(undefined4 *)(iVar1 + 0x1560a) = uVar3;
    uVar3 = FUN_0001a548(DAT_00015954 + 0x155e2);
    *(undefined4 *)(iVar1 + 0x1560e) = uVar3;
    uVar3 = FUN_0001a548(DAT_00015958 + 0x155ee);
    iVar4 = *(int *)(iVar1 + 0x15572);
    *(undefined4 *)(iVar1 + 0x15612) = uVar3;
    iVar2 = DAT_00015984;
    if (iVar4 == 1) {
      uVar3 = FUN_0001a548(DAT_00015980 + 0x15684);
      *(undefined4 *)(iVar1 + 0x15616) = uVar3;
      iVar2 = iVar2 + 0x15690;
      uVar3 = FUN_0001a548(DAT_00015988 + 0x15692);
      *(undefined4 *)(iVar1 + 0x155ca) = uVar3;
      uVar3 = FUN_0001a548(DAT_0001598c + 0x1569c);
      *(undefined4 *)(iVar1 + 0x155d2) = uVar3;
      uVar3 = FUN_0001a548(DAT_00015990 + 0x156a6);
      *(undefined4 *)(iVar1 + 0x1561a) = uVar3;
      uVar3 = FUN_0001a548(DAT_00015994 + 0x156b2);
      *(undefined4 *)(iVar1 + 0x1561e) = uVar3;
      uVar3 = FUN_0001a548(DAT_00015998 + 0x156be);
      iVar4 = DAT_0001599c;
      *(undefined4 *)(iVar1 + 0x15622) = uVar3;
      FUN_000183f4(*(undefined4 *)(iVar1 + 0x1561e),4,iVar4 + 0x156ce,iVar1 + 0x15626);
      FUN_000183f4(*(undefined4 *)(iVar1 + 0x15622),4,DAT_000159a0 + 0x156e4,iVar1 + 0x1562a);
      *(undefined4 *)(iVar1 + 0x1562e) = *(undefined4 *)(iVar1 + 0x15606);
      FUN_000183c8(*(undefined4 *)(iVar1 + 0x155de),iVar2);
      uVar3 = *(undefined4 *)(iVar1 + 0x155e2);
LAB_00015778:
      FUN_000183c8(uVar3,iVar2);
    }
    else {
      if (iVar4 == 2) {
        uVar3 = FUN_0001a548(DAT_000159a4 + 0x15704);
        *(undefined4 *)(iVar1 + 0x15616) = uVar3;
        uVar3 = FUN_0001a548(DAT_000159a8 + 0x15710);
        *(undefined4 *)(iVar1 + 0x155ce) = uVar3;
        uVar3 = FUN_0001a548(DAT_000159ac + 0x1571a);
        *(undefined4 *)(iVar1 + 0x155d6) = uVar3;
        uVar3 = FUN_0001a548(DAT_000159b0 + 0x15724);
        *(undefined4 *)(iVar1 + 0x1561a) = uVar3;
        uVar3 = FUN_0001a548(DAT_000159b4 + 0x15730);
        *(undefined4 *)(iVar1 + 0x15632) = uVar3;
        uVar3 = FUN_0001a548(DAT_000159b8 + 0x1573c);
        *(undefined4 *)(iVar1 + 0x15636) = uVar3;
        FUN_000154c4();
        FUN_000183f4(*(undefined4 *)(iVar1 + 0x15632),4,DAT_000159bc + 0x15754,iVar1 + 0x1563a);
        FUN_000183f4(*(undefined4 *)(iVar1 + 0x15636),4,DAT_000159c0 + 0x15768,iVar1 + 0x1563e);
        iVar2 = DAT_000159c4;
        uVar3 = *(undefined4 *)(iVar1 + 0x155e6);
        *(undefined4 *)(iVar1 + 0x1562e) = *(undefined4 *)(iVar1 + 0x15606);
        iVar2 = iVar2 + 0x1577a;
        goto LAB_00015778;
      }
      if (iVar4 == 0) {
        uVar3 = FUN_0001a548(DAT_0001595c + 0x1560a);
        *(undefined4 *)(iVar1 + 0x15616) = uVar3;
        uVar3 = FUN_0001a548(DAT_00015960 + 0x15616);
        *(undefined4 *)(iVar1 + 0x155ca) = uVar3;
        uVar3 = FUN_0001a548(DAT_00015964 + 0x15620);
        *(undefined4 *)(iVar1 + 0x155d2) = uVar3;
        uVar3 = FUN_0001a548(DAT_00015968 + 0x1562a);
        *(undefined4 *)(iVar1 + 0x1561a) = uVar3;
        uVar3 = FUN_0001a548(DAT_0001596c + 0x15636);
        *(undefined4 *)(iVar1 + 0x1561e) = uVar3;
        uVar3 = FUN_0001a548(DAT_00015970 + 0x15642);
        iVar2 = DAT_00015974;
        *(undefined4 *)(iVar1 + 0x15622) = uVar3;
        FUN_000183f4(*(undefined4 *)(iVar1 + 0x1561e),4,iVar2 + 0x15652,iVar1 + 0x15626);
        FUN_000183f4(*(undefined4 *)(iVar1 + 0x15622),4,DAT_00015978 + 0x1566a,iVar1 + 0x1562a);
        iVar2 = DAT_0001597c;
        uVar3 = *(undefined4 *)(iVar1 + 0x155de);
        *(undefined4 *)(iVar1 + 0x1562e) = *(undefined4 *)(iVar1 + 0x15606);
        iVar2 = iVar2 + 0x1567c;
        goto LAB_00015778;
      }
    }
    iVar1 = DAT_000159c8;
    iVar2 = DAT_000159c8 + 0x15786;
    FUN_000183f4(*(undefined4 *)(DAT_000159c8 + 0x1580a),4,DAT_000159cc + 0x15790,
                 DAT_000159c8 + 0x1585a);
    FUN_000183f4(*(undefined4 *)(iVar1 + 0x15832),4,DAT_000159d0 + 0x157a2,iVar1 + 0x1585e);
    FUN_000183f4(*(undefined4 *)(iVar1 + 0x15822),4,DAT_000159d4 + 0x157b4,iVar1 + 0x15796);
    FUN_000183f4(*(undefined4 *)(iVar1 + 0x15826),4,DAT_000159d8 + 0x157c4,iVar2);
    FUN_000183f4(*(undefined4 *)(iVar1 + 0x1582a),4,DAT_000159dc + 0x157d6,iVar1 + 0x15862);
    *(undefined4 *)(iVar1 + 0x15866) = **(undefined4 **)(iVar1 + 0x15806);
    local_14 = DAT_000159e0 + 0x157ec;
    FUN_0001df48(*(undefined4 **)(iVar1 + 0x15806),&local_14,4,1);
  }
  else if (*(uint *)(DAT_0001592c + 0x15572) == 3) {
    uVar3 = FUN_0001a548(DAT_000159e4 + 0x15802);
    *(undefined4 *)(iVar1 + 0x155c6) = uVar3;
    uVar3 = FUN_0001a548(DAT_000159e8 + 0x1580c);
    *(undefined4 *)(iVar1 + 0x155f6) = uVar3;
    uVar3 = FUN_0001a548(DAT_000159ec + 0x15818);
    *(undefined4 *)(iVar1 + 0x15652) = uVar3;
    uVar3 = FUN_0001a548(DAT_000159f0 + 0x15824);
    *(undefined4 *)(iVar1 + 0x155fe) = uVar3;
    uVar3 = FUN_0001a548(DAT_000159f4 + 0x15830);
    *(undefined4 *)(iVar1 + 0x15616) = uVar3;
    uVar3 = FUN_0001a548(DAT_000159f8 + 0x1583c);
    *(undefined4 *)(iVar1 + 0x15606) = uVar3;
    uVar3 = FUN_0001a548(DAT_000159fc + 0x15848);
    *(undefined4 *)(iVar1 + 0x1560a) = uVar3;
    uVar3 = FUN_0001a548(DAT_00015a00 + 0x15854);
    *(undefined4 *)(iVar1 + 0x1561a) = uVar3;
    uVar3 = FUN_0001a548(DAT_00015a04 + 0x15860);
    *(undefined4 *)(iVar1 + 0x15656) = uVar3;
    uVar3 = FUN_0001a548(DAT_00015a08 + 0x1586c);
    *(undefined4 *)(iVar1 + 0x1565a) = uVar3;
    uVar3 = FUN_0001a548(DAT_00015a0c + 0x15878);
    *(undefined4 *)(iVar1 + 0x155ca) = uVar3;
    uVar3 = FUN_0001a548(DAT_00015a10 + 0x15882);
    *(undefined4 *)(iVar1 + 0x15622) = uVar3;
    uVar3 = FUN_0001a548(DAT_00015a14 + 0x1588e);
    *(undefined4 *)(iVar1 + 0x1557a) = uVar3;
    uVar3 = FUN_0001a548(DAT_00015a18 + 0x15898);
    *(undefined4 *)(iVar1 + 0x155da) = uVar3;
    uVar3 = FUN_0001a548(DAT_00015a1c + 0x158a2);
    iVar2 = DAT_00015a20;
    *(undefined4 *)(iVar1 + 0x1565e) = uVar3;
    FUN_00018494(*(undefined4 *)(iVar1 + 0x15622),4,iVar2 + 0x158b2,iVar1 + 0x1562a);
    iVar2 = DAT_00015a24;
    *(undefined4 *)(iVar1 + 0x1562e) = *(undefined4 *)(iVar1 + 0x15606);
    FUN_00018468(*(undefined4 *)(iVar1 + 0x155de),iVar2 + 0x158ca);
    FUN_00018494(*(undefined4 *)(iVar1 + 0x1565e),4,DAT_00015a28 + 0x158da,iVar1 + 0x15662);
    FUN_00018494(*(undefined4 *)(iVar1 + 0x1561a),4,DAT_00015a2c + 0x158ec,iVar1 + 0x15646);
    FUN_00018494(*(undefined4 *)(iVar1 + 0x1560a),4,DAT_00015a30 + 0x158fe,iVar1 + 0x1557e);
    FUN_00018494(*(undefined4 *)(iVar1 + 0x15656),4,DAT_00015a34 + 0x15910,iVar1 + 0x15666);
    FUN_00018494(*(undefined4 *)(iVar1 + 0x1565a),4,DAT_00015a38 + 0x15922,iVar1 + 0x1566a);
  }
  iVar2 = 1;
LAB_00015928:
  return CONCAT44(param_1,iVar2);
}


// ===== FUN_00015a3c @ 00015a3c =====

void FUN_00015a3c(void)

{
  int iVar1;
  uint uVar2;
  uint uVar3;
  int iVar4;
  uint uVar5;
  uint uVar6;
  undefined4 uVar7;
  uint uVar8;
  int iVar9;
  
  FUN_0001d74c();
  iVar9 = DAT_00015c60;
  FUN_0001858c(DAT_00015c5c + 0x15a4a);
  FUN_0001858c(DAT_00015c64 + 0x15a54);
  iVar1 = FUN_00019e48(iVar9 + 0x15a56,iVar9 + 0x15b52);
  if (iVar1 == 0) {
    iVar9 = DAT_00015c7c + 0x15ab0;
    goto LAB_00015c22;
  }
  FUN_0001858c(DAT_00015c68 + 0x15a6e,*(undefined4 *)(iVar9 + 0x15a56),
               *(undefined4 *)(iVar9 + 0x15b52));
  uVar2 = FUN_0001a548(DAT_00015c6c + 0x15a76);
  uVar3 = FUN_0001a548(DAT_00015c70 + 0x15a80);
  iVar1 = FUN_0001a548(DAT_00015c74 + 0x15a8a);
  iVar4 = FUN_0001a548(DAT_00015c78 + 0x15a94);
  uVar8 = uVar2;
  if (uVar2 != 0) {
    uVar8 = 1;
  }
  uVar6 = uVar3;
  if (uVar3 != 0) {
    uVar6 = 1;
  }
  if ((uVar6 & uVar8) == 0) {
LAB_00015aca:
    if (iVar1 == 0) {
      uVar5 = 0;
    }
    else {
      uVar5 = uVar8 & 1;
    }
    if (uVar5 == 0) {
LAB_00015b3c:
      if ((uVar6 & uVar8) == 0) {
LAB_00015b66:
        if ((uVar5 == 0) || (uVar2 != iVar1 + DAT_00015c54)) {
          if (iVar4 == 0) {
            uVar6 = 0;
          }
          else {
            uVar6 = uVar6 & 1;
          }
          if ((uVar6 == 0) || (iVar4 != uVar3 + DAT_00015c58)) goto LAB_00015b94;
          uVar7 = 0xe;
          iVar9 = DAT_00015ca8 + 0x15b94;
        }
        else {
          uVar7 = 0xd;
          iVar9 = DAT_00015ca4 + 0x15b78;
        }
      }
      else if (uVar2 == uVar3 + DAT_00015c50) {
        uVar7 = 0xb;
        iVar9 = DAT_00015c9c + 0x15b52;
      }
      else {
        if (uVar3 != uVar2 - 0x56f90) goto LAB_00015b66;
        uVar7 = 0xc;
        iVar9 = DAT_00015ca0 + 0x15b66;
      }
    }
    else {
      iVar9 = iVar1 - uVar2;
      if (iVar9 == DAT_00015c34) {
        uVar7 = 3;
        iVar9 = DAT_00015c80 + 0x15ae8;
      }
      else if (iVar9 == DAT_00015c38) {
        uVar7 = 5;
        iVar9 = DAT_00015c84 + 0x15af6;
      }
      else if (iVar9 == DAT_00015c3c) {
        uVar7 = 6;
        iVar9 = DAT_00015c88 + 0x15b04;
      }
      else if (iVar9 == DAT_00015c40) {
        uVar7 = 7;
        iVar9 = DAT_00015c8c + 0x15b12;
      }
      else if (iVar9 == DAT_00015c44) {
        uVar7 = 8;
        iVar9 = DAT_00015c90 + 0x15b20;
      }
      else if (iVar9 == DAT_00015c48) {
        uVar7 = 9;
        iVar9 = DAT_00015c94 + 0x15b2e;
      }
      else {
        if (iVar9 != DAT_00015c4c) goto LAB_00015b3c;
        uVar7 = 10;
        iVar9 = DAT_00015c98 + 0x15b3c;
      }
    }
    *(undefined4 *)(iVar9 + 0x14) = uVar7;
  }
  else {
    if (uVar2 == uVar3 + DAT_00015c2c) {
      uVar7 = 1;
    }
    else {
      if (uVar3 != uVar2 + DAT_00015c30) goto LAB_00015aca;
      uVar7 = 2;
    }
    *(undefined4 *)(iVar9 + 0x15a66) = uVar7;
  }
LAB_00015b94:
  if (*(int *)(DAT_00015cac + 0x15bae) == 0) {
    iVar9 = *(int *)(DAT_00015cac + 0x15b9e);
    if (iVar9 == 0) {
      uVar7 = 0xf;
    }
    else if (iVar9 == 1) {
      uVar7 = 0x10;
    }
    else if (iVar9 == 2) {
      uVar7 = 0x11;
    }
    else if (iVar9 == 3) {
      uVar7 = 0x12;
    }
    else {
      uVar7 = 0;
    }
    *(undefined4 *)(DAT_00015cb0 + 0x15bd6) = uVar7;
  }
  iVar9 = DAT_00015cb4;
  FUN_0001858c(DAT_00015cbc + 0x15bd2,
               *(undefined4 *)(DAT_00015cb8 + 0x15bd0 + *(int *)(DAT_00015cb4 + 0x15be0) * 4));
  if (*(int *)(iVar9 + 0x15bd0) == 3) {
    iVar9 = FUN_0001a548(DAT_00015cc0 + 0x15be4);
  }
  else {
    iVar9 = FUN_0001a548(DAT_00015cc4 + 0x15bee);
    iVar9 = iVar9 + -1;
  }
  FUN_00018398(iVar9,0x1fa0);
  iVar9 = FUN_0001555c();
  if (iVar9 == 0) {
    iVar9 = DAT_00015cd4 + 0x15c24;
  }
  else {
    FUN_0001858c(DAT_00015cc8 + 0x15c06);
    FUN_0001be2c();
    FUN_0001858c(DAT_00015ccc + 0x15c12);
    FUN_00019824();
    iVar9 = DAT_00015cd0 + 0x15c1e;
  }
LAB_00015c22:
  FUN_0001858c(iVar9);
  return;
}


// ===== FUN_00015cd8 @ 00015cd8 =====

void FUN_00015cd8(void)

{
  int iVar1;
  int iVar2;
  int iVar3;
  undefined4 in_r3;
  uint uVar4;
  int iVar5;
  bool bVar6;
  undefined8 uVar7;
  
  FUN_0001858c(DAT_00015d48 + 0x15ce0);
  iVar1 = DAT_00015d50;
  iVar2 = *(int *)(DAT_00015d4c + 0x15df4);
  iVar5 = DAT_00015d54 + 0x15cf8;
  if (*(int *)(DAT_00015d4c + 0x15df0) != iVar2) {
    *(int *)(DAT_00015d4c + 0x15df4) = *(int *)(DAT_00015d4c + 0x15df0);
  }
  uVar4 = 0;
  while( true ) {
    iVar3 = *(int *)(&UNK_00015d46 + iVar1) - *(int *)(iVar1 + 0x15d42);
    if ((uint)(iVar3 >> 2) <= uVar4) break;
    iVar3 = *(int *)(*(int *)(iVar1 + 0x15d42) + uVar4 * 4);
    bVar6 = *(int *)(iVar3 + 0x18) != -1;
    if (bVar6) {
      *(undefined4 *)(iVar3 + 0x1c) = 0;
    }
    else {
      FUN_0001858c(iVar5,*(undefined4 *)(iVar3 + 0x14));
      uVar7 = (**(code **)(iVar1 + 0x15d9e))(*(undefined4 *)(iVar3 + 0x28));
      iVar2 = (int)((ulonglong)uVar7 >> 0x20);
      *(int *)(iVar3 + 0x1c) = (int)uVar7;
    }
    *(bool *)(iVar3 + 0x2c) = bVar6;
    uVar4 = uVar4 + 1;
  }
  FUN_0001858c(DAT_00015d58 + 0x15d40,iVar2,iVar3,in_r3);
  return;
}


// ===== FUN_00015d5c @ 00015d5c =====

int FUN_00015d5c(int param_1)

{
  if (*(int *)(DAT_00015d70 + 0x15d66) != 2) {
    param_1 = *(int *)(DAT_00015d70 + 0x15dee) + param_1;
  }
  return param_1;
}


// ===== FUN_00015da4 @ 00015da4 =====

int FUN_00015da4(int param_1,char *param_2)

{
  size_t sVar1;
  uint uVar2;
  int iVar3;
  size_t __n;
  
  sVar1 = strlen(param_2);
  __n = *(int *)(param_1 + 0x10) - (int)*(void **)(param_1 + 0x14);
  if (__n == sVar1) {
    uVar2 = memcmp(*(void **)(param_1 + 0x14),param_2,__n);
    iVar3 = 1 - uVar2;
    if (1 < uVar2) {
      iVar3 = 0;
    }
    return iVar3;
  }
  return 0;
}


// ===== FUN_00015dd0 @ 00015dd0 =====

void FUN_00015dd0(void)

{
  if (*(uint *)(DAT_00015df8 + 0x15ddc) < 5) {
                    /* WARNING: Could not recover jumptable at 0x00015ddc. Too many branches */
                    /* WARNING: Treating indirect jump as call */
    (*(code *)(&switchD_00015ddc::switchdataD_00015de0 +
              (uint)(&switchD_00015ddc::switchdataD_00015de0)[*(uint *)(DAT_00015df8 + 0x15ddc)] * 2
              ))();
    return;
  }
  return;
}


// ===== FUN_00015f14 @ 00015f14 =====

int FUN_00015f14(int *param_1,uint param_2)

{
  uint extraout_r1;
  int iVar1;
  
  iVar1 = *param_1;
  if ((uint)(param_1[1] - iVar1 >> 3) <= param_2) {
    std::__stl_throw_out_of_range((char *)(DAT_00015f30 + 0x15f28));
    param_2 = extraout_r1;
  }
  return iVar1 + param_2 * 8;
}


// ===== FUN_00015f34 @ 00015f34 =====

void FUN_00015f34(int *param_1)

{
  int *piVar1;
  
  piVar1 = (int *)param_1[5];
  if ((piVar1 != param_1) && (piVar1 != (int *)0x0)) {
    std::__node_alloc::deallocate(piVar1,*param_1 - (int)piVar1);
    return;
  }
  return;
}


// ===== FUN_00015f48 @ 00015f48 =====

undefined4 FUN_00015f48(undefined4 param_1)

{
  FUN_00015f34();
  return param_1;
}


// ===== FUN_00015f54 @ 00015f54 =====

void FUN_00015f54(int *param_1)

{
  int *piVar1;
  
  piVar1 = (int *)param_1[9];
  if ((piVar1 != param_1) && (piVar1 != (int *)0x0)) {
    std::__node_alloc::deallocate(piVar1,*param_1 - (int)piVar1 & 0xfffffffe);
    return;
  }
  return;
}


// ===== FUN_00015f6c @ 00015f6c =====

void * FUN_00015f6c(int param_1,void *param_2,void *param_3)

{
  int iVar1;
  
  if (param_2 != param_3) {
    iVar1 = (*(int *)(param_1 + 0x20) - (int)param_3 >> 1) + 1;
    if (iVar1 != 0) {
      memmove(param_2,param_3,iVar1 * 2);
    }
    *(uint *)(param_1 + 0x20) =
         *(int *)(param_1 + 0x20) - ((int)param_3 - (int)param_2 & 0xfffffffeU);
  }
  return param_2;
}


// ===== FUN_00015f9c @ 00015f9c =====

int FUN_00015f9c(int param_1,uint param_2,uint param_3)

{
  int iVar1;
  uint uVar2;
  uint uVar3;
  undefined8 uVar4;
  
  iVar1 = *(int *)(param_1 + 0x24);
  uVar3 = *(int *)(param_1 + 0x20) - iVar1 >> 1;
  uVar2 = param_2;
  if (uVar3 < param_2) {
    uVar4 = std::__stl_throw_out_of_range((char *)(DAT_00015fd4 + 0x15fb4));
    param_2 = (uint)((ulonglong)uVar4 >> 0x20);
    iVar1 = (int)uVar4;
  }
  uVar3 = uVar3 - uVar2;
  if (param_3 < uVar3) {
    uVar3 = param_3;
  }
  FUN_00015f6c(param_1,iVar1 + param_2 * 2,iVar1 + (uVar2 + uVar3) * 2);
  return param_1;
}


// ===== FUN_00015fd8 @ 00015fd8 =====

void FUN_00015fd8(int *param_1,uint param_2)

{
  int iVar1;
  uint local_c;
  
  local_c = param_2;
  if (param_2 == 0) {
    std::__stl_throw_length_error((char *)(DAT_00016004 + 0x15ffe));
  }
  else if (0x10 < param_2) {
    iVar1 = std::__node_alloc::allocate(&local_c);
    param_1[5] = iVar1;
    param_1[4] = iVar1;
    *param_1 = iVar1 + local_c;
  }
  return;
}


// ===== FUN_00016008 @ 00016008 =====

int FUN_00016008(int param_1)

{
  *(int *)(param_1 + 0x10) = param_1;
  *(int *)(param_1 + 0x14) = param_1;
  FUN_00015fd8(param_1,0x10);
  **(undefined1 **)(param_1 + 0x10) = 0;
  return param_1;
}


// ===== FUN_00016020 @ 00016020 =====

void FUN_00016020(int param_1,void *param_2,void *param_3,undefined4 param_4)

{
  undefined1 *__dest;
  void *pvVar1;
  size_t __n;
  
  __n = (int)param_3 - (int)param_2;
  FUN_00015fd8(param_1,__n + 1,param_3,param_4,param_4);
  __dest = *(undefined1 **)(param_1 + 0x14);
  if (param_3 != param_2) {
    pvVar1 = memcpy(__dest,param_2,__n);
    __dest = (undefined1 *)((int)pvVar1 + __n);
  }
  *(undefined1 **)(param_1 + 0x10) = __dest;
  *__dest = 0;
  return;
}


// ===== FUN_00016048 @ 00016048 =====

int FUN_00016048(int param_1,int param_2)

{
  *(int *)(param_1 + 0x10) = param_1;
  *(int *)(param_1 + 0x14) = param_1;
  FUN_00016020(param_1,*(undefined4 *)(param_2 + 0x14),*(undefined4 *)(param_2 + 0x10));
  return param_1;
}


// ===== FUN_0001605e @ 0001605e =====

int FUN_0001605e(int param_1,char *param_2)

{
  size_t sVar1;
  
  *(int *)(param_1 + 0x10) = param_1;
  *(int *)(param_1 + 0x14) = param_1;
  sVar1 = strlen(param_2);
  FUN_00016020(param_1,param_2,param_2 + sVar1);
  return param_1;
}


// ===== FUN_0001607c @ 0001607c =====

undefined4 FUN_0001607c(undefined4 param_1)

{
  char *pcVar1;
  undefined4 uVar2;
  char acStack_410 [1028];
  
  pcVar1 = getenv((char *)(DAT_000160e0 + 0x1608c));
  if (*(uint *)(DAT_000160e4 + 0x1609a) < 5) {
                    /* WARNING: Could not recover jumptable at 0x0001609a. Too many branches */
                    /* WARNING: Treating indirect jump as call */
    uVar2 = (*(code *)(&switchD_0001609a::switchdataD_0001609e +
                      (uint)(&switchD_0001609a::switchdataD_0001609e)
                            [*(uint *)(DAT_000160e4 + 0x1609a)] * 2))();
    return uVar2;
  }
  sprintf(acStack_410,(char *)(DAT_000160fc + 0x160ca),pcVar1);
  FUN_0001605e(param_1,acStack_410);
  return param_1;
}


// ===== FUN_00016100 @ 00016100 =====

uint FUN_00016100(byte *param_1,int param_2)

{
  size_t sVar1;
  uint uVar2;
  uint uVar3;
  undefined1 auStack_28 [24];
  
  uVar2 = 1 - *(uint *)(DAT_00016168 + 0x1621c);
  if (1 < *(uint *)(DAT_00016168 + 0x1621c)) {
    uVar2 = 0;
  }
  if (param_1 == (byte *)0x0) {
    uVar2 = uVar2 | 1;
  }
  uVar3 = 0;
  if ((uVar2 == 0) && (uVar3 = (uint)*param_1, uVar3 != 0)) {
    if ((*(int *)(DAT_00016168 + 0x16110) == 0) && (sVar1 = strlen((char *)param_1), 7 < sVar1)) {
      return 0;
    }
    if (param_2 != 0) {
      FUN_0001605e(auStack_28,param_1);
      uVar2 = FUN_00019324(auStack_28);
      FUN_00015f34(auStack_28);
      if (uVar2 != 0) {
        return uVar2;
      }
    }
    uVar3 = (**(code **)(DAT_0001616c + 0x1622e))(*(undefined4 *)(DAT_0001616c + 0x16266),param_1);
  }
  return uVar3;
}


// ===== FUN_00016170 @ 00016170 =====

int FUN_00016170(undefined4 param_1,undefined4 param_2)

{
  int iVar1;
  int iVar2;
  undefined1 auStack_30 [28];
  
  iVar1 = DAT_000161a8;
  *(undefined4 *)(DAT_000161a8 + 0x1628c) = param_1;
  FUN_0001605e(auStack_30);
  iVar2 = FUN_00019324(auStack_30);
  FUN_00015f34(auStack_30);
  if (iVar2 == 0) {
    iVar2 = (**(code **)(iVar1 + 0x16254))(param_1,param_2);
  }
  return iVar2;
}


// ===== FUN_000161ac @ 000161ac =====

uint FUN_000161ac(int *param_1,uint param_2)

{
  uint extraout_r1;
  uint uVar1;
  
  uVar1 = param_1[1] - *param_1 >> 2;
  if (0x3fffffff - uVar1 < param_2) {
    std::__stl_throw_length_error((char *)(DAT_000161e4 + 0x161c6));
    param_2 = extraout_r1;
  }
  if (uVar1 < param_2) {
    param_2 = uVar1 + param_2;
  }
  else {
    param_2 = uVar1 * 2;
  }
  if (0x3fffffff < param_2) {
    return 0x3fffffff;
  }
  if (param_2 < uVar1) {
    param_2 = 0x3fffffff;
  }
  return param_2;
}


// ===== FUN_000161e8 @ 000161e8 =====

void FUN_000161e8(undefined4 *param_1,void *param_2,undefined4 *param_3,undefined4 param_4,
                 int param_5,char param_6)

{
  undefined4 *puVar1;
  undefined4 *__dest;
  void *pvVar2;
  undefined4 *puVar3;
  int iVar4;
  size_t sVar5;
  undefined4 *puVar6;
  void *local_24;
  
  local_24 = param_2;
  puVar1 = (undefined4 *)FUN_000161ac(param_1,param_5,param_3,param_4,param_1);
  if ((undefined4 *)0x3fffffff < puVar1) {
    puts((char *)(DAT_00016290 + 0x1620a));
                    /* WARNING: Subroutine does not return */
    abort();
  }
  __dest = puVar1;
  if (puVar1 != (undefined4 *)0x0) {
    local_24 = (void *)((int)puVar1 << 2);
    __dest = (undefined4 *)std::__node_alloc::allocate((uint *)&local_24);
    puVar1 = (undefined4 *)((uint)local_24 >> 2);
  }
  sVar5 = (int)param_2 - (int)*param_1;
  puVar3 = __dest;
  iVar4 = param_5;
  puVar6 = __dest;
  if (sVar5 != 0) {
    pvVar2 = memmove(__dest,(void *)*param_1,sVar5);
    puVar3 = (undefined4 *)(sVar5 + (int)pvVar2);
    puVar6 = (undefined4 *)(sVar5 + (int)pvVar2);
  }
  for (; iVar4 != 0; iVar4 = iVar4 + -1) {
    *puVar3 = *param_3;
    puVar3 = puVar3 + 1;
  }
  puVar6 = puVar6 + param_5;
  if ((param_6 == '\0') && (sVar5 = param_1[1] - (int)param_2, sVar5 != 0)) {
    pvVar2 = memmove(puVar6,param_2,sVar5);
    puVar6 = (undefined4 *)((int)pvVar2 + sVar5);
  }
  pvVar2 = (void *)*param_1;
  if (pvVar2 != (void *)0x0) {
    std::__node_alloc::deallocate(pvVar2,param_1[2] - (int)pvVar2 & 0xfffffffc);
  }
  *param_1 = __dest;
  param_1[1] = puVar6;
  param_1[2] = __dest + (int)puVar1;
  return;
}


// ===== FUN_00016294 @ 00016294 =====

uint FUN_00016294(int param_1,uint param_2)

{
  uint uVar1;
  uint uVar2;
  
  uVar2 = *(int *)(param_1 + 0x10) - *(int *)(param_1 + 0x14);
  uVar1 = FUN_00014e10();
  if (uVar1 - uVar2 < param_2) {
    uVar1 = std::__stl_throw_length_error((char *)(DAT_000162c8 + 0x162ae));
  }
  if (uVar2 < param_2) {
    param_2 = uVar2 + 1 + param_2;
  }
  else {
    param_2 = uVar2 + 1 + uVar2;
  }
  if ((param_2 <= uVar1) && (uVar2 <= param_2)) {
    uVar1 = param_2;
  }
  return uVar1;
}


// ===== FUN_000162cc @ 000162cc =====

undefined4 * FUN_000162cc(undefined4 *param_1,undefined1 *param_2,undefined1 *param_3)

{
  undefined1 *puVar1;
  undefined1 *puVar2;
  undefined1 *puVar3;
  undefined1 *puVar4;
  int iVar5;
  uint uVar6;
  int iVar7;
  int iVar8;
  uint uVar9;
  undefined1 *local_1c;
  
  if (param_2 != param_3) {
    uVar9 = (int)param_3 - (int)param_2;
    puVar3 = param_2;
    if ((undefined4 *)param_1[5] != param_1) {
      puVar3 = (undefined1 *)*param_1;
    }
    if ((undefined4 *)param_1[5] != param_1) {
      uVar6 = (int)puVar3 - param_1[4];
    }
    else {
      uVar6 = (int)param_1 + (0x10 - param_1[4]);
    }
    if (uVar9 < uVar6) {
      iVar5 = param_1[4];
      iVar8 = 0;
      for (iVar7 = (int)param_3 - (int)(param_2 + 1); iVar8 = iVar8 + 1, 0 < iVar7;
          iVar7 = iVar7 + -1) {
        *(undefined1 *)(iVar5 + iVar8) = param_2[iVar8];
      }
      *(undefined1 *)(param_1[4] + uVar9) = 0;
      *(undefined1 *)param_1[4] = *param_2;
      param_1[4] = param_1[4] + uVar9;
    }
    else {
      local_1c = param_2;
      puVar1 = (undefined1 *)FUN_00016294(param_1,uVar9,param_3,uVar6,param_1);
      puVar3 = puVar1;
      if (puVar1 != (undefined1 *)0x0) {
        local_1c = puVar1;
        puVar1 = (undefined1 *)std::__node_alloc::allocate((uint *)&local_1c);
        puVar3 = local_1c;
      }
      iVar7 = param_1[4] - (int)param_1[5];
      puVar2 = (undefined1 *)param_1[5];
      puVar4 = puVar1;
      for (iVar5 = iVar7; 0 < iVar5; iVar5 = iVar5 + -1) {
        *puVar4 = *puVar2;
        puVar2 = puVar2 + 1;
        puVar4 = puVar4 + 1;
      }
      puVar2 = puVar1;
      uVar6 = uVar9;
      puVar4 = puVar1;
      if (-1 < iVar7) {
        puVar2 = puVar1 + iVar7;
        puVar4 = puVar1 + iVar7;
      }
      for (; 0 < (int)uVar6; uVar6 = uVar6 - 1) {
        *puVar2 = *param_2;
        puVar2 = puVar2 + 1;
        param_2 = param_2 + 1;
      }
      uVar9 = uVar9 & ~((int)uVar9 >> 0x1f);
      puVar4[uVar9] = 0;
      FUN_00015f34(param_1);
      *param_1 = puVar1 + (int)puVar3;
      param_1[4] = puVar4 + uVar9;
      param_1[5] = puVar1;
    }
  }
  return param_1;
}


// ===== FUN_00016390 @ 00016390 =====

int FUN_00016390(int param_1,void *param_2,int param_3,undefined4 param_4)

{
  void *__dest;
  size_t __n;
  undefined1 *puVar1;
  undefined1 *puVar2;
  size_t __n_00;
  
  __n_00 = param_3 - (int)param_2;
  __dest = *(void **)(param_1 + 0x14);
  __n = *(int *)(param_1 + 0x10) - (int)__dest;
  if (__n < __n_00) {
    if (__n != 0) {
      memmove(__dest,param_2,__n);
    }
    FUN_000162cc(param_1,(int)param_2 + (*(int *)(param_1 + 0x10) - *(int *)(param_1 + 0x14)),
                 param_3,*(int *)(param_1 + 0x14),param_4);
  }
  else {
    if (__n_00 != 0) {
      memmove(__dest,param_2,__n_00);
    }
    puVar2 = *(undefined1 **)(param_1 + 0x10);
    puVar1 = (undefined1 *)(*(int *)(param_1 + 0x14) + __n_00);
    if (puVar1 != puVar2) {
      *(undefined1 *)(*(int *)(param_1 + 0x14) + __n_00) = *puVar2;
      *(undefined1 **)(param_1 + 0x10) = puVar1 + (*(int *)(param_1 + 0x10) - (int)puVar2);
    }
  }
  return param_1;
}


// ===== FUN_000163e0 @ 000163e0 =====

void FUN_000163e0(void *param_1,void *param_2,uint param_3,int param_4,undefined4 param_5)

{
  int iVar1;
  int iVar2;
  void *pvVar3;
  int iVar4;
  undefined4 *puVar5;
  int iVar6;
  undefined4 *puVar7;
  undefined4 uVar8;
  void *__dest;
  bool bVar9;
  undefined1 auStack_48 [4];
  void *local_44;
  int local_40;
  int iStack_3c;
  undefined1 auStack_38 [28];
  
  if (((*(int *)(DAT_000164cc + 0x163f4) - 3U < 2) && (7 < param_3)) &&
     (memcpy(&local_40,param_2,8), local_40 == 0 && iStack_3c == 0)) {
    param_2 = (void *)((int)param_2 + 8);
    param_3 = param_3 - 8;
  }
  __dest = (void *)(DAT_000164d0 + 0x16538 + *(int *)(DAT_000164d0 + 0x16534));
  *(uint *)(DAT_000164d0 + 0x16534) = param_3 + *(int *)(DAT_000164d0 + 0x16534);
  memcpy(__dest,param_2,param_3);
  pvVar3 = operator_new(0xb0);
  FUN_00016008();
  *(undefined4 *)((int)pvVar3 + 0x1c) = 0;
  *(undefined4 *)((int)pvVar3 + 0x20) = 0;
  *(undefined4 *)((int)pvVar3 + 0x28) = 0;
  uVar8 = param_5;
  if (param_4 == 0) {
    uVar8 = 0xffffffff;
  }
  *(undefined4 *)((int)pvVar3 + 0x18) = uVar8;
  local_44 = pvVar3;
  if (param_1 != pvVar3) {
    FUN_00016390(pvVar3,*(undefined4 *)((int)param_1 + 0x14),*(undefined4 *)((int)param_1 + 0x10));
  }
  iVar2 = DAT_000164d8;
  iVar1 = DAT_000164d4;
  iVar6 = DAT_000164d4 + 0x16470;
  iVar4 = *(int *)(DAT_000164d4 + 0x16474);
  *(void **)((int)local_44 + 0x20) = __dest;
  bVar9 = iVar4 != 2;
  if (bVar9) {
    iVar6 = *(int *)(iVar1 + 0x164fc);
  }
  puVar5 = *(undefined4 **)(iVar2 + 0x164c4);
  *(uint *)((int)local_44 + 0x24) = param_3;
  if (bVar9) {
    __dest = (void *)((int)__dest - iVar6);
  }
  puVar7 = *(undefined4 **)(iVar2 + 0x164c8);
  *(void **)((int)local_44 + 0x28) = __dest;
  if (puVar5 == puVar7) {
    FUN_000161e8(iVar2 + 0x164c0,puVar5,&local_44,auStack_48,1,1);
  }
  else {
    *puVar5 = local_44;
    *(int *)(iVar2 + 0x164c4) = *(int *)(iVar2 + 0x164c4) + 4;
  }
  if (param_4 != 0) {
    FUN_00016048(auStack_38,param_1);
    FUN_00019394(param_5,auStack_38);
    FUN_00015f34(auStack_38);
  }
  return;
}


// ===== FUN_000164dc @ 000164dc =====

void FUN_000164dc(int *param_1,undefined4 param_2)

{
  char cVar1;
  int iVar2;
  undefined4 uVar3;
  undefined4 uVar4;
  char *pcVar5;
  size_t sVar6;
  undefined4 uVar7;
  undefined4 uVar8;
  int iVar9;
  char local_59;
  undefined1 auStack_58 [24];
  undefined1 auStack_40 [28];
  
  iVar2 = DAT_000166fc;
  cVar1 = *(char *)(DAT_000166f8 + 0x17312);
  if (cVar1 == '\0') {
    *(undefined1 *)(DAT_000166f8 + 0x17312) = 1;
    FUN_0001858c(iVar2 + 0x16500);
    uVar3 = (**(code **)(*param_1 + 0x7c))(param_1,param_2);
    iVar9 = DAT_00016700 + 0x1651a;
    uVar4 = (**(code **)(*param_1 + 0x84))(param_1,uVar3,DAT_00016704 + 0x16520,iVar9);
    uVar4 = FUN_00014e20(param_1,param_2,uVar4);
    local_59 = cVar1;
    pcVar5 = (char *)(**(code **)(*param_1 + 0x2a4))(param_1,uVar4,&local_59);
    iVar2 = DAT_0001670c;
    FUN_0001858c(DAT_00016708 + 0x16558,pcVar5);
    sVar6 = strlen(pcVar5);
    FUN_00016390(iVar2 + 0x1657c,pcVar5,pcVar5 + sVar6);
    uVar7 = (**(code **)(*param_1 + 0x84))
                      (param_1,uVar3,DAT_00016710 + 0x1657e,DAT_00016714 + 0x16580);
    uVar7 = FUN_00014e20(param_1,param_2,uVar7);
    uVar8 = (**(code **)(*param_1 + 0x7c))(param_1,uVar7);
    uVar8 = (**(code **)(*param_1 + 0x84))
                      (param_1,uVar8,DAT_00016718 + 0x165a6,DAT_0001671c + 0x165a8);
    uVar4 = FUN_00014e20(param_1,uVar7,uVar8,uVar4,0);
    uVar7 = (**(code **)(*param_1 + 0x7c))(param_1,uVar4);
    uVar8 = (**(code **)(*param_1 + 0x178))
                      (param_1,uVar7,DAT_00016720 + 0x165dc,DAT_00016724 + 0x165e4);
    uVar8 = (**(code **)(*param_1 + 0x17c))(param_1,uVar4,uVar8);
    local_59 = cVar1;
    pcVar5 = (char *)(**(code **)(*param_1 + 0x2a4))(param_1,uVar8,&local_59);
    FUN_0001858c(DAT_00016728 + 0x16610,pcVar5);
    sVar6 = strlen(pcVar5);
    FUN_00016390(iVar2 + 0x16594,pcVar5,pcVar5 + sVar6);
    uVar7 = (**(code **)(*param_1 + 0x178))
                      (param_1,uVar7,DAT_0001672c + 0x16638,DAT_00016730 + 0x1663c);
    uVar4 = (**(code **)(*param_1 + 400))(param_1,uVar4,uVar7);
    *(undefined4 *)(iVar2 + 0x165ac) = uVar4;
    FUN_0001858c(DAT_00016734 + 0x16656,uVar4);
    uVar3 = (**(code **)(*param_1 + 0x84))
                      (param_1,uVar3,DAT_00016738 + 0x16666,DAT_0001673c + 0x16668);
    uVar4 = (**(code **)(*param_1 + 0x29c))(param_1,DAT_00016740 + 0x1667a);
    uVar3 = FUN_00014e20(param_1,param_2,uVar3,uVar4,0);
    uVar4 = (**(code **)(*param_1 + 0x7c))(param_1,uVar3);
    uVar4 = (**(code **)(*param_1 + 0x84))(param_1,uVar4,DAT_00016744 + 0x166a4,iVar9);
    uVar3 = FUN_00014e20(param_1,uVar3,uVar4);
    local_59 = cVar1;
    uVar3 = (**(code **)(*param_1 + 0x2a4))(param_1,uVar3,&local_59);
    FUN_0001858c(DAT_00016748 + 0x166ce,uVar3);
    FUN_0001607c(auStack_58);
    FUN_0001605e(auStack_40,uVar3);
    FUN_0001c724(auStack_58,auStack_40);
    FUN_00015f34(auStack_40);
    FUN_00015f34(auStack_58);
  }
  return;
}


// ===== FUN_0001674c @ 0001674c =====

void FUN_0001674c(undefined4 param_1,char *param_2,undefined4 param_3)

{
  int iVar1;
  int iVar2;
  undefined4 uVar3;
  
  iVar1 = DAT_000167bc;
  (**(code **)(DAT_000167b8 + 0x16854))();
  if (((*(char *)(iVar1 + 0x17586) == '\0') && (param_2 != (char *)0x0)) &&
     (iVar2 = strcmp(param_2,(char *)(DAT_000167c0 + 0x16774)), iVar2 == 0)) {
    if (-1 < *(int *)(iVar1 + 0x1758a) << 0x1f) {
      iVar2 = FUN_0001e1e4(iVar1 + 0x1758a);
      if (iVar2 != 0) {
        uVar3 = FUN_0001a548(DAT_000167c4 + 0x16794);
        *(undefined4 *)(iVar1 + 0x1758e) = uVar3;
        FUN_0001e24c(iVar1 + 0x1758a);
      }
    }
    uVar3 = (**(code **)((int)&USHORT_000175d6 + DAT_000167c8))();
    FUN_000164dc(uVar3,param_3);
    return;
  }
  return;
}


// ===== FUN_000167cc @ 000167cc =====

void FUN_000167cc(undefined4 param_1,undefined4 param_2,undefined4 param_3)

{
  if (*(char *)((int)&USHORT_00017600 + DAT_000167f4) == '\0') {
    FUN_000164dc();
  }
  (**(code **)(DAT_000167f8 + 0x168cc))(param_1,param_2,param_3);
  return;
}


// ===== FUN_000167fc @ 000167fc =====

undefined8 FUN_000167fc(int param_1,int param_2,undefined4 param_3)

{
  int iVar1;
  byte *pbVar2;
  uint uVar3;
  undefined4 uVar4;
  undefined4 uVar5;
  
  iVar1 = FUN_00015dd0(0x10,0x10,0x14,0x18,0x10,param_2,param_3);
  pbVar2 = (byte *)FUN_00015d5c(*(undefined4 *)(param_1 + iVar1));
  uVar5 = 0x6b;
  uVar3 = FUN_00015dd0(0xe,0xe,0xe);
  if (*pbVar2 == uVar3) {
    if (*(undefined1 **)(param_2 + 0x14) != *(undefined1 **)(param_2 + 0x10)) {
      **(undefined1 **)(param_2 + 0x14) = 0;
      *(undefined4 *)(param_2 + 0x10) = *(undefined4 *)(param_2 + 0x14);
    }
    FUN_000162cc(param_2,pbVar2 + 2,pbVar2 + 2 + pbVar2[1]);
    uVar4 = 1;
    *(uint *)(param_1 + iVar1) = *(int *)(param_1 + iVar1) + pbVar2[1] + 2;
  }
  else {
    uVar4 = 0;
  }
  return CONCAT44(uVar5,uVar4);
}


// ===== FUN_0001685c @ 0001685c =====

undefined8 FUN_0001685c(int param_1,int param_2,undefined4 param_3)

{
  int iVar1;
  char *pcVar2;
  size_t sVar3;
  undefined4 uVar4;
  int iVar5;
  undefined4 uVar6;
  
  uVar6 = 0x10;
  iVar1 = FUN_00015dd0(0x10,0x10,0x14,0x18,0x10,param_2,param_3);
  pcVar2 = (char *)FUN_00015d5c(*(undefined4 *)(param_1 + iVar1));
  if (*(undefined1 **)(param_2 + 0x14) != *(undefined1 **)(param_2 + 0x10)) {
    **(undefined1 **)(param_2 + 0x14) = 0;
    *(undefined4 *)(param_2 + 0x10) = *(undefined4 *)(param_2 + 0x14);
  }
  if (*(int *)(DAT_000168d8 + 0x16894) == 4) {
    uVar4 = 0;
    if (*pcVar2 != '\n') goto LAB_000168d4;
    pcVar2 = pcVar2 + 1;
    sVar3 = strlen(pcVar2);
    FUN_000162cc(param_2,pcVar2,pcVar2 + sVar3);
    iVar5 = *(int *)(param_1 + iVar1) + (*(int *)(param_2 + 0x10) - *(int *)(param_2 + 0x14)) + 2;
  }
  else {
    sVar3 = strlen(pcVar2);
    FUN_000162cc(param_2,pcVar2,pcVar2 + sVar3);
    iVar5 = *(int *)(param_1 + iVar1) + 8;
  }
  *(int *)(param_1 + iVar1) = iVar5;
  uVar4 = 1;
LAB_000168d4:
  return CONCAT44(uVar6,uVar4);
}


// ===== FUN_000168dc @ 000168dc =====

int FUN_000168dc(int param_1,int param_2,int param_3)

{
  int iVar1;
  int iVar2;
  int iVar3;
  int iVar4;
  
  iVar3 = *(int *)(param_2 + 0x14);
  iVar1 = *(int *)(param_2 + 0x10);
  iVar2 = *(int *)(param_3 + 0x10);
  iVar4 = *(int *)(param_3 + 0x14);
  *(int *)(param_1 + 0x10) = param_1;
  *(int *)(param_1 + 0x14) = param_1;
  FUN_00015fd8(param_1,(iVar1 - iVar3) + (iVar2 - iVar4) + 1);
  **(undefined1 **)(param_1 + 0x10) = 0;
  FUN_000162cc(param_1,*(undefined4 *)(param_2 + 0x14),*(undefined4 *)(param_2 + 0x10));
  FUN_000162cc(param_1,*(undefined4 *)(param_3 + 0x14),*(undefined4 *)(param_3 + 0x10));
  return param_1;
}


// ===== FUN_0001691c @ 0001691c =====

undefined4 FUN_0001691c(uint param_1,undefined4 *param_2,char *param_3,uint param_4)

{
  FILE *pFVar1;
  undefined4 *puVar2;
  undefined4 *__s;
  undefined4 uVar3;
  uint uVar4;
  undefined1 auStack_78 [20];
  char *local_64;
  undefined1 auStack_60 [24];
  undefined1 auStack_48 [24];
  undefined1 auStack_30 [24];
  
  if ((param_3 != (char *)0x0) && (*param_3 != '\0')) {
    uVar4 = 1 - param_1;
    if (1 < param_1) {
      uVar4 = 0;
    }
    if (*param_3 == '.') {
      uVar4 = 0;
    }
    else {
      uVar4 = uVar4 & 1;
    }
    if (uVar4 != 0) {
      uVar4 = 1 - param_4;
      if (1 < param_4) {
        uVar4 = 0;
      }
      if (param_4 == 3) {
        uVar4 = uVar4 | 1;
      }
      if (uVar4 != 0) {
        FUN_0001607c(auStack_60);
        FUN_0001605e(auStack_48,param_3);
        FUN_0001da8e(auStack_30,auStack_48,0);
        FUN_000168dc(auStack_78,auStack_60,auStack_30);
        FUN_00015f34(auStack_30);
        FUN_00015f34(auStack_48);
        FUN_00015f34(auStack_60);
        pFVar1 = fopen(local_64,(char *)(DAT_00016a00 + 0x1699c));
        if (pFVar1 != (FILE *)0x0) {
          FUN_0001858c(DAT_00016a04 + 0x169ac,param_3,local_64);
          puVar2 = (undefined4 *)malloc(8);
          *puVar2 = 1;
          puVar2[1] = pFVar1;
          __s = (undefined4 *)malloc(0x20);
          memset(__s,0,0x20);
          *__s = puVar2;
          __s[6] = 0xffffffff;
          *param_2 = __s;
          FUN_00015f34(auStack_78);
          return 0;
        }
        FUN_00015f34(auStack_78);
      }
    }
  }
  uVar3 = (**(code **)(DAT_00016a08 + 0x16acc))(param_1,param_2,param_3,param_4);
  return uVar3;
}


// ===== FUN_00016a0c @ 00016a0c =====

undefined4 FUN_00016a0c(uint param_1,char *param_2,undefined4 param_3)

{
  int iVar1;
  FILE *pFVar2;
  int iVar3;
  undefined4 uVar4;
  undefined4 *__s;
  uint uVar5;
  int iVar6;
  undefined1 auStack_78 [20];
  char *local_64;
  undefined1 auStack_60 [24];
  undefined1 auStack_48 [24];
  undefined1 auStack_30 [28];
  
  uVar5 = param_1;
  if (param_1 != 0) {
    uVar5 = 1;
  }
  if (param_2 == (char *)0x0) {
    uVar5 = 0;
  }
  else {
    uVar5 = uVar5 & 1;
  }
  if ((uVar5 != 0) && (*param_2 == 'r')) {
    FUN_0001607c(auStack_60);
    FUN_0001605e(auStack_48,param_1);
    FUN_0001da8e(auStack_30,auStack_48,0);
    FUN_000168dc(auStack_78,auStack_60,auStack_30);
    FUN_00015f34(auStack_30);
    FUN_00015f34(auStack_48);
    FUN_00015f34(auStack_60);
    pFVar2 = fopen(local_64,(char *)(DAT_00016b58 + 0x16a70));
    iVar1 = DAT_00016b60;
    if (pFVar2 != (FILE *)0x0) {
      FUN_0001858c(DAT_00016b5c + 0x16a84,param_1,local_64);
      if (-1 < *(int *)(iVar1 + 0x178ba) << 0x1f) {
        iVar3 = FUN_0001e1e4(iVar1 + 0x178ba);
        if (iVar3 != 0) {
          uVar4 = FUN_0001a548(DAT_00016b64 + 0x16aa4);
          *(undefined4 *)(iVar1 + 0x178be) = uVar4;
          FUN_0001e24c(iVar1 + 0x178ba);
        }
      }
      iVar1 = DAT_00016b68;
      if (-1 < *(int *)(DAT_00016b68 + 0x178f2) << 0x1f) {
        iVar6 = DAT_00016b68 + 0x178f2;
        iVar3 = FUN_0001e1e4(iVar6);
        if (iVar3 != 0) {
          uVar4 = FUN_0001a548(DAT_00016b6c + 0x16ad0);
          *(undefined4 *)(iVar1 + 0x178f6) = uVar4;
          FUN_0001e24c(iVar6);
        }
      }
      iVar1 = DAT_00016b70;
      if (-1 < *(int *)(DAT_00016b70 + 0x17926) << 0x1f) {
        iVar6 = DAT_00016b70 + 0x17926;
        iVar3 = FUN_0001e1e4(iVar6);
        if (iVar3 != 0) {
          uVar4 = FUN_0001a548(DAT_00016b74 + 0x16afc);
          *(undefined4 *)(iVar1 + 0x1792a) = uVar4;
          FUN_0001e24c(iVar6);
        }
      }
      iVar1 = DAT_00016b78;
      __s = (undefined4 *)(**(code **)(DAT_00016b78 + 0x17948))(0x18);
      memset(__s,0,0x18);
      *__s = pFVar2;
      uVar4 = (**(code **)(iVar1 + 0x17950))(8);
      (**(code **)(iVar1 + 0x17958))(uVar4,__s);
      FUN_00015f34(auStack_78);
      return uVar4;
    }
    FUN_00015f34(auStack_78);
  }
  uVar4 = (**(code **)(DAT_00016b7c + 0x16c42))(param_1,param_2,param_3);
  return uVar4;
}


// ===== FUN_00016b80 @ 00016b80 =====

void FUN_00016b80(void)

{
  int iVar1;
  size_t sVar2;
  int iVar3;
  void *pvVar4;
  int iVar5;
  int iVar6;
  uint uVar7;
  int iVar8;
  void *pvVar9;
  int iVar10;
  int iVar11;
  size_t local_158;
  void *local_154;
  void *local_150;
  int local_14c;
  undefined1 auStack_148 [24];
  undefined1 auStack_130 [120];
  undefined1 auStack_b8 [20];
  undefined4 local_a4;
  undefined1 auStack_a0 [24];
  undefined1 auStack_88 [24];
  undefined1 auStack_70 [24];
  undefined1 auStack_58 [24];
  undefined1 auStack_40 [28];
  
  iVar1 = DAT_00016e14;
  FUN_0001607c(auStack_148);
  uVar7 = 0;
  local_154 = (void *)0x0;
  local_150 = (void *)0x0;
  local_14c = 0;
  FUN_00016048(auStack_130,auStack_148);
  FUN_00018df0(auStack_130,&local_154);
  FUN_00015f34(auStack_130);
  *(undefined4 *)(iVar1 + 0x16cbe) = 0;
  while( true ) {
    iVar6 = *(int *)(iVar1 + 0x16bf6);
    if ((uint)(*(int *)(iVar1 + 0x16bfa) - iVar6 >> 2) <= uVar7) break;
    pvVar4 = *(void **)(iVar6 + uVar7 * 4);
    if (pvVar4 != (void *)0x0) {
      FUN_00015f34(pvVar4);
      operator_delete(pvVar4);
    }
    uVar7 = uVar7 + 1;
  }
  if (iVar6 != *(int *)(iVar1 + 0x16bfa)) {
    *(int *)(iVar1 + 0x16bfa) = iVar6;
  }
  FUN_00019824();
  FUN_0001b68c();
  iVar6 = DAT_00016e48;
  iVar1 = DAT_00016e44;
  if (*(uint *)(DAT_00016e18 + 0x16bec) < 4) {
                    /* WARNING: Could not recover jumptable at 0x00016bec. Too many branches */
                    /* WARNING: Treating indirect jump as call */
    (*(code *)(&switchD_00016bec::switchdataD_00016bf0 +
              (uint)(&switchD_00016bec::switchdataD_00016bf0)[*(uint *)(DAT_00016e18 + 0x16bec)] * 2
              ))();
    return;
  }
  iVar8 = 0;
  iVar5 = DAT_00016e3c + 0x16c96;
  uVar7 = 0;
  iVar10 = 0;
  iVar11 = DAT_00016e40 + 0x16c9c;
  do {
    if ((uint)(DAT_00016e10 * ((int)local_150 - (int)local_154 >> 3)) <= uVar7) {
      FUN_0001858c(DAT_00016e58 + 0x16dcc,
                   *(int *)((int)&DAT_00016e14 + DAT_00016e54 + 2) -
                   *(int *)((int)&DAT_00016e10 + DAT_00016e54 + 2) >> 2);
      pvVar4 = local_154;
      pvVar9 = local_150;
      while (pvVar9 != pvVar4) {
        pvVar9 = (void *)((int)pvVar9 + -0x18);
        FUN_00015f34(pvVar9);
      }
      if (local_154 != (void *)0x0) {
        std::__node_alloc::deallocate(local_154,local_14c - (int)local_154 & 0xfffffff8);
      }
      FUN_00015f34(auStack_148);
      return;
    }
    FUN_00016048(auStack_b8,(int)local_154 + iVar8);
    FUN_00016048(auStack_88,auStack_b8);
    FUN_0001dec8(auStack_a0,auStack_88,1);
    FUN_00015f34(auStack_88);
    sVar2 = FUN_00015da4(auStack_a0,iVar11);
    iVar3 = FUN_00015da4(auStack_a0,iVar1 + 0x16cd4);
    if ((iVar3 == 0) && (sVar2 == 0)) {
      iVar3 = FUN_00015da4(auStack_a0,DAT_00016e5c + 0x16e08);
      if (iVar3 != 0) {
        local_158 = sVar2;
        FUN_000168dc(auStack_40,auStack_148,auStack_b8);
        pvVar4 = (void *)FUN_000186c8(auStack_40,&local_158);
        FUN_00015f34(auStack_40);
        sVar2 = local_158;
        if ((pvVar4 == (void *)0x0) || (local_158 == 0)) {
          iVar3 = DAT_00016e4c + 0x16d6a;
        }
        else {
          pvVar9 = malloc(local_158 + 1);
          memcpy(pvVar9,pvVar4,sVar2);
          *(undefined1 *)((int)pvVar9 + sVar2) = 0;
          FUN_0001971c(pvVar9,sVar2);
          free(pvVar9);
          free(pvVar4);
          iVar3 = DAT_00016e50 + 0x16d98;
        }
LAB_00016d96:
        FUN_0001858c(iVar3,local_a4);
      }
    }
    else {
      local_158 = 0;
      FUN_000168dc(auStack_70,auStack_148,auStack_b8);
      pvVar4 = (void *)FUN_000186c8(auStack_70,&local_158);
      FUN_00015f34(auStack_70);
      iVar3 = iVar5;
      if ((pvVar4 == (void *)0x0) || (local_158 == 0)) goto LAB_00016d96;
      FUN_00016048(auStack_58,auStack_b8);
      FUN_000163e0(auStack_58,pvVar4,local_158,sVar2,iVar10);
      FUN_00015f34(auStack_58);
      if (sVar2 != 0) {
        iVar10 = iVar10 + 1;
      }
      free(pvVar4);
      FUN_0001858c(iVar6 + 0x16d3a,local_a4,local_158);
    }
    FUN_00015f34(auStack_a0);
    FUN_00015f34(auStack_b8);
    uVar7 = uVar7 + 1;
    iVar8 = iVar8 + 0x18;
  } while( true );
}


// ===== FUN_00016ed0 @ 00016ed0 =====

void FUN_00016ed0(undefined4 param_1,undefined4 param_2)

{
  int iVar1;
  
  iVar1 = DAT_00016f0c;
  FUN_0001858c(DAT_00016f08 + 0x16ede);
  *(undefined1 *)(iVar1 + 0x17d30) = 1;
  (**(code **)(DAT_00016f10 + 0x16faa))(param_1,param_2);
  *(undefined1 *)(iVar1 + 0x17d30) = 0;
  FUN_00016b80();
  FUN_00015cd8();
  return;
}


// ===== FUN_00016f50 @ 00016f50 =====

void FUN_00016f50(undefined4 *param_1,undefined1 *param_2,undefined4 param_3)

{
  undefined1 *puVar1;
  uint uVar2;
  uint uVar3;
  undefined1 *puVar4;
  undefined1 *local_1c;
  undefined4 uStack_18;
  
  local_1c = param_2;
  uStack_18 = param_3;
  if (param_2 != (undefined1 *)0x0) {
    param_2 = (undefined1 *)std::__node_alloc::allocate((uint *)&local_1c);
  }
  uVar2 = param_1[4] - (int)param_1[5];
  puVar4 = (undefined1 *)param_1[5];
  puVar1 = param_2;
  for (uVar3 = uVar2; 0 < (int)uVar3; uVar3 = uVar3 - 1) {
    *puVar1 = *puVar4;
    puVar4 = puVar4 + 1;
    puVar1 = puVar1 + 1;
  }
  uVar2 = uVar2 & ~((int)uVar2 >> 0x1f);
  param_2[uVar2] = 0;
  puVar4 = param_2 + (int)local_1c;
  FUN_00015f34(param_1);
  *param_1 = puVar4;
  param_1[4] = param_2 + uVar2;
  param_1[5] = param_2;
  return;
}


// ===== FUN_00016f9c @ 00016f9c =====

void FUN_00016f9c(int *param_1,undefined1 param_2)

{
  undefined4 uVar1;
  int iVar2;
  
  if ((int *)param_1[5] == param_1) {
    iVar2 = (int)param_1 + (0x10 - param_1[4]);
  }
  else {
    iVar2 = *param_1 - param_1[4];
  }
  if (iVar2 == 1) {
    uVar1 = FUN_00016294();
    FUN_00016f50(param_1,uVar1);
  }
  *(undefined1 *)(param_1[4] + 1) = 0;
  *(undefined1 *)param_1[4] = param_2;
  param_1[4] = param_1[4] + 1;
  return;
}


// ===== FUN_00016fdc @ 00016fdc =====

void FUN_00016fdc(int *param_1,uint param_2,undefined4 param_3,undefined4 param_4)

{
  int iVar1;
  uint local_c;
  
  local_c = param_2;
  if (((int)param_2 < 0) || (param_2 == 0)) {
    std::__stl_throw_length_error((char *)(DAT_0001700c + 0x17006));
  }
  else if (0x10 < param_2) {
    iVar1 = FUN_00014e4c(param_2,&local_c,param_3,param_4,param_1);
    param_1[9] = iVar1;
    param_1[8] = iVar1;
    *param_1 = iVar1 + local_c * 2;
  }
  return;
}


// ===== FUN_00017010 @ 00017010 =====

void FUN_00017010(undefined4 *param_1,int param_2,undefined4 param_3)

{
  undefined2 *puVar1;
  undefined2 *puVar2;
  undefined2 *puVar3;
  int iVar4;
  uint uVar5;
  uint uVar6;
  int local_14;
  
  local_14 = param_2;
  puVar1 = (undefined2 *)FUN_00014e4c(param_2,&local_14,param_3,&local_14,param_1);
  iVar4 = param_1[8] - (int)param_1[9];
  uVar5 = iVar4 >> 1;
  puVar2 = (undefined2 *)param_1[9];
  puVar3 = puVar1;
  for (uVar6 = uVar5; 0 < (int)uVar6; uVar6 = uVar6 - 1) {
    *puVar3 = *puVar2;
    puVar2 = puVar2 + 1;
    puVar3 = puVar3 + 1;
  }
  uVar5 = uVar5 & ~(iVar4 >> 0x1f);
  puVar1[uVar5] = 0;
  FUN_00015f54(param_1);
  param_1[8] = puVar1 + uVar5;
  param_1[9] = puVar1;
  *param_1 = puVar1 + local_14;
  return;
}


// ===== FUN_00017064 @ 00017064 =====

uint FUN_00017064(int param_1,uint param_2)

{
  uint uVar1;
  int iVar2;
  int iVar3;
  uint uVar4;
  
  iVar2 = *(int *)(param_1 + 0x24);
  iVar3 = *(int *)(param_1 + 0x20);
  uVar1 = FUN_00014e18();
  uVar4 = iVar3 - iVar2 >> 1;
  if (uVar1 - uVar4 < param_2) {
    uVar1 = std::__stl_throw_length_error((char *)(DAT_00017098 + 0x17080));
  }
  if (uVar4 < param_2) {
    param_2 = uVar4 + 1 + param_2;
  }
  else {
    param_2 = uVar4 + 1 + uVar4;
  }
  if ((param_2 <= uVar1) && (uVar4 <= param_2)) {
    uVar1 = param_2;
  }
  return uVar1;
}


// ===== FUN_0001709c @ 0001709c =====

void FUN_0001709c(int *param_1,undefined2 param_2)

{
  undefined4 uVar1;
  int iVar2;
  
  if ((int *)param_1[9] == param_1) {
    iVar2 = 0x10 - (param_1[8] - (int)param_1 >> 1);
  }
  else {
    iVar2 = *param_1 - param_1[8] >> 1;
  }
  if (iVar2 == 1) {
    uVar1 = FUN_00017064(param_1);
    FUN_00017010(param_1,uVar1);
  }
  *(undefined2 *)(param_1[8] + 2) = 0;
  *(undefined2 *)param_1[8] = param_2;
  param_1[8] = param_1[8] + 2;
  return;
}


// ===== FUN_000170de @ 000170de =====

undefined8 FUN_000170de(int *param_1,undefined2 *param_2,undefined2 *param_3)

{
  undefined2 *puVar1;
  undefined2 *puVar2;
  undefined2 *puVar3;
  int iVar4;
  uint uVar5;
  int iVar6;
  uint uVar7;
  undefined2 *puVar8;
  int iVar9;
  uint uVar10;
  undefined2 *local_1c;
  undefined2 *puStack_18;
  
  if (param_2 != param_3) {
    uVar10 = (int)param_3 - (int)param_2 >> 1;
    if ((int *)param_1[9] == param_1) {
      uVar5 = 0x10 - (param_1[8] - (int)param_1 >> 1);
    }
    else {
      uVar5 = *param_1 - param_1[8] >> 1;
    }
    if (uVar10 < uVar5) {
      iVar6 = param_1[8];
      iVar9 = 0;
      for (iVar4 = (int)param_3 - (int)(param_2 + 1) >> 1; iVar9 = iVar9 + 2, 0 < iVar4;
          iVar4 = iVar4 + -1) {
        *(undefined2 *)(iVar6 + iVar9) = *(undefined2 *)((int)param_2 + iVar9);
      }
      *(undefined2 *)(param_1[8] + uVar10 * 2) = 0;
      *(undefined2 *)param_1[8] = *param_2;
      param_1[8] = param_1[8] + uVar10 * 2;
    }
    else {
      local_1c = param_2;
      puStack_18 = param_3;
      local_1c = (undefined2 *)FUN_00017064(param_1,uVar10);
      puVar1 = (undefined2 *)FUN_00014e4c(local_1c,&local_1c);
      iVar6 = param_1[8] - param_1[9];
      uVar7 = iVar6 >> 1;
      puVar2 = (undefined2 *)param_1[9];
      puVar3 = puVar1;
      for (uVar5 = uVar7; 0 < (int)uVar5; uVar5 = uVar5 - 1) {
        *puVar3 = *puVar2;
        puVar2 = puVar2 + 1;
        puVar3 = puVar3 + 1;
      }
      puVar8 = puVar1 + (uVar7 & ~(iVar6 >> 0x1f));
      puVar2 = puVar8;
      puVar3 = param_2;
      for (uVar5 = uVar10; 0 < (int)uVar5; uVar5 = uVar5 - 1) {
        *puVar2 = *puVar3;
        puVar2 = puVar2 + 1;
        puVar3 = puVar3 + 1;
      }
      uVar10 = uVar10 & ~((int)param_3 - (int)param_2 >> 0x1f);
      puVar8[uVar10] = 0;
      FUN_00015f54(param_1);
      param_1[8] = (int)(puVar8 + uVar10);
      param_1[9] = (int)puVar1;
      *param_1 = (int)(puVar1 + (int)local_1c);
    }
  }
  return CONCAT44(param_1,param_1);
}


// ===== FUN_000171a8 @ 000171a8 =====

int FUN_000171a8(int param_1,void *param_2,int param_3,undefined4 param_4)

{
  void *__dest;
  uint uVar1;
  uint uVar2;
  
  __dest = *(void **)(param_1 + 0x24);
  uVar2 = param_3 - (int)param_2 >> 1;
  uVar1 = *(int *)(param_1 + 0x20) - (int)__dest >> 1;
  if (uVar1 < uVar2) {
    if (uVar1 != 0) {
      memmove(__dest,param_2,uVar1 << 1);
    }
    FUN_000170de(param_1,(int)param_2 +
                         (*(int *)(param_1 + 0x20) - *(int *)(param_1 + 0x24) & 0xfffffffeU),param_3
                 ,*(int *)(param_1 + 0x24),param_4);
  }
  else {
    if (uVar2 != 0) {
      memmove(__dest,param_2,uVar2 << 1);
    }
    FUN_00015f6c(param_1,*(int *)(param_1 + 0x24) + uVar2 * 2,*(undefined4 *)(param_1 + 0x20));
  }
  return param_1;
}


// ===== FUN_000171f8 @ 000171f8 =====

void FUN_000171f8(undefined4 param_1,short *param_2)

{
  short sVar1;
  
  do {
    sVar1 = *param_2;
    param_2 = param_2 + 1;
  } while (sVar1 != 0);
  FUN_000171a8();
  return;
}


// ===== FUN_00017210 @ 00017210 =====

uint FUN_00017210(int *param_1,uint param_2)

{
  uint extraout_r1;
  uint uVar1;
  
  uVar1 = param_1[1] - *param_1 >> 3;
  if (0x1fffffff - uVar1 < param_2) {
    std::__stl_throw_length_error((char *)(DAT_00017248 + 0x1722a));
    param_2 = extraout_r1;
  }
  if (uVar1 < param_2) {
    param_2 = uVar1 + param_2;
  }
  else {
    param_2 = uVar1 * 2;
  }
  if (0x1fffffff < param_2) {
    return 0x1fffffff;
  }
  if (param_2 < uVar1) {
    param_2 = 0x1fffffff;
  }
  return param_2;
}


// ===== FUN_0001724c @ 0001724c =====

void FUN_0001724c(uint *param_1,uint param_2,undefined4 *param_3,undefined4 param_4,int param_5,
                 char param_6)

{
  uint uVar1;
  uint uVar2;
  undefined4 *puVar3;
  void *pvVar4;
  uint uVar5;
  int iVar6;
  int iVar7;
  uint uVar8;
  uint uVar9;
  undefined4 *puVar10;
  undefined4 in_r12;
  uint local_2c;
  undefined4 *puStack_28;
  
  local_2c = param_2;
  puStack_28 = param_3;
  uVar1 = FUN_00017210(param_1,param_5,param_3,param_4,param_1);
  if (uVar1 < 0x20000000) {
    uVar9 = uVar1;
    if (uVar1 != 0) {
      local_2c = uVar1 << 3;
      uVar1 = std::__node_alloc::allocate(&local_2c);
      uVar9 = local_2c >> 3;
    }
    uVar5 = *param_1;
    iVar7 = 0;
    uVar2 = (int)(param_2 - uVar5) >> 3;
    for (uVar8 = uVar2; 0 < (int)uVar8; uVar8 = uVar8 - 1) {
      iVar6 = uVar1 + iVar7;
      if (iVar6 != 0) {
        *(undefined4 *)(uVar1 + iVar7) = *(undefined4 *)(uVar5 + iVar7);
        in_r12 = *(undefined4 *)(uVar5 + iVar7 + 4);
      }
      if (iVar6 != 0) {
        *(undefined4 *)(iVar6 + 4) = in_r12;
      }
      iVar7 = iVar7 + 8;
    }
    puVar3 = (undefined4 *)(uVar1 + (uVar2 & ~((int)(param_2 - uVar5) >> 0x1f)) * 8);
    if (param_5 == 1) {
      if (puVar3 != (undefined4 *)0x0) {
        *puVar3 = *param_3;
        puVar3[1] = param_3[1];
      }
      puVar10 = puVar3 + 2;
    }
    else {
      puVar10 = puVar3 + param_5 * 2;
      for (iVar7 = (param_5 << 3) >> 3; 0 < iVar7; iVar7 = iVar7 + -1) {
        if (puVar3 != (undefined4 *)0x0) {
          *puVar3 = *param_3;
          puVar3[1] = param_3[1];
        }
        puVar3 = puVar3 + 2;
      }
    }
    if (param_6 == '\0') {
      uVar2 = param_1[1];
      iVar7 = 0;
      uVar5 = (int)(uVar2 - param_2) >> 3;
      for (uVar8 = uVar5; 0 < (int)uVar8; uVar8 = uVar8 - 1) {
        iVar6 = (int)puVar10 + iVar7;
        if (iVar6 != 0) {
          *(undefined4 *)((int)puVar10 + iVar7) = *(undefined4 *)(param_2 + iVar7);
          puVar3 = *(undefined4 **)(param_2 + iVar7 + 4);
        }
        iVar7 = iVar7 + 8;
        if (iVar6 != 0) {
          *(undefined4 **)(iVar6 + 4) = puVar3;
        }
      }
      puVar10 = puVar10 + (uVar5 & ~((int)(uVar2 - param_2) >> 0x1f)) * 2;
    }
    pvVar4 = (void *)*param_1;
    if (pvVar4 != (void *)0x0) {
      std::__node_alloc::deallocate(pvVar4,param_1[2] - (int)pvVar4 & 0xfffffff8);
    }
    *param_1 = uVar1;
    param_1[1] = (uint)puVar10;
    param_1[2] = uVar1 + uVar9 * 8;
    return;
  }
  puts((char *)(DAT_0001735c + 0x17272));
                    /* WARNING: Subroutine does not return */
  abort();
}


// ===== FUN_00017360 @ 00017360 =====

int FUN_00017360(int param_1,int param_2,undefined4 param_3,undefined4 param_4)

{
  undefined2 *__dest;
  size_t __n;
  void *pvVar1;
  void *pvVar2;
  
  *(int *)(param_1 + 0x20) = param_1;
  *(int *)(param_1 + 0x24) = param_1;
  pvVar1 = *(void **)(param_2 + 0x24);
  pvVar2 = *(void **)(param_2 + 0x20);
  __n = (int)pvVar2 - (int)pvVar1;
  FUN_00016fdc(param_1,((int)__n >> 1) + 1,param_3,param_4,param_4);
  __dest = *(undefined2 **)(param_1 + 0x24);
  if (pvVar2 != pvVar1) {
    pvVar1 = memcpy(__dest,pvVar1,__n);
    __dest = (undefined2 *)((int)pvVar1 + __n);
  }
  *(undefined2 **)(param_1 + 0x20) = __dest;
  *__dest = 0;
  return param_1;
}


// ===== FUN_00017390 @ 00017390 =====

uint FUN_00017390(int *param_1,uint param_2)

{
  uint extraout_r1;
  uint uVar1;
  uint uVar2;
  
  uVar2 = DAT_000173c8 * (param_1[1] - *param_1 >> 3);
  uVar1 = DAT_000173cc;
  if (DAT_000173cc - uVar2 < param_2) {
    std::__stl_throw_length_error((char *)(DAT_000173d0 + 0x173ac));
    param_2 = extraout_r1;
  }
  if (uVar2 < param_2) {
    param_2 = uVar2 + param_2;
  }
  else {
    param_2 = uVar2 * 2;
  }
  if (uVar1 < param_2) {
    return uVar1;
  }
  if (param_2 < uVar2) {
    param_2 = uVar1;
  }
  return param_2;
}


// ===== FUN_000173d4 @ 000173d4 =====

void FUN_000173d4(undefined4 *param_1,undefined4 *param_2)

{
  undefined4 uVar1;
  undefined4 uVar2;
  int iVar3;
  undefined4 uVar4;
  int iVar5;
  undefined4 *puVar6;
  
  puVar6 = (undefined4 *)param_2[9];
  if (puVar6 == param_2) {
    uVar1 = puVar6[1];
    uVar2 = puVar6[2];
    uVar4 = puVar6[3];
    *param_1 = *puVar6;
    param_1[1] = uVar1;
    param_1[2] = uVar2;
    param_1[3] = uVar4;
    uVar1 = puVar6[5];
    uVar2 = puVar6[6];
    uVar4 = puVar6[7];
    param_1[4] = puVar6[4];
    param_1[5] = uVar1;
    param_1[6] = uVar2;
    param_1[7] = uVar4;
    iVar3 = puVar6[8];
    iVar5 = puVar6[9];
    param_1[9] = param_1;
    param_1[8] = (int)param_1 + (iVar3 - iVar5 & 0xfffffffeU);
    return;
  }
  param_1[9] = puVar6;
  param_1[8] = param_2[8];
  *param_1 = *param_2;
  param_2[9] = 0;
  return;
}


// ===== FUN_00017410 @ 00017410 =====

void FUN_00017410(uint *param_1,int param_2,undefined4 param_3,undefined4 param_4,int param_5,
                 char param_6)

{
  uint uVar1;
  uint uVar2;
  void *pvVar3;
  uint uVar4;
  uint uVar5;
  int iVar6;
  uint uVar7;
  uint uVar8;
  int iVar9;
  uint local_2c [2];
  
  uVar1 = FUN_00017390(param_1,param_5);
  if (DAT_0001755c < uVar1) {
    puts((char *)(DAT_00017564 + 0x17430));
                    /* WARNING: Subroutine does not return */
    abort();
  }
  uVar2 = uVar1;
  if (uVar1 != 0) {
    local_2c[0] = uVar1 * 0x28;
    uVar2 = std::__node_alloc::allocate(local_2c);
    uVar1 = __udivsi3(local_2c[0],0x28);
  }
  uVar5 = *param_1;
  uVar8 = DAT_00017560 * ((int)(param_2 - uVar5) >> 3);
  uVar4 = uVar2;
  for (uVar7 = uVar8; 0 < (int)uVar7; uVar7 = uVar7 - 1) {
    if (uVar4 != 0) {
      *(undefined4 *)(uVar4 + 0x24) = *(undefined4 *)(uVar5 + 0x24);
      FUN_000173d4(uVar4,uVar5);
    }
    uVar5 = uVar5 + 0x28;
    uVar4 = uVar4 + 0x28;
  }
  iVar9 = (uVar8 & ~((int)uVar8 >> 0x1f)) * 0x28 + uVar2;
  if (param_5 == 1) {
    if (iVar9 != 0) {
      FUN_00017360(iVar9,param_3);
    }
    uVar4 = iVar9 + 0x28;
  }
  else {
    uVar4 = param_5 * 0x28 + iVar9;
    for (iVar6 = DAT_00017560 * ((int)(uVar4 - iVar9) >> 3); 0 < iVar6; iVar6 = iVar6 + -1) {
      if (iVar9 != 0) {
        FUN_00017360(iVar9,param_3);
      }
      iVar9 = iVar9 + 0x28;
    }
  }
  if (param_6 == '\0') {
    uVar8 = DAT_00017560 * ((int)(param_1[1] - param_2) >> 3);
    uVar7 = uVar4;
    for (uVar5 = uVar8; 0 < (int)uVar5; uVar5 = uVar5 - 1) {
      if (uVar7 != 0) {
        *(undefined4 *)(uVar7 + 0x24) = *(undefined4 *)(param_2 + 0x24);
        FUN_000173d4(uVar7,param_2);
      }
      param_2 = param_2 + 0x28;
      uVar7 = uVar7 + 0x28;
    }
    uVar4 = (uVar8 & ~((int)uVar8 >> 0x1f)) * 0x28 + uVar4;
  }
  pvVar3 = (void *)*param_1;
  if (pvVar3 != (void *)0x0) {
    std::__node_alloc::deallocate(pvVar3,param_1[2] - (int)pvVar3 & 0xfffffff8);
  }
  *param_1 = uVar2;
  param_1[1] = uVar4;
  param_1[2] = uVar1 * 0x28 + uVar2;
  return;
}


// ===== FUN_00017568 @ 00017568 =====

void FUN_00017568(uint *param_1,undefined4 param_2,uint param_3,undefined4 param_4,
                 undefined4 param_5,undefined1 param_6)

{
  undefined1 auStack_48 [4];
  undefined1 auStack_44 [4];
  undefined1 auStack_40 [44];
  
  if ((param_3 < *param_1) || (param_1[1] <= param_3)) {
    FUN_00017410(param_1,param_2,param_3,auStack_44,param_5,param_6);
  }
  else {
    FUN_00017360(auStack_40,param_3);
    FUN_00017410(param_1,param_2,auStack_40,auStack_48,param_5,param_6);
    FUN_00015f54(auStack_40);
  }
  return;
}


// ===== FUN_000175b4 @ 000175b4 =====

undefined4 FUN_000175b4(int param_1,undefined4 param_2)

{
  byte bVar1;
  bool bVar2;
  int iVar3;
  int *piVar4;
  int iVar5;
  char *pcVar6;
  undefined4 *puVar7;
  undefined4 uVar8;
  int *piVar9;
  int iVar10;
  void *pvVar11;
  undefined4 uVar12;
  size_t __n;
  int iVar13;
  undefined4 *puVar14;
  int iVar15;
  uint uVar16;
  byte *pbVar17;
  void *pvVar18;
  byte *pbVar19;
  uint uVar20;
  uint uVar21;
  int iVar22;
  code *pcVar23;
  int iVar24;
  undefined1 auStack_1b0 [4];
  undefined1 auStack_1ac [4];
  int local_1a8;
  void *local_1a4;
  void *local_1a0;
  void *local_19c;
  undefined1 auStack_198 [24];
  undefined1 auStack_180 [24];
  undefined1 auStack_168 [24];
  undefined1 auStack_150 [16];
  undefined4 local_140;
  undefined4 local_13c;
  undefined1 auStack_138 [24];
  undefined1 auStack_120 [24];
  undefined1 auStack_108 [20];
  undefined4 local_f4;
  undefined1 auStack_f0 [16];
  char *local_e0;
  char *local_dc;
  undefined1 auStack_d8 [24];
  undefined1 auStack_c0 [24];
  int local_a8 [8];
  int *local_88;
  int *local_84;
  undefined4 local_80;
  undefined4 local_7c;
  undefined4 local_78;
  undefined4 local_74;
  undefined4 local_70;
  undefined4 local_6c;
  undefined4 local_68;
  undefined4 local_64;
  undefined4 local_60;
  undefined4 local_5c;
  undefined4 local_58;
  undefined4 local_54;
  undefined4 local_50;
  undefined4 local_4c;
  undefined4 local_48;
  undefined4 local_44;
  undefined4 local_40;
  undefined4 local_3c;
  undefined4 local_38;
  undefined4 local_34;
  undefined4 local_30;
  undefined4 local_2c;
  
  iVar10 = DAT_00017ec8;
  switch(param_2) {
  case 0xdd0:
    piVar9 = (int *)FUN_00014f60(*(undefined4 *)(param_1 + 0x1c),0);
    FUN_00014fb8(*(undefined4 *)(param_1 + 0x1c),1);
    iVar10 = **(int **)(DAT_00017ea8 + 0x1768e);
    if (iVar10 < 0) {
      iVar10 = -iVar10;
    }
    iVar10 = *(int *)(param_1 + 0x20) + iVar10;
    goto LAB_00017c76;
  case 0xdd1:
    puVar7 = (undefined4 *)FUN_00014f60(*(undefined4 *)(param_1 + 0x1c),0);
    FUN_00014fb8(*(undefined4 *)(param_1 + 0x1c),1);
    uVar8 = FUN_0001a548(**(undefined4 **)(DAT_00017eac + 0x176b6));
    goto LAB_00017e6c;
  case 0xdd2:
    FUN_00014fb8(*(undefined4 *)(param_1 + 0x1c),1);
    asm_call(param_1 + 0x30,**(undefined4 **)(DAT_00017eb0 + 0x176d4));
    break;
  case 0xdd3:
    FUN_00014fb8(*(undefined4 *)(param_1 + 0x1c),2);
    *(int *)(param_1 + (**(int **)(DAT_00017eb4 + 0x176ee) + 0xc) * 4) =
         (*(int **)(DAT_00017eb4 + 0x176ee))[1];
    break;
  case 0xdd4:
    piVar9 = (int *)FUN_00014f60(*(undefined4 *)(param_1 + 0x1c),0);
    FUN_00014fb8(*(undefined4 *)(param_1 + 0x1c),1);
    iVar10 = *(int *)(param_1 + (**(int **)(DAT_00017eb8 + 0x17716) + 0xc) * 4);
    goto LAB_00017c76;
  case 0xdd5:
    puVar7 = (undefined4 *)FUN_00014f60(*(undefined4 *)(param_1 + 0x1c),0);
    *puVar7 = 1;
    return 1;
  case 0xdd6:
    puVar7 = (undefined4 *)FUN_00014f60(*(undefined4 *)(param_1 + 0x1c),0);
    uVar8 = *(undefined4 *)(DAT_00017ebc + 0x176fa);
    goto LAB_000176fa;
  case 0xdd7:
    puVar7 = (undefined4 *)FUN_00014f60(*(undefined4 *)(param_1 + 0x1c),0);
    uVar8 = *(undefined4 *)(DAT_00017ec0 + 0x177f8);
LAB_000176fa:
    *puVar7 = uVar8;
    break;
  case 0xdd8:
    puVar7 = (undefined4 *)FUN_00014f60(*(undefined4 *)(param_1 + 0x1c),0);
    FUN_00014fb8(*(undefined4 *)(param_1 + 0x1c),3);
    piVar9 = *(int **)(DAT_00017ec4 + 0x17770);
    pvVar11 = (void *)*piVar9;
    __n = piVar9[1];
    if (piVar9[2] != 0) {
      pvVar11 = (void *)((int)pvVar11 + *(int *)(DAT_00017ec4 + 0x17818));
    }
    *puVar7 = 0;
    memcpy(puVar7,pvVar11,__n);
    break;
  case 0xdd9:
    FUN_00014fb8(*(undefined4 *)(param_1 + 0x1c),5);
    piVar9 = *(int **)(iVar10 + 0x17796);
    iVar15 = *piVar9;
    local_1a8 = piVar9[1];
    iVar5 = piVar9[4];
    if (piVar9[3] != 0) {
      iVar15 = iVar15 + *(int *)(iVar10 + 0x1783e);
    }
    if (iVar5 != 0) {
      iVar5 = 1;
    }
    FUN_0001df48(iVar15,&local_1a8,piVar9[2],iVar5);
    break;
  case 0xdda:
    puVar7 = (undefined4 *)FUN_00014f60(*(undefined4 *)(param_1 + 0x1c),0);
    FUN_00014fb8(*(undefined4 *)(param_1 + 0x1c),2);
    iVar10 = FUN_0001d5b0(puVar7,**(undefined4 **)(DAT_00017ecc + 0x177d8),
                          (*(undefined4 **)(DAT_00017ecc + 0x177d8))[1]);
    if (iVar10 != 0) {
      return 1;
    }
    uVar8 = 0;
    goto LAB_00017e6c;
  case 0xddb:
    puVar7 = (undefined4 *)FUN_00014f60(*(undefined4 *)(param_1 + 0x1c),0);
    puVar14 = (undefined4 *)FUN_00014f60(*(undefined4 *)(param_1 + 0x1c),0);
    piVar9 = (int *)FUN_00014f60(*(undefined4 *)(param_1 + 0x1c),0);
    iVar10 = DAT_00017ed0;
    FUN_00016048(auStack_198,DAT_00017ed0 + 0x177d0);
    uVar8 = FUN_0001d836(auStack_198);
    *puVar7 = uVar8;
    FUN_00015f34(auStack_198);
    FUN_00016048(auStack_180,iVar10 + 0x177e8);
    uVar8 = FUN_0001d836(auStack_180);
    *puVar14 = uVar8;
    FUN_00015f34(auStack_180);
    iVar10 = *(int *)(iVar10 + 0x17800);
    goto LAB_00017c76;
  case 0xddc:
    FUN_00014fb8(*(undefined4 *)(param_1 + 0x1c),2);
    piVar9 = *(int **)(DAT_00017ed4 + 0x17900);
    local_a8[0] = **(int **)(DAT_00017ed4 + 0x17850);
    local_a8[1] = (*(int **)(DAT_00017ed4 + 0x17850))[1];
    iVar10 = (int)piVar9 - *(int *)(DAT_00017ed4 + 0x178fc) >> 3;
    if (iVar10 != 0) {
      iVar5 = DAT_00017ed8 + 0x17934;
      for (iVar15 = 0; iVar15 != iVar10; iVar15 = iVar15 + 1) {
        piVar4 = (int *)FUN_00015f14(iVar5,iVar15);
        if (*piVar4 == local_a8[0]) {
          piVar4[1] = local_a8[1];
          return 1;
        }
      }
    }
    if (piVar9 == *(int **)(DAT_00017edc + 0x1794e)) {
      FUN_0001724c(DAT_00017edc + 0x17946,piVar9,local_a8,auStack_1b0,1,1);
      return 1;
    }
    if (piVar9 != (int *)0x0) {
      *piVar9 = local_a8[0];
      piVar9[1] = local_a8[1];
    }
    *(int *)(DAT_00017ee0 + 0x17960) = *(int *)(DAT_00017ee0 + 0x17960) + 8;
    break;
  case 0xddd:
    piVar9 = (int *)FUN_00014f60(*(undefined4 *)(param_1 + 0x1c),0);
    FUN_00014fb8(*(undefined4 *)(param_1 + 0x1c),1);
    iVar10 = DAT_00017ee4;
    iVar15 = 0;
    iVar5 = **(int **)(DAT_00017ee4 + 0x178ee);
    *piVar9 = 0;
    iVar10 = *(int *)(iVar10 + 0x1799e) - *(int *)(iVar10 + 0x1799a) >> 3;
    if (iVar10 != 0) {
      iVar22 = DAT_00017ee8 + 0x179d0;
      for (; iVar15 != iVar10; iVar15 = iVar15 + 1) {
        piVar4 = (int *)FUN_00015f14(iVar22,iVar15);
        if (*piVar4 == iVar5) {
          iVar10 = piVar4[1];
          goto LAB_00017c76;
        }
      }
    }
    break;
  case 0xdde:
    FUN_00014fb8(*(undefined4 *)(param_1 + 0x1c),2);
    pcVar23 = (code *)**(int **)(DAT_00017eec + 0x1793c);
    if ((*(int **)(DAT_00017eec + 0x1793c))[1] != 0) {
      pcVar23 = pcVar23 + *(int *)(DAT_00017eec + 0x179e4);
    }
    memset(local_a8,0,0x80);
    iVar15 = DAT_00017ef8;
    iVar10 = DAT_00017ef4;
    puVar7 = (undefined4 *)0x0;
    iVar5 = 0;
    iVar22 = DAT_00017ef0 + 0x17912;
    while( true ) {
      iVar3 = FUN_00015dd0(0x10,0x10,0x14,0x18,0x10);
      iVar13 = *(int *)(param_1 + 0x1c);
      iVar24 = *(int *)(iVar13 + iVar3);
      pcVar6 = (char *)FUN_00015d5c(iVar24);
      if (*pcVar6 == '\0') break;
      FUN_00016008(auStack_f0);
      iVar3 = FUN_0001685c(*(undefined4 *)(param_1 + 0x1c),auStack_f0);
      if (iVar3 == 0) {
        iVar10 = DAT_00017efc + 0x179d4;
LAB_00017aa4:
        FUN_0001858c(iVar10);
LAB_00017a94:
                    /* WARNING: Subroutine does not return */
        exit(1);
      }
      FUN_00016048(auStack_168,auStack_f0);
      FUN_0001d8a0(auStack_150,auStack_168);
      FUN_00016390(auStack_f0,local_13c,local_140);
      FUN_00015f34(auStack_150);
      FUN_00015f34(auStack_168);
      iVar3 = FUN_00015da4(auStack_f0,iVar10 + 0x17a02);
      if (iVar3 == 0) {
        iVar3 = FUN_00015da4(auStack_f0,DAT_00017f04 + 0x17a26);
        if (iVar3 != 0) {
          FUN_00014fb8(*(undefined4 *)(param_1 + 0x1c),1);
          iVar13 = 2;
          iVar24 = **(int **)(iVar15 + 0x1796c);
          iVar3 = 0;
          goto LAB_00017a9a;
        }
        iVar3 = FUN_00015da4(auStack_f0,DAT_00017f08 + 0x17a48);
        if (iVar3 != 0) {
          iVar3 = FUN_00014f60(*(undefined4 *)(param_1 + 0x1c),0);
          goto LAB_00017a56;
        }
        iVar3 = FUN_00015da4(auStack_f0,iVar22);
        if (iVar3 == 0) {
          iVar3 = FUN_00015da4(auStack_f0,DAT_00017f0c + 0x17a78);
          if (iVar3 == 0) {
            FUN_0001858c(DAT_00017f10 + 0x17a92,local_dc);
            goto LAB_00017a94;
          }
          uVar8 = *(undefined4 *)(param_1 + 0x1c);
        }
        else {
          uVar8 = *(undefined4 *)(param_1 + 0x1c);
        }
        puVar7 = (undefined4 *)FUN_00014f60(uVar8,0);
      }
      else {
        FUN_00014fb8(*(undefined4 *)(param_1 + 0x1c),1);
        iVar3 = **(int **)(DAT_00017f00 + 0x17a70);
LAB_00017a56:
        iVar24 = 0;
        iVar13 = 1;
LAB_00017a9a:
        if (iVar5 == 0x20) {
          iVar10 = DAT_00017f14 + 0x17aa6;
          goto LAB_00017aa4;
        }
        if (iVar13 != 1) {
          iVar3 = iVar24;
        }
        local_a8[iVar5] = iVar3;
        iVar5 = iVar5 + 1;
      }
      FUN_00015f34(auStack_f0);
    }
    *(int *)(iVar13 + iVar3) = iVar24 + 1;
    uVar8 = (*pcVar23)(local_a8[0],local_a8[1],local_a8[2],local_a8[3],local_a8[4],local_a8[5],
                       local_a8[6],local_a8[7],local_88,local_84,local_80,local_7c,local_78,local_74
                       ,local_70,local_6c,local_68,local_64,local_60,local_5c,local_58,local_54,
                       local_50,local_4c,local_48,local_44,local_40,local_3c,local_38,local_34,
                       local_30,local_2c);
    if (puVar7 == (undefined4 *)0x0) {
      return 1;
    }
    goto LAB_00017e6c;
  default:
    return 0;
  case 0xde0:
    puVar7 = (undefined4 *)FUN_00014f60(*(undefined4 *)(param_1 + 0x1c),0);
    FUN_00014fb8(*(undefined4 *)(param_1 + 0x1c),2);
    uVar8 = FUN_00019cd4(**(undefined4 **)(DAT_00017f18 + 0x17b36),
                         (*(undefined4 **)(DAT_00017f18 + 0x17b36))[1]);
    goto LAB_00017e6c;
  case 0xde1:
    puVar7 = (undefined4 *)FUN_00014f60(*(undefined4 *)(param_1 + 0x1c),0);
    FUN_00014fb8(*(undefined4 *)(param_1 + 0x1c),4);
    puVar14 = *(undefined4 **)(DAT_00017f1c + 0x17b5a);
    uVar8 = FUN_00019d28(*puVar14,puVar14[1],puVar14[2],puVar14[3]);
    goto LAB_00017e6c;
  case 0xde2:
    piVar9 = (int *)FUN_00014f60(*(undefined4 *)(param_1 + 0x1c),0);
    iVar10 = FUN_00019da4();
    goto LAB_00017e94;
  case 0xde3:
    puVar7 = (undefined4 *)FUN_00014f60(*(undefined4 *)(param_1 + 0x1c),0);
    FUN_00014fb8(*(undefined4 *)(param_1 + 0x1c),1);
    uVar8 = FUN_00019db4(**(undefined4 **)(DAT_00017f20 + 0x17b8a));
    goto LAB_00017e6c;
  case 0xde4:
    piVar9 = (int *)FUN_00014f60(*(undefined4 *)(param_1 + 0x1c),0);
    uVar12 = 1;
    uVar8 = *(undefined4 *)(param_1 + 0x1c);
    goto LAB_00017b58;
  case 0xde5:
    piVar9 = (int *)FUN_00014f60(*(undefined4 *)(param_1 + 0x1c),0);
    uVar8 = *(undefined4 *)(param_1 + 0x1c);
    uVar12 = 2;
LAB_00017b58:
    FUN_00014fb8(uVar8,uVar12);
    iVar10 = 0;
    goto LAB_00017c76;
  case 0xdee:
    iVar10 = *(int *)(DAT_00017f24 + 0x17bb6) - *(int *)(DAT_00017f24 + 0x17bb2) >> 2;
    if (iVar10 == 0) {
      iVar15 = 0;
    }
    else {
      iVar15 = 0;
      for (iVar5 = 0; iVar5 != iVar10; iVar5 = iVar5 + 1) {
        if (*(int *)(*(int *)(*(int *)(DAT_00017f24 + 0x17bb2) + iVar5 * 4) + 0x18) != -1) {
          iVar15 = iVar15 + 1;
        }
      }
    }
    piVar4 = (int *)FUN_00014f60(*(undefined4 *)(param_1 + 0x1c),0);
    piVar9 = (int *)FUN_00014f60(*(undefined4 *)(param_1 + 0x1c),0);
    *piVar4 = iVar15;
    iVar10 = __udivsi3(iVar15,0xc);
    iVar10 = iVar10 + 1;
    goto LAB_00017e94;
  case 0xdef:
    piVar9 = (int *)FUN_00014f60(*(undefined4 *)(param_1 + 0x1c),0);
    FUN_00014fb8(*(undefined4 *)(param_1 + 0x1c),1);
    iVar10 = *(int *)(DAT_00017f28 + 0x17c16) - *(int *)(DAT_00017f28 + 0x17c12) >> 2;
    if (iVar10 != 0) {
      for (iVar15 = 0; iVar15 != iVar10; iVar15 = iVar15 + 1) {
        iVar5 = *(int *)(*(int *)(DAT_00017f28 + 0x17c12) + iVar15 * 4);
        if (*(int *)(iVar5 + 0x18) == **(int **)(DAT_00017f28 + 0x17c1e)) {
          iVar10 = *(int *)(iVar5 + 0x1c);
          if (iVar10 == 0) {
            FUN_0001858c(DAT_00017f2c + 0x17bea,*(undefined4 *)(iVar5 + 0x14));
            uVar8 = (**(code **)(DAT_00017f30 + 0x17c9c))(*(undefined4 *)(iVar5 + 0x28));
            *(undefined4 *)(iVar5 + 0x1c) = uVar8;
            *piVar9 = 0;
            return 1;
          }
          iVar15 = FUN_00015dd0(0x7c,0x7c,0xec,0x210,0x200);
          if (*(int *)(iVar10 + iVar15) == -1) {
            FUN_0001858c(DAT_00017f34 + 0x17c20,*(undefined4 *)(iVar5 + 0x14));
            iVar10 = FUN_00015dd0(0x10,0x10,0x14,0x18,0x10);
            *(undefined4 *)(*(int *)(iVar5 + 0x1c) + iVar10) = *(undefined4 *)(iVar5 + 0x28);
            iVar10 = FUN_00015dd0(0x7c,0x7c,0xec,0x210,0x200);
            *(undefined4 *)(*(int *)(iVar5 + 0x1c) + iVar10) = 0;
            *piVar9 = 1;
            return 1;
          }
          FUN_0001858c(DAT_00017f38 + 0x17c5a,*(undefined4 *)(iVar5 + 0x14));
          iVar10 = 2;
          goto LAB_00017c76;
        }
      }
    }
    FUN_0001858c(DAT_00017f3c + 0x17c70);
    iVar10 = -1;
LAB_00017c76:
    *piVar9 = iVar10;
    break;
  case 0xdf0:
    FUN_0001b61c();
    break;
  case 0xdf1:
    FUN_0001b64c();
    break;
  case 0xdf2:
    FUN_00014fb8(*(undefined4 *)(param_1 + 0x1c),2);
    pbVar17 = (byte *)**(undefined4 **)(DAT_00017f40 + 0x17cec);
    uVar21 = (*(undefined4 **)(DAT_00017f40 + 0x17cec))[1];
    bVar1 = *pbVar17;
    uVar20 = bVar1 & 2;
    if ((bVar1 & 2) != 0) {
      uVar20 = FUN_00015dd0(0x14,0x14,0x14,0x12,0x13);
    }
    FUN_00016008(auStack_138);
    pbVar17 = pbVar17 + 4;
    while (*pbVar17 != 0) {
      FUN_00016f9c(auStack_138);
      pbVar17 = pbVar17 + 1;
    }
    FUN_00016008(auStack_120);
    while (iVar15 = DAT_00017f48, iVar10 = DAT_00017f44, pbVar17[1] != 0) {
      FUN_00016f9c(auStack_120);
      pbVar17 = pbVar17 + 1;
    }
    pbVar17 = pbVar17 + 2;
    local_1a4 = (void *)0x0;
    local_1a0 = (void *)0x0;
    local_19c = (void *)0x0;
    while( true ) {
      uVar16 = uVar21;
      if (uVar21 != 0) {
        uVar16 = 1;
      }
      if (*pbVar17 == 0) {
        uVar16 = 0;
      }
      else {
        uVar16 = uVar16 & 1;
      }
      if (uVar16 == 0) break;
      FUN_00016008(auStack_108);
      local_88 = local_a8;
      local_84 = local_a8;
      FUN_00016fdc(local_a8,0x10);
      *(undefined2 *)local_88 = 0;
      pbVar19 = pbVar17;
      while( true ) {
        pbVar17 = pbVar19 + 1;
        if (*pbVar19 == 0) break;
        FUN_00016f9c(auStack_108,*pbVar19);
        FUN_0001709c(local_a8,*pbVar19);
        pbVar19 = pbVar17;
      }
      if (((bVar1 & 1) != 0) && (iVar5 = FUN_00016100(local_f4,1), iVar5 != 0)) {
        FUN_0001da62(auStack_f0,iVar5);
        bVar2 = false;
        if (local_e0 != local_dc) {
          if (*(int *)(iVar10 + 0x17d06) == 0) {
            pcVar6 = strstr(local_dc,(char *)(iVar15 + 0x17d6e));
            bVar2 = false;
            if (pcVar6 != (char *)0x0) goto LAB_00017d7e;
          }
          FUN_000171f8(local_a8,iVar5);
          bVar2 = true;
        }
LAB_00017d7e:
        FUN_00015f34(auStack_f0);
        if (((bVar2) && (uVar20 != 0)) && (uVar20 < (uint)((int)local_88 - (int)local_84 >> 1))) {
          FUN_00015f9c(local_a8,uVar20,0xffffffff);
        }
      }
      if (local_1a0 == local_19c) {
        FUN_00017568(&local_1a4,local_1a0,local_a8,auStack_1ac,1,1);
      }
      else {
        if (local_1a0 != (void *)0x0) {
          FUN_00017360(local_1a0,local_a8);
        }
        local_1a0 = (void *)((int)local_1a0 + 0x28);
      }
      FUN_00015f54(local_a8);
      uVar21 = uVar21 - 1;
      FUN_00015f34(auStack_108);
    }
    FUN_00016048(auStack_d8,auStack_138);
    FUN_00016048(auStack_c0,auStack_120);
    FUN_0001c0b4(auStack_d8,auStack_c0,&local_1a4);
    FUN_00015f34(auStack_c0);
    FUN_00015f34(auStack_d8);
    pvVar11 = local_1a4;
    pvVar18 = local_1a0;
    while (pvVar18 != pvVar11) {
      pvVar18 = (void *)((int)pvVar18 + -0x28);
      FUN_00015f54(pvVar18);
    }
    if (local_1a4 != (void *)0x0) {
      std::__node_alloc::deallocate(local_1a4,(int)local_19c - (int)local_1a4 & 0xfffffff8);
    }
    FUN_00015f34(auStack_120);
    FUN_00015f34(auStack_138);
    break;
  case 0xdf3:
    FUN_0001b68c();
    break;
  case 0xdf4:
    puVar7 = (undefined4 *)FUN_00014f60(*(undefined4 *)(param_1 + 0x1c),0);
    FUN_00014fb8(*(undefined4 *)(param_1 + 0x1c),1);
    uVar8 = FUN_0001b660(**(undefined4 **)((int)&DAT_00017ebc + DAT_00017f4c + 2));
LAB_00017e6c:
    *puVar7 = uVar8;
    break;
  case 0xdf5:
    FUN_00014fb8(*(undefined4 *)(param_1 + 0x1c),1);
    FUN_0001b6b4(**(undefined4 **)((int)&DAT_00017ed4 + DAT_00017f50 + 2));
    break;
  case 0xdf6:
    piVar9 = (int *)FUN_00014f60(*(undefined4 *)(param_1 + 0x1c),0);
    iVar10 = FUN_0001b6e8();
LAB_00017e94:
    *piVar9 = iVar10;
  }
  return 1;
}


// ===== FUN_00017f54 @ 00017f54 =====

void FUN_00017f54(int param_1)

{
  short sVar1;
  bool bVar2;
  int iVar3;
  undefined1 *puVar4;
  int iVar5;
  int iVar6;
  int iVar7;
  undefined4 uVar8;
  int iVar9;
  char cVar10;
  int iVar11;
  uint uVar12;
  ushort uVar13;
  short *psVar14;
  int iVar15;
  short *psVar16;
  bool bVar17;
  undefined4 uVar18;
  int local_60;
  short *local_58;
  undefined1 auStack_40 [20];
  undefined4 local_2c;
  
  FUN_00016008(auStack_40);
  puVar4 = (undefined1 *)FUN_00014f28(param_1);
  if (puVar4 == (undefined1 *)0x0) {
    local_60 = 0;
    bVar2 = false;
    iVar9 = DAT_000182c4;
    iVar15 = DAT_000182c0;
    iVar5 = DAT_000182bc;
    iVar3 = DAT_000182b8;
  }
  else {
    local_60 = *(int *)(puVar4 + 0x20);
    if (puVar4 != auStack_40) {
      FUN_00016390(auStack_40,*(undefined4 *)(puVar4 + 0x14),*(undefined4 *)(puVar4 + 0x10));
    }
    iVar9 = DAT_000182b4;
    if (puVar4[0x2c] == '\0') {
      if (*(int *)(DAT_000182b4 + 0x17f98) == 2) {
        iVar15 = 3000;
      }
      else {
        iVar15 = 2000;
      }
      iVar5 = FUN_00015dd0(0x7c,0x7c,0xec,0x210,0x200);
      *(int *)(param_1 + iVar5) = iVar15 + **(int **)(iVar9 + 0x1801c);
      puVar4[0x2c] = 1;
      goto LAB_0001827a;
    }
    bVar2 = true;
    iVar9 = DAT_000182c4;
    iVar15 = DAT_000182c0;
    iVar5 = DAT_000182bc;
    iVar3 = DAT_000182b8;
  }
LAB_00017fe4:
  do {
    iVar6 = FUN_00015dd0(0x10,0x10,0x14,0x18,0x10);
    iVar11 = *(int *)(iVar5 + 0x17fe2);
    psVar16 = *(short **)(param_1 + iVar6);
    psVar14 = psVar16;
    if (iVar11 != 2) {
      psVar14 = (short *)(*(int *)(iVar5 + 0x1806a) + (int)psVar16);
    }
    iVar7 = FUN_00015dd0(0x78,0x79,0xe5,0x20d,0x209);
    cVar10 = *(char *)(param_1 + iVar7);
    sVar1 = *psVar14;
    if (bVar2) {
      uVar12 = iVar11 - 3;
      if ((((uVar12 < 2) || (sVar1 != 0xe1 && sVar1 != -0x7f1f)) || (psVar14[1] != 0x304)) ||
         ((char)psVar14[2] != '\x04')) {
        if ((sVar1 != 0x4c && sVar1 != 2) && (sVar1 != 0x50 && sVar1 != 0x4d)) {
          if (sVar1 == 0x51) {
            iVar11 = FUN_00015dd0(0x2c,0x2c,0x38,0x5c,0x204);
            sVar1 = *(short *)(param_1 + iVar11);
            iVar11 = FUN_00015dd0(0x14,0x14,0x18,0x1c,0x14);
            uVar13 = sVar1 - 1;
            *(undefined4 *)(param_1 + iVar6) = *(undefined4 *)(param_1 + iVar11 + (uint)uVar13 * 4);
            iVar6 = FUN_00015dd0(0x2c,0x2c,0x38,0x5c,0x204);
            *(ushort *)(param_1 + iVar6) = uVar13;
          }
          else {
            if (sVar1 == 0x5dc || sVar1 == 0x4e) {
              FUN_0001858c(DAT_000182d0 + 0x18226,local_2c);
              iVar9 = FUN_00015dd0(0x7c,0x7c,0xec,0x210,0x200);
              *(undefined4 *)(param_1 + iVar9) = 0xffffffff;
              break;
            }
            *(short **)(param_1 + iVar6) = psVar16 + 1;
            iVar11 = FUN_000175b4(puVar4,sVar1);
            if ((iVar11 == 0) &&
               (iVar11 = FUN_0001d2f8(*(undefined4 *)(puVar4 + 0x1c),param_1 + iVar6,sVar1),
               iVar11 == 0)) {
              *(int *)(param_1 + iVar6) = *(int *)(param_1 + iVar6) + -2;
              iVar6 = (int)&DAT_000182b4 + DAT_000182d4;
              goto LAB_0001826c;
            }
          }
          goto LAB_00017fe4;
        }
        if (((char)psVar14[1] != '\x01') && ((1 < uVar12 || ((char)psVar14[1] != '\x06')))) {
          FUN_0001858c(DAT_000182cc + 0x180f0,local_2c,(int)psVar14 + (2 - local_60));
                    /* WARNING: Subroutine does not return */
          exit(1);
        }
        iVar6 = *(int *)((int)psVar14 + 3);
        psVar14 = (short *)((int)psVar14 + 7);
        if (iVar6 < 0) {
          iVar6 = -iVar6;
        }
        if (sVar1 == 0x50) {
          iVar11 = FUN_00015dd0(0x2c,0x2c,0x38,0x5c,0x204);
          uVar13 = *(ushort *)(param_1 + iVar11);
          *(ushort *)(param_1 + iVar11) = uVar13 + 1;
          iVar7 = *(int *)(iVar3 + 0x18068);
          iVar11 = FUN_00015dd0(0x14,0x14,0x18,0x1c,0x14);
          if (*(uint *)(iVar3 + 0x17fe0) < 5) {
            uVar12 = 1 << (*(uint *)(iVar3 + 0x17fe0) & 0xff);
            if ((uVar12 & 0x1b) == 0) {
              if ((uVar12 & 4) != 0) {
                local_58 = psVar14;
              }
            }
            else {
              local_58 = (short *)((int)psVar14 - iVar7);
            }
          }
          *(short **)(param_1 + iVar11 + (uint)uVar13 * 4) = local_58;
        }
        if (sVar1 == 0x50 || sVar1 == 2) {
LAB_0001819e:
          psVar14 = (short *)(local_60 + iVar6);
        }
        else {
          if (cVar10 != '\0') {
            cVar10 = '\x01';
          }
          if (sVar1 != 0x4c) {
            if ((sVar1 == 0x4d) && (cVar10 == '\0')) goto LAB_0001819e;
          }
          else if (cVar10 != '\0') goto LAB_0001819e;
        }
        if (*(int *)(iVar9 + 0x17fe6) != 2) {
          psVar14 = (short *)((int)psVar14 - *(int *)(iVar9 + 0x1806e));
        }
        uVar18 = 0x10;
        uVar8 = 0x18;
      }
      else {
        uVar8 = FUN_00019cb4(*(undefined1 *)((int)psVar14 + 5));
        iVar11 = FUN_00015dd0(0x82,0x82,0xf2,0,0);
        iVar6 = DAT_000182c8;
        *(bool *)(param_1 + iVar11) = sVar1 == -0x7f1f;
        (**(code **)(iVar6 + 0x1812c))(param_1,uVar8);
        iVar11 = *(int *)(iVar6 + 0x1809c);
        psVar14 = psVar14 + 3;
        bVar17 = iVar11 != 2;
        if (bVar17) {
          iVar11 = *(int *)(iVar6 + 0x18124);
        }
        uVar18 = 0;
        if (bVar17) {
          psVar14 = (short *)((int)psVar14 - iVar11);
        }
        uVar8 = 0;
      }
      iVar6 = FUN_00015dd0(0x10,0x10,0x14,uVar8,uVar18);
      *(short **)(param_1 + iVar6) = psVar14;
      goto LAB_00017fe4;
    }
    iVar6 = iVar15 + 0x1826e;
LAB_0001826c:
    iVar6 = (**(code **)(iVar6 + 0xc0))(param_1);
  } while (iVar6 == 0);
LAB_0001827a:
  FUN_00015f34(auStack_40);
  return;
}


// ===== _INIT_0 @ 000182e4 =====

void _INIT_0(void)

{
  int iVar1;
  int iVar2;
  int iVar3;
  undefined4 in_r3;
  undefined4 uVar4;
  int iVar5;
  
  iVar2 = DAT_00018358;
  iVar3 = DAT_00018354;
  iVar1 = DAT_00018350;
  iVar5 = DAT_00018350 + 0x18308;
  FUN_00016008(iVar5);
  uVar4 = *(undefined4 *)(iVar2 + 0x182fe);
  __aeabi_atexit(iVar5,iVar3 + 0x182fc,uVar4);
  FUN_00016008(iVar1 + 0x18320);
  __aeabi_atexit(iVar1 + 0x18320,iVar3 + 0x182fc,uVar4);
  iVar3 = DAT_0001835c;
  *(undefined4 *)(iVar1 + 0x1833c) = 0;
  *(undefined4 *)(iVar1 + 0x18340) = 0;
  *(undefined4 *)(iVar1 + 0x18344) = 0;
  __aeabi_atexit(iVar1 + 0x1833c,iVar3 + 0x18330,uVar4);
  iVar3 = DAT_00018360 + 0x1833e;
  *(undefined4 *)(FUN_000183f4 + iVar1) = 0;
  *(undefined4 *)(iVar1 + 0x183f8) = 0;
  *(undefined4 *)(iVar1 + 0x183fc) = 0;
  (*(code *)(DAT_00022ca8 + 0x22cac))(FUN_000183f4 + iVar1,iVar3,uVar4,in_r3);
  return;
}


// ===== FUN_00018364 @ 00018364 =====

void FUN_00018364(void)

{
  if (*(int *)(DAT_00018390 + 0x1836c) + 0x10U <= *(uint *)(DAT_00018390 + 0x18370)) {
    if (*(int *)(DAT_00018390 + 0x18374) + 0x20U <= *(uint *)(DAT_00018390 + 0x18378)) {
      return;
    }
  }
  FUN_0001858c(DAT_00018394 + 0x18384);
                    /* WARNING: Subroutine does not return */
  exit(1);
}


// ===== FUN_00018398 @ 00018398 =====

void FUN_00018398(int param_1,int param_2)

{
  int iVar1;
  void *pvVar2;
  
  iVar1 = DAT_000183c4;
  *(int *)(DAT_000183c4 + 0x183a6) = param_1;
  *(int *)(iVar1 + 0x183aa) = param_1 + param_2;
  pvVar2 = mmap((void *)0x0,0x1000,7,0x22,-1,0);
  *(void **)(iVar1 + 0x183ae) = pvVar2;
  *(int *)(iVar1 + 0x183b2) = (int)pvVar2 + 0x1000;
  return;
}


// ===== FUN_000183c8 @ 000183c8 =====

void FUN_000183c8(undefined4 param_1,undefined4 param_2)

{
  int *piVar1;
  
  piVar1 = (int *)(DAT_000183f0 + 0x183d4);
  FUN_00018364();
  FUN_0001dfec(param_1,*piVar1);
  FUN_0001e01c(*piVar1,param_2);
  *piVar1 = *piVar1 + 0x10;
  return;
}


// ===== FUN_000183f4 @ 000183f4 =====

void FUN_000183f4(uint param_1,int param_2,undefined4 param_3,int *param_4)

{
  int iVar1;
  int *piVar2;
  int iVar3;
  bool bVar4;
  
  FUN_00018364();
  param_1 = param_1 & 0xfffffffe;
  iVar3 = *(int *)(DAT_00018460 + 0x18418);
  FUN_0001df48(iVar3,param_1,param_2,1);
  iVar1 = param_2 << 0x1e;
  bVar4 = iVar1 != 0;
  if (bVar4) {
    iVar1 = 0x46c0;
  }
  if (bVar4) {
    *(short *)(iVar3 + param_2) = (short)iVar1;
  }
  iVar1 = DAT_00018464;
  iVar3 = iVar3 + param_2;
  if (bVar4) {
    iVar3 = iVar3 + 2;
  }
  FUN_0001e01c(iVar3,param_1 + param_2);
  piVar2 = (int *)(iVar1 + 0x1843a);
  *param_4 = *(int *)(iVar1 + 0x18442) + 1;
  *(int *)(iVar1 + 0x18442) = *(int *)(iVar1 + 0x18442) + 0x20;
  FUN_0001dfbe(param_1,*piVar2);
  FUN_0001e01c(*piVar2,param_3);
  *piVar2 = *piVar2 + 0x10;
  return;
}


// ===== FUN_00018468 @ 00018468 =====

void FUN_00018468(undefined4 param_1,undefined4 param_2)

{
  int *piVar1;
  
  piVar1 = (int *)(DAT_00018490 + 0x18474);
  FUN_00018364();
  FUN_0001e070(param_1,*piVar1);
  FUN_0001e098(*piVar1,param_2,1);
  *piVar1 = *piVar1 + 0x10;
  return;
}


// ===== FUN_00018494 @ 00018494 =====

void FUN_00018494(int param_1,uint param_2,undefined4 param_3,undefined4 *param_4)

{
  int iVar1;
  undefined2 uVar2;
  int *piVar3;
  int iVar4;
  bool bVar5;
  
  FUN_00018364();
  iVar4 = *(int *)(DAT_000184fc + 0x184b6);
  uVar2 = 1;
  FUN_0001df48(iVar4,param_1,param_2);
  bVar5 = (param_2 & 3) != 0;
  if (bVar5) {
    uVar2 = 0x46c0;
  }
  if (bVar5) {
    *(undefined2 *)(iVar4 + param_2) = uVar2;
  }
  iVar1 = DAT_00018500;
  iVar4 = iVar4 + param_2;
  if (bVar5) {
    iVar4 = iVar4 + 2;
  }
  piVar3 = (int *)(DAT_00018500 + 0x184d4);
  FUN_0001e098(iVar4,param_1 + param_2,0);
  *param_4 = *(undefined4 *)(iVar1 + 0x184dc);
  iVar4 = *piVar3;
  *(int *)(iVar1 + 0x184dc) = *(int *)(iVar1 + 0x184dc) + 0x20;
  FUN_0001e048(param_1,iVar4);
  FUN_0001e098(*piVar3,param_3,1);
  *piVar3 = *piVar3 + 0x10;
  return;
}


// ===== FUN_00018504 @ 00018504 =====

bool FUN_00018504(int param_1,int param_2)

{
  byte bVar1;
  short sVar2;
  short sVar3;
  byte *pbVar4;
  byte *pbVar5;
  
  pbVar4 = *(byte **)(param_1 + 0x14);
  pbVar5 = *(byte **)(param_2 + 0x14);
  do {
    if ((pbVar4 == *(byte **)(param_1 + 0x10)) || (pbVar5 == *(byte **)(param_2 + 0x10))) {
      return (uint)((int)*(byte **)(param_1 + 0x10) - (int)*(byte **)(param_1 + 0x14)) <
             (uint)(*(int *)(param_2 + 0x10) - (int)*(byte **)(param_2 + 0x14));
    }
    bVar1 = *pbVar5;
    pbVar5 = pbVar5 + 1;
    sVar2 = *(short *)(**(int **)(DAT_00018560 + 0x18510) + (*pbVar4 + 1) * 2);
    sVar3 = *(short *)(**(int **)(DAT_00018560 + 0x18510) + (bVar1 + 1) * 2);
    if (sVar2 < sVar3) {
      return true;
    }
    pbVar4 = pbVar4 + 1;
  } while (sVar2 <= sVar3);
  return false;
}


// ===== FUN_0001856a @ 0001856a =====

int FUN_0001856a(int param_1,__suseconds_t param_2)

{
  int iVar1;
  int iVar2;
  timeval local_10;
  
  local_10.tv_sec = param_1;
  local_10.tv_usec = param_2;
  iVar1 = gettimeofday(&local_10,(__timezone_ptr_t)0x0);
  if (iVar1 == 0) {
    iVar1 = local_10.tv_sec * 1000;
    iVar2 = __divsi3(local_10.tv_usec);
    iVar1 = iVar1 + iVar2;
  }
  else {
    iVar1 = 0;
  }
  return iVar1;
}


// ===== FUN_0001858c @ 0001858c =====

void FUN_0001858c(char *param_1,undefined4 param_2,undefined4 param_3,undefined4 param_4)

{
  char *pcVar1;
  FILE *pFVar2;
  int iVar3;
  int iVar4;
  undefined4 extraout_r1;
  undefined4 extraout_r1_00;
  int iVar5;
  int *piVar6;
  undefined4 *puVar7;
  int iVar8;
  timeval local_438;
  timezone local_430 [128];
  undefined4 uStack_c;
  undefined4 uStack_8;
  undefined4 uStack_4;
  
  uStack_c = param_2;
  uStack_8 = param_3;
  uStack_4 = param_4;
  FUN_0001d784(0);
  piVar6 = (int *)(DAT_000186a4 + 0x185b8);
  __android_log_vprint(3,DAT_000186a0 + 0x185b4,param_1,&uStack_c);
  if (*piVar6 == 0) {
    pcVar1 = getenv((char *)(DAT_000186a8 + 0x185c4));
    sprintf((char *)local_430,(char *)(DAT_000186ac + 0x185d0),pcVar1);
    remove((char *)local_430);
    pFVar2 = fopen((char *)local_430,(char *)(DAT_000186b0 + 0x185e0));
    *piVar6 = (int)pFVar2;
  }
  piVar6 = (int *)(DAT_000186b4 + 0x185ea);
  if (*piVar6 != 0) {
    local_438.tv_sec = 0;
    local_438.tv_usec = 0;
    local_430[0].tz_minuteswest = 0;
    local_430[0].tz_dsttime = 0;
    iVar3 = gettimeofday(&local_438,local_430);
    iVar5 = local_430[0].tz_minuteswest;
    if (iVar3 == 0) {
      iVar8 = local_430[0].tz_minuteswest * -0x3c + local_438.tv_sec;
      local_438.tv_sec = iVar8;
      iVar3 = __divsi3(iVar8,0xe10);
      __aeabi_uidivmod(iVar3,0x18);
      __aeabi_idivmod(iVar8,0xe10);
      iVar4 = __divsi3(extraout_r1_00,0x3c);
      if (iVar5 == 0) {
        iVar5 = DAT_000186bc + 0x1865e;
      }
      else {
        iVar5 = DAT_000186b8 + 0x18658;
      }
      fprintf((FILE *)*piVar6,(char *)(DAT_000186c0 + 0x18666),iVar5,extraout_r1,iVar4,
              iVar8 + iVar3 * -0xe10 + iVar4 * -0x3c);
    }
    puVar7 = (undefined4 *)(DAT_000186c4 + 0x18676);
    vfprintf((FILE *)*puVar7,param_1,&uStack_c);
    fputc(10,(FILE *)*puVar7);
    fflush((FILE *)*puVar7);
  }
  FUN_0001d794(0);
  return;
}


// ===== FUN_000186c8 @ 000186c8 =====

void * FUN_000186c8(int param_1,size_t *param_2)

{
  FILE *__stream;
  size_t sVar1;
  void *__ptr;
  
  __stream = fopen(*(char **)(param_1 + 0x14),(char *)(DAT_00018718 + 0x186d4));
  if (__stream == (FILE *)0x0) {
    __ptr = (void *)0x0;
  }
  else {
    fseek(__stream,0,2);
    sVar1 = ftell(__stream);
    *param_2 = sVar1;
    fseek(__stream,0,0);
    sVar1 = *param_2;
    __ptr = malloc(sVar1);
    fread(__ptr,1,sVar1,__stream);
    fclose(__stream);
  }
  return __ptr;
}


// ===== FUN_0001871c @ 0001871c =====

undefined4 FUN_0001871c(undefined4 param_1,undefined4 param_2,undefined4 param_3,code *param_4)

{
  int iVar1;
  
  iVar1 = (*param_4)();
  if (iVar1 == 0) {
    iVar1 = (*param_4)(param_1,param_3);
    if (iVar1 == 0) {
      iVar1 = (*param_4)(param_2,param_3);
      if (iVar1 != 0) {
        param_2 = param_3;
      }
      return param_2;
    }
    return param_1;
  }
  iVar1 = (*param_4)(param_2,param_3);
  if (iVar1 == 0) {
    iVar1 = (*param_4)(param_1,param_3);
    if (iVar1 != 0) {
      param_1 = param_3;
    }
    return param_1;
  }
  return param_2;
}


// ===== FUN_00018764 @ 00018764 =====

uint FUN_00018764(int *param_1,uint param_2)

{
  uint extraout_r1;
  uint uVar1;
  uint uVar2;
  
  uVar2 = DAT_0001879c * (param_1[1] - *param_1 >> 3);
  uVar1 = DAT_000187a0;
  if (DAT_000187a0 - uVar2 < param_2) {
    std::__stl_throw_length_error((char *)(DAT_000187a4 + 0x18780));
    param_2 = extraout_r1;
  }
  if (uVar2 < param_2) {
    param_2 = uVar2 + param_2;
  }
  else {
    param_2 = uVar2 * 2;
  }
  if (uVar1 < param_2) {
    return uVar1;
  }
  if (param_2 < uVar2) {
    param_2 = uVar1;
  }
  return param_2;
}


// ===== FUN_000187a8 @ 000187a8 =====

int FUN_000187a8(int param_1,int param_2)

{
  if (param_2 != param_1) {
    FUN_00016390(param_1,*(undefined4 *)(param_2 + 0x14),*(undefined4 *)(param_2 + 0x10));
  }
  return param_1;
}


// ===== FUN_000187be @ 000187be =====

void FUN_000187be(int param_1,int param_2,int param_3,undefined4 param_4,code *param_5)

{
  int iVar1;
  int iVar2;
  int iVar3;
  
  iVar1 = (param_2 + -1) - (param_2 + -1 >> 0x1f);
  while (iVar2 = iVar1 >> 1, param_3 < param_2) {
    iVar3 = iVar2 * 0x18 + param_1;
    iVar1 = (*param_5)(iVar3,param_4);
    if (iVar1 == 0) break;
    FUN_000187a8(param_2 * 0x18 + param_1,iVar3);
    iVar1 = (iVar2 + -1) - (iVar2 + -1 >> 0x1f);
    param_2 = iVar2;
  }
  FUN_000187a8(param_2 * 0x18 + param_1,param_4);
  return;
}


// ===== FUN_00018810 @ 00018810 =====

void FUN_00018810(int param_1,int param_2,int param_3,undefined4 param_4,code *param_5)

{
  int iVar1;
  int iVar2;
  int iVar3;
  undefined1 auStack_40 [28];
  
  iVar1 = param_2 + 1;
  iVar3 = param_2;
  while( true ) {
    iVar2 = iVar1 * 2;
    if (param_3 <= iVar2) break;
    iVar1 = (*param_5)(iVar1 * 0x30 + param_1,(iVar2 + -1) * 0x18 + param_1);
    if (iVar1 != 0) {
      iVar2 = iVar2 + -1;
    }
    FUN_000187a8(iVar3 * 0x18 + param_1,iVar2 * 0x18 + param_1);
    iVar1 = iVar2 + 1;
    iVar3 = iVar2;
  }
  if (iVar2 == param_3) {
    iVar1 = iVar3 * 0x18;
    iVar3 = iVar2 + -1;
    FUN_000187a8(iVar1 + param_1,iVar3 * 0x18 + param_1);
  }
  FUN_00016048(auStack_40,param_4);
  FUN_000187be(param_1,iVar3,param_2,auStack_40,param_5);
  FUN_00015f48(auStack_40);
  return;
}


// ===== FUN_00018890 @ 00018890 =====

void FUN_00018890(int param_1,int param_2,undefined4 param_3)

{
  int iVar1;
  int iVar2;
  int iVar3;
  undefined1 auStack_30 [24];
  
  if (0x2f < param_2 - param_1) {
    iVar3 = (param_2 - param_1 >> 3) * DAT_000188dc;
    iVar1 = iVar3 + -2 >> 1;
    iVar2 = iVar1 * 0x18 + param_1;
    while( true ) {
      FUN_00016048(auStack_30,iVar2);
      FUN_00018810(param_1,iVar1,iVar3,auStack_30,param_3);
      FUN_00015f48(auStack_30);
      iVar2 = iVar2 + -0x18;
      if (iVar1 == 0) break;
      iVar1 = iVar1 + -1;
    }
  }
  return;
}


// ===== FUN_000188e0 @ 000188e0 =====

void FUN_000188e0(int param_1,int param_2,undefined4 param_3,undefined4 param_4)

{
  undefined1 auStack_40 [24];
  undefined1 auStack_28 [24];
  
  param_2 = param_2 + -0x18;
  FUN_00016048(auStack_40,param_2);
  FUN_000187a8(param_2,param_1);
  FUN_00016048(auStack_28,auStack_40);
  FUN_00018810(param_1,0,(param_2 - param_1 >> 3) * DAT_00018928,auStack_28,param_4);
  FUN_00015f48(auStack_28);
  FUN_00015f48(auStack_40);
  return;
}


// ===== FUN_0001892c @ 0001892c =====

void FUN_0001892c(int param_1,uint param_2,uint param_3,undefined4 param_4,code *param_5)

{
  int iVar1;
  uint uVar2;
  int iVar3;
  undefined1 auStack_50 [24];
  undefined1 auStack_38 [28];
  
  FUN_00018890(param_1,param_2,param_5,0,0);
  iVar3 = DAT_000189b8 * ((int)(param_2 - param_1) >> 3);
  for (uVar2 = param_2; uVar2 < param_3; uVar2 = uVar2 + 0x18) {
    iVar1 = (*param_5)(uVar2,param_1);
    if (iVar1 != 0) {
      FUN_00016048(auStack_50,uVar2);
      FUN_000187a8(uVar2,param_1);
      FUN_00016048(auStack_38,auStack_50);
      FUN_00018810(param_1,0,iVar3,auStack_38,param_5);
      FUN_00015f48(auStack_38);
      FUN_00015f48(auStack_50);
    }
  }
  for (; 0x2f < (int)(param_2 - param_1); param_2 = param_2 - 0x18) {
    FUN_000188e0(param_1,param_2,0,param_5);
  }
  return;
}


// ===== FUN_000189bc @ 000189bc =====

void FUN_000189bc(int param_1,undefined4 param_2,code *param_3)

{
  int iVar1;
  int iVar2;
  
  iVar2 = param_1 + -0x18;
  while (iVar1 = (*param_3)(param_2,iVar2), iVar1 != 0) {
    FUN_000187a8(param_1,iVar2);
    param_1 = iVar2;
    iVar2 = iVar2 + -0x18;
  }
  FUN_000187a8(param_1,param_2);
  return;
}


// ===== FUN_000189ec @ 000189ec =====

void FUN_000189ec(int param_1,int param_2,undefined4 param_3,code *param_4)

{
  int iVar1;
  undefined1 auStack_30 [24];
  
  iVar1 = (*param_4)(param_3,param_1);
  if (iVar1 == 0) {
    FUN_00016048(auStack_30,param_3);
    FUN_000189bc(param_2,auStack_30,param_4);
    FUN_00015f48(auStack_30);
  }
  else {
    iVar1 = DAT_00018a48 * (param_2 - param_1 >> 3);
    for (; 0 < iVar1; iVar1 = iVar1 + -1) {
      FUN_000187a8(param_2,param_2 + -0x18);
      param_2 = param_2 + -0x18;
    }
    FUN_000187a8(param_1,param_3);
  }
  return;
}


// ===== FUN_00018a4c @ 00018a4c =====

void FUN_00018a4c(int param_1,int param_2,undefined4 param_3)

{
  int iVar1;
  undefined1 auStack_30 [28];
  
  if (param_1 != param_2) {
    for (iVar1 = param_1 + 0x18; iVar1 != param_2; iVar1 = iVar1 + 0x18) {
      FUN_00016048(auStack_30,iVar1);
      FUN_000189ec(param_1,iVar1,auStack_30,param_3);
      FUN_00015f48(auStack_30);
    }
  }
  return;
}


// ===== FUN_00018a86 @ 00018a86 =====

void FUN_00018a86(int param_1,int param_2,undefined4 param_3)

{
  int iVar1;
  undefined1 auStack_28 [24];
  
  if (param_2 - param_1 < 0x198) {
    FUN_00018a4c();
  }
  else {
    iVar1 = param_1 + 0x180;
    FUN_00018a4c(param_1,iVar1);
    for (; iVar1 != param_2; iVar1 = iVar1 + 0x18) {
      FUN_00016048(auStack_28,iVar1);
      FUN_000189bc(iVar1,auStack_28,param_3);
      FUN_00015f48(auStack_28);
    }
  }
  return;
}


// ===== FUN_00018aca @ 00018aca =====

undefined8 FUN_00018aca(undefined8 *param_1,undefined4 *param_2)

{
  undefined8 uVar1;
  undefined4 uVar2;
  undefined4 uVar3;
  undefined4 uVar4;
  undefined4 uVar5;
  undefined4 uVar6;
  undefined4 uVar7;
  undefined4 uVar8;
  
  uVar2 = *(undefined4 *)param_1;
  uVar3 = *(undefined4 *)((int)param_1 + 4);
  uVar1 = *param_1;
  uVar5 = *(undefined4 *)(param_1 + 1);
  uVar7 = *(undefined4 *)((int)param_1 + 0xc);
  uVar4 = param_2[1];
  uVar6 = param_2[2];
  uVar8 = param_2[3];
  *(undefined4 *)param_1 = *param_2;
  *(undefined4 *)((int)param_1 + 4) = uVar4;
  *(undefined4 *)(param_1 + 1) = uVar6;
  *(undefined4 *)((int)param_1 + 0xc) = uVar8;
  *param_2 = uVar2;
  param_2[1] = uVar3;
  param_2[2] = uVar5;
  param_2[3] = uVar7;
  return uVar1;
}


// ===== FUN_00018aea @ 00018aea =====

void FUN_00018aea(undefined4 *param_1,undefined4 *param_2,undefined4 param_3,undefined4 param_4)

{
  undefined4 uVar1;
  int iVar2;
  undefined4 uVar3;
  undefined4 *puVar4;
  undefined4 uVar5;
  undefined4 *puVar6;
  undefined4 uVar7;
  
  do {
    puVar6 = param_1;
    param_1 = param_2;
    param_2 = (undefined4 *)puVar6[5];
    puVar4 = (undefined4 *)param_1[5];
    if (param_2 != puVar6) {
      if (puVar4 != param_1) {
        uVar1 = *puVar6;
        *puVar6 = *param_1;
        *param_1 = uVar1;
        uVar1 = puVar6[5];
        puVar6[5] = param_1[5];
        param_1[5] = uVar1;
        uVar1 = puVar6[4];
        puVar6[4] = param_1[4];
        param_1[4] = uVar1;
        return;
      }
      uVar1 = param_1[1];
      uVar3 = param_1[2];
      uVar5 = param_1[3];
      uVar7 = *puVar6;
      *puVar6 = *param_1;
      puVar6[1] = uVar1;
      puVar6[2] = uVar3;
      puVar6[3] = uVar5;
      puVar6[5] = puVar6;
      uVar1 = puVar6[4];
      puVar6[4] = (int)puVar6 + (param_1[4] - (int)param_1);
      *param_1 = uVar7;
      param_1[5] = param_2;
      param_1[4] = uVar1;
      return;
    }
  } while (puVar4 != param_1);
  FUN_00018aca(puVar6,param_1,param_3,puVar4,param_4);
  iVar2 = puVar6[4];
  puVar6[4] = puVar6[5] + (param_1[4] - param_1[5]);
  param_1[4] = (int)param_1 + (iVar2 - puVar6[5]);
  puVar6[5] = puVar6;
  param_1[5] = param_1;
  return;
}


// ===== FUN_00018b64 @ 00018b64 =====

void FUN_00018b64(uint param_1,uint param_2,undefined4 param_3,int param_4,code *param_5)

{
  undefined4 uVar1;
  int iVar2;
  uint uVar3;
  uint uVar4;
  undefined1 auStack_40 [28];
  
LAB_00018bfc:
  if (0x197 < (int)(param_2 - param_1)) {
    if (param_4 != 0) {
      uVar1 = FUN_0001871c(param_1,(DAT_00018c08 * ((int)(param_2 - param_1) >> 3) >> 1) * 0x18 +
                                   param_1,param_2 - 0x18,param_5);
      param_4 = param_4 + -1;
      FUN_00016048(auStack_40,uVar1);
      uVar3 = param_1;
      uVar4 = param_2;
      do {
        iVar2 = (*param_5)(uVar3,auStack_40);
        if (iVar2 == 0) {
          do {
            uVar4 = uVar4 - 0x18;
            iVar2 = (*param_5)(auStack_40,uVar4);
          } while (iVar2 != 0);
          if (uVar4 <= uVar3) goto code_r0x00018bd8;
          FUN_00018aea(uVar3,uVar4);
        }
        uVar3 = uVar3 + 0x18;
      } while( true );
    }
    FUN_0001892c(param_1,param_2,param_2,0,param_5);
  }
  return;
code_r0x00018bd8:
  FUN_00015f48(auStack_40);
  FUN_00018b64(uVar3,param_2,0,param_4,param_5);
  param_2 = uVar3;
  goto LAB_00018bfc;
}


// ===== FUN_00018c0c @ 00018c0c =====

void FUN_00018c0c(undefined4 *param_1,undefined4 *param_2)

{
  undefined4 uVar1;
  undefined4 uVar2;
  int iVar3;
  undefined4 uVar4;
  int iVar5;
  undefined4 *puVar6;
  
  puVar6 = (undefined4 *)param_2[5];
  if (puVar6 == param_2) {
    uVar1 = puVar6[1];
    uVar2 = puVar6[2];
    uVar4 = puVar6[3];
    *param_1 = *puVar6;
    param_1[1] = uVar1;
    param_1[2] = uVar2;
    param_1[3] = uVar4;
    iVar3 = puVar6[4];
    iVar5 = puVar6[5];
    param_1[5] = param_1;
    param_1[4] = (int)param_1 + (iVar3 - iVar5);
    return;
  }
  param_1[5] = puVar6;
  param_1[4] = param_2[4];
  *param_1 = *param_2;
  param_2[5] = 0;
  return;
}


// ===== FUN_00018c3c @ 00018c3c =====

void FUN_00018c3c(uint *param_1,int param_2,undefined4 param_3,undefined4 param_4,int param_5,
                 char param_6)

{
  void *pvVar1;
  void *pvVar2;
  uint uVar3;
  void *pvVar4;
  uint uVar5;
  int iVar6;
  uint uVar7;
  void *pvVar8;
  uint local_2c [2];
  
  pvVar1 = (void *)FUN_00018764(param_1,param_5);
  if (DAT_00018d98 < pvVar1) {
    puts((char *)(DAT_00018da0 + 0x18c5c));
                    /* WARNING: Subroutine does not return */
    abort();
  }
  pvVar2 = pvVar1;
  if (pvVar1 != (void *)0x0) {
    local_2c[0] = (int)pvVar1 * 0x18;
    if (local_2c[0] < 0x81) {
      pvVar1 = (void *)std::__node_alloc::_M_allocate(local_2c);
    }
    else {
      pvVar1 = operator_new(local_2c[0]);
    }
    pvVar2 = (void *)__udivsi3(local_2c[0],0x18);
  }
  uVar5 = *param_1;
  uVar7 = DAT_00018d9c * ((int)(param_2 - uVar5) >> 3);
  pvVar8 = pvVar1;
  for (uVar3 = uVar7; 0 < (int)uVar3; uVar3 = uVar3 - 1) {
    if (pvVar8 != (void *)0x0) {
      *(undefined4 *)((int)pvVar8 + 0x14) = *(undefined4 *)(uVar5 + 0x14);
      FUN_00018c0c(pvVar8,uVar5);
    }
    uVar5 = uVar5 + 0x18;
    pvVar8 = (void *)((int)pvVar8 + 0x18);
  }
  pvVar8 = (void *)((uVar7 & ~((int)uVar7 >> 0x1f)) * 0x18 + (int)pvVar1);
  if (param_5 == 1) {
    if (pvVar8 != (void *)0x0) {
      FUN_00016048(pvVar8,param_3);
    }
    pvVar4 = (void *)((int)pvVar8 + 0x18);
  }
  else {
    pvVar4 = (void *)(param_5 * 0x18 + (int)pvVar8);
    for (iVar6 = DAT_00018d9c * ((int)pvVar4 - (int)pvVar8 >> 3); 0 < iVar6; iVar6 = iVar6 + -1) {
      if (pvVar8 != (void *)0x0) {
        FUN_00016048(pvVar8,param_3);
      }
      pvVar8 = (void *)((int)pvVar8 + 0x18);
    }
  }
  if (param_6 == '\0') {
    uVar5 = DAT_00018d9c * ((int)(param_1[1] - param_2) >> 3);
    pvVar8 = pvVar4;
    for (uVar3 = uVar5; 0 < (int)uVar3; uVar3 = uVar3 - 1) {
      if (pvVar8 != (void *)0x0) {
        *(undefined4 *)((int)pvVar8 + 0x14) = *(undefined4 *)(param_2 + 0x14);
        FUN_00018c0c(pvVar8,param_2);
      }
      param_2 = param_2 + 0x18;
      pvVar8 = (void *)((int)pvVar8 + 0x18);
    }
    pvVar4 = (void *)((uVar5 & ~((int)uVar5 >> 0x1f)) * 0x18 + (int)pvVar4);
  }
  pvVar8 = (void *)*param_1;
  if (pvVar8 != (void *)0x0) {
    uVar3 = param_1[2] - (int)pvVar8 & 0xfffffff8;
    if (uVar3 < 0x81) {
      std::__node_alloc::_M_deallocate(pvVar8,uVar3);
    }
    else {
      operator_delete(pvVar8);
    }
  }
  *param_1 = (uint)pvVar1;
  param_1[1] = (uint)pvVar4;
  param_1[2] = (uint)((int)pvVar2 * 0x18 + (int)pvVar1);
  return;
}


// ===== FUN_00018da4 @ 00018da4 =====

void FUN_00018da4(uint *param_1,undefined4 param_2,uint param_3,undefined4 param_4,
                 undefined4 param_5,undefined1 param_6)

{
  undefined1 auStack_38 [4];
  undefined1 auStack_34 [4];
  undefined1 auStack_30 [28];
  
  if ((param_3 < *param_1) || (param_1[1] <= param_3)) {
    FUN_00018c3c(param_1,param_2,param_3,auStack_34,param_5,param_6);
  }
  else {
    FUN_00016048(auStack_30,param_3);
    FUN_00018c3c(param_1,param_2,auStack_30,auStack_38,param_5,param_6);
    FUN_00015f48(auStack_30);
  }
  return;
}


// ===== FUN_00018df0 @ 00018df0 =====

undefined4 FUN_00018df0(int param_1,int *param_2)

{
  DIR *__dirp;
  size_t sVar1;
  dirent *pdVar2;
  int iVar3;
  int iVar4;
  undefined4 uVar5;
  int iVar6;
  int iVar7;
  undefined1 auStack_3c [4];
  undefined1 auStack_38 [16];
  undefined1 *local_28;
  undefined1 *local_24;
  
  __dirp = opendir(*(char **)(param_1 + 0x14));
  if (__dirp == (DIR *)0x0) {
    uVar5 = 0;
  }
  else {
    while (pdVar2 = readdir(__dirp), pdVar2 != (dirent *)0x0) {
      local_28 = auStack_38;
      local_24 = auStack_38;
      sVar1 = strlen(pdVar2->d_name + 8);
      FUN_00016020(auStack_38,pdVar2->d_name + 8,pdVar2->d_name + sVar1 + 8);
      iVar3 = param_2[1];
      if (iVar3 == param_2[2]) {
        FUN_00018da4(param_2,iVar3,auStack_38,auStack_3c,1,1);
      }
      else {
        if (iVar3 != 0) {
          FUN_00016048(iVar3,auStack_38);
        }
        param_2[1] = param_2[1] + 0x18;
      }
      FUN_00015f48(auStack_38);
    }
    closedir(__dirp);
    iVar3 = param_2[1];
    iVar6 = *param_2;
    iVar4 = DAT_00018eb0 * (iVar3 - iVar6 >> 3);
    if ((iVar4 == 0) || (iVar7 = 0, iVar6 == iVar3)) {
      uVar5 = 1;
    }
    else {
      for (; iVar4 != 1; iVar4 = iVar4 >> 1) {
        iVar7 = iVar7 + 1;
      }
      iVar4 = DAT_00018eb4 + 0x18e8e;
      FUN_00018b64(iVar6,iVar3,0,iVar7 << 1,iVar4);
      FUN_00018a86(iVar6,iVar3,iVar4);
      uVar5 = 1;
    }
  }
  return uVar5;
}


// ===== FUN_00018ebe @ 00018ebe =====

void FUN_00018ebe(uint param_1,uint *param_2)

{
  uint local_c;
  
  if (param_1 != 0) {
    local_c = param_1;
    if (param_1 < 0x81) {
      std::__node_alloc::_M_allocate(&local_c);
    }
    else {
      operator_new(param_1);
    }
    *param_2 = local_c;
  }
  return;
}


// ===== FUN_00018edc @ 00018edc =====

void FUN_00018edc(int *param_1)

{
  int iVar1;
  int iVar2;
  int iVar3;
  
  iVar2 = *param_1;
  iVar1 = *(int *)(iVar2 + 0xc);
  if (*(int *)(iVar2 + 0xc) == 0) {
    for (iVar3 = *(int *)(iVar2 + 4); iVar2 == *(int *)(iVar3 + 0xc); iVar3 = *(int *)(iVar3 + 4)) {
      iVar2 = iVar3;
    }
    if (*(int *)(iVar2 + 0xc) == iVar3) {
      iVar3 = iVar2;
    }
  }
  else {
    do {
      iVar3 = iVar1;
      iVar1 = *(int *)(iVar3 + 8);
    } while (*(int *)(iVar3 + 8) != 0);
  }
  *param_1 = iVar3;
  return;
}


// ===== FUN_00018f08 @ 00018f08 =====

int FUN_00018f08(int param_1,char *param_2)

{
  size_t sVar1;
  
  *(int *)(param_1 + 0x10) = param_1;
  *(int *)(param_1 + 0x14) = param_1;
  sVar1 = strlen(param_2);
  FUN_00016020(param_1,param_2,param_2 + sVar1);
  return param_1;
}


// ===== FUN_00018f26 @ 00018f26 =====

void FUN_00018f26(undefined4 param_1,void *param_2)

{
  void *pvVar1;
  
  while (param_2 != (void *)0x0) {
    FUN_00018f26(param_1,*(undefined4 *)((int)param_2 + 0xc));
    pvVar1 = *(void **)((int)param_2 + 8);
    std::__node_alloc::_M_deallocate(param_2,0x18);
    param_2 = pvVar1;
  }
  return;
}


// ===== FUN_00018f48 @ 00018f48 =====

int FUN_00018f48(int param_1)

{
  if (*(int *)(param_1 + 0x10) != 0) {
    FUN_00018f26(param_1,*(undefined4 *)(param_1 + 4));
    *(int *)(param_1 + 8) = param_1;
    *(undefined4 *)(param_1 + 4) = 0;
    *(int *)(param_1 + 0xc) = param_1;
    *(undefined4 *)(param_1 + 0x10) = 0;
  }
  return param_1;
}


// ===== FUN_00018f64 @ 00018f64 =====

void FUN_00018f64(undefined4 *param_1)

{
  char *pcVar1;
  char *pcVar2;
  char *pcVar3;
  
  pcVar2 = (char *)*param_1;
  if ((*pcVar2 == '\0') && (*(char **)(*(int *)(pcVar2 + 4) + 4) == pcVar2)) {
    pcVar3 = *(char **)(*(char **)(*(int *)(pcVar2 + 4) + 4) + 0xc);
  }
  else {
    pcVar1 = *(char **)(pcVar2 + 8);
    if (*(char **)(pcVar2 + 8) == (char *)0x0) {
      for (pcVar3 = *(char **)(pcVar2 + 4); pcVar2 == *(char **)(pcVar3 + 8);
          pcVar3 = *(char **)(pcVar3 + 4)) {
        pcVar2 = pcVar3;
      }
    }
    else {
      do {
        pcVar3 = pcVar1;
        pcVar1 = *(char **)(pcVar3 + 0xc);
      } while (*(char **)(pcVar3 + 0xc) != (char *)0x0);
    }
  }
  *param_1 = pcVar3;
  return;
}


// ===== FUN_00018f98 @ 00018f98 =====

void FUN_00018f98(undefined4 param_1,undefined4 *param_2)

{
  int iVar1;
  undefined4 uVar2;
  bool bVar3;
  uint local_c;
  
  uVar2 = 0x18;
  local_c = 0x18;
  iVar1 = std::__node_alloc::_M_allocate(&local_c);
  bVar3 = iVar1 != -0x10;
  if (bVar3) {
    uVar2 = *param_2;
  }
  if (bVar3) {
    *(undefined4 *)(iVar1 + 0x10) = uVar2;
    uVar2 = param_2[1];
  }
  if (bVar3) {
    *(undefined4 *)(iVar1 + 0x14) = uVar2;
  }
  *(undefined4 *)(iVar1 + 8) = 0;
  *(undefined4 *)(iVar1 + 0xc) = 0;
  return;
}


// ===== FUN_00018fbe @ 00018fbe =====

void FUN_00018fbe(int param_1,int *param_2)

{
  int iVar1;
  int iVar2;
  bool bVar3;
  
  iVar2 = *(int *)(param_1 + 0xc);
  *(undefined4 *)(param_1 + 0xc) = *(undefined4 *)(iVar2 + 8);
  if (*(int *)(iVar2 + 8) != 0) {
    *(int *)(*(int *)(iVar2 + 8) + 4) = param_1;
  }
  *(undefined4 *)(iVar2 + 4) = *(undefined4 *)(param_1 + 4);
  if (param_1 == *param_2) {
    *param_2 = iVar2;
  }
  else {
    iVar1 = *(int *)(param_1 + 4);
    bVar3 = param_1 == *(int *)(iVar1 + 8);
    if (bVar3) {
      *(int *)(iVar1 + 8) = iVar2;
    }
    if (!bVar3) {
      *(int *)(iVar1 + 0xc) = iVar2;
    }
  }
  *(int *)(iVar2 + 8) = param_1;
  *(int *)(param_1 + 4) = iVar2;
  return;
}


// ===== FUN_00018fea @ 00018fea =====

void FUN_00018fea(int param_1,int *param_2)

{
  int iVar1;
  int iVar2;
  bool bVar3;
  
  iVar2 = *(int *)(param_1 + 8);
  *(undefined4 *)(param_1 + 8) = *(undefined4 *)(iVar2 + 0xc);
  if (*(int *)(iVar2 + 0xc) != 0) {
    *(int *)(*(int *)(iVar2 + 0xc) + 4) = param_1;
  }
  *(undefined4 *)(iVar2 + 4) = *(undefined4 *)(param_1 + 4);
  if (param_1 == *param_2) {
    *param_2 = iVar2;
  }
  else {
    iVar1 = *(int *)(param_1 + 4);
    bVar3 = param_1 == *(int *)(iVar1 + 0xc);
    if (bVar3) {
      *(int *)(iVar1 + 0xc) = iVar2;
    }
    if (!bVar3) {
      *(int *)(iVar1 + 8) = iVar2;
    }
  }
  *(int *)(iVar2 + 0xc) = param_1;
  *(int *)(param_1 + 4) = iVar2;
  return;
}


// ===== FUN_00019016 @ 00019016 =====

void FUN_00019016(char *param_1,undefined4 *param_2)

{
  char cVar1;
  char *pcVar2;
  char *pcVar3;
  
  *param_1 = '\0';
LAB_00019096:
  while( true ) {
    if ((param_1 == (char *)*param_2) || (pcVar3 = *(char **)(param_1 + 4), *pcVar3 != '\0')) {
      *(char *)*param_2 = '\x01';
      return;
    }
    pcVar2 = *(char **)(*(int *)(pcVar3 + 4) + 8);
    if (pcVar3 == pcVar2) break;
    if (pcVar2 != (char *)0x0) {
      cVar1 = *pcVar2;
      if (cVar1 == '\0') goto LAB_00019060;
    }
    if (param_1 == *(char **)(pcVar3 + 8)) {
      FUN_00018fea(pcVar3,param_2);
      param_1 = pcVar3;
    }
    **(undefined1 **)(param_1 + 4) = 1;
    **(undefined1 **)(*(int *)(param_1 + 4) + 4) = 0;
    FUN_00018fbe(*(undefined4 *)(*(int *)(param_1 + 4) + 4),param_2);
  }
  pcVar2 = *(char **)(*(int *)(pcVar3 + 4) + 0xc);
  if (pcVar2 != (char *)0x0) {
    cVar1 = *pcVar2;
    if (cVar1 == '\0') {
LAB_00019060:
      *pcVar3 = '\x01';
      *pcVar2 = '\x01';
      **(char **)(*(int *)(param_1 + 4) + 4) = cVar1;
      param_1 = *(char **)(*(int *)(param_1 + 4) + 4);
      goto LAB_00019096;
    }
  }
  if (param_1 == *(char **)(pcVar3 + 0xc)) {
    FUN_00018fbe(pcVar3,param_2);
    param_1 = pcVar3;
  }
  **(undefined1 **)(param_1 + 4) = 1;
  **(undefined1 **)(*(int *)(param_1 + 4) + 4) = 0;
  FUN_00018fea(*(undefined4 *)(*(int *)(param_1 + 4) + 4),param_2);
  goto LAB_00019096;
}


// ===== FUN_000190b4 @ 000190b4 =====

int * FUN_000190b4(int *param_1,int param_2,int param_3,uint *param_4,int param_5,int param_6)

{
  int iVar1;
  
  if (param_3 == param_2) {
    iVar1 = FUN_00018f98(param_3);
    *(int *)(param_3 + 8) = iVar1;
    *(int *)(param_3 + 4) = iVar1;
    *(int *)(param_3 + 0xc) = iVar1;
  }
  else if ((param_6 == 0) && ((param_5 != 0 || (*param_4 < *(uint *)(param_3 + 0x10))))) {
    iVar1 = FUN_00018f98(param_2);
    *(int *)(param_3 + 8) = iVar1;
    if (param_3 == *(int *)(param_2 + 8)) {
      *(int *)(param_2 + 8) = iVar1;
    }
  }
  else {
    iVar1 = FUN_00018f98(param_2);
    *(int *)(param_3 + 0xc) = iVar1;
    if (param_3 == *(int *)(param_2 + 0xc)) {
      *(int *)(param_2 + 0xc) = iVar1;
    }
  }
  *(int *)(iVar1 + 4) = param_3;
  FUN_00019016(iVar1,param_2 + 4);
  *(int *)(param_2 + 0x10) = *(int *)(param_2 + 0x10) + 1;
  *param_1 = iVar1;
  return param_1;
}


// ===== FUN_0001911e @ 0001911e =====

int * FUN_0001911e(int *param_1,int param_2,uint *param_3)

{
  int iVar1;
  undefined1 uVar2;
  int iVar3;
  int iVar4;
  bool bVar5;
  int local_24;
  int local_20;
  int local_1c [2];
  
  bVar5 = true;
  iVar1 = *(int *)(param_2 + 4);
  iVar4 = param_2;
  while (iVar3 = iVar1, iVar3 != 0) {
    bVar5 = *(uint *)(iVar3 + 0x10) <= *param_3;
    if (bVar5) {
      iVar1 = *(int *)(iVar3 + 0xc);
    }
    else {
      iVar1 = *(int *)(iVar3 + 8);
    }
    bVar5 = !bVar5;
    iVar4 = iVar3;
  }
  local_24 = iVar4;
  if (bVar5) {
    if (iVar4 != *(int *)(param_2 + 8)) {
      FUN_00018f64(&local_24);
      goto LAB_0001916e;
    }
    FUN_000190b4(&local_20,param_2,iVar4,param_3,iVar4,0);
  }
  else {
LAB_0001916e:
    bVar5 = *param_3 <= *(uint *)(local_24 + 0x10);
    if (bVar5) {
      *param_1 = local_24;
    }
    uVar2 = 0;
    if (bVar5) goto LAB_00019196;
    FUN_000190b4(local_1c,param_2,iVar4,param_3,0,0);
    local_20 = local_1c[0];
  }
  *param_1 = local_20;
  uVar2 = 1;
LAB_00019196:
  *(undefined1 *)(param_1 + 1) = uVar2;
  return param_1;
}


// ===== FUN_0001919e @ 0001919e =====

int * FUN_0001919e(int *param_1,int param_2,int *param_3,uint *param_4)

{
  int iVar1;
  bool bVar2;
  int iVar3;
  bool bVar4;
  int iVar5;
  int iVar6;
  int local_40;
  int local_3c;
  int local_38 [2];
  int local_30 [2];
  int local_28 [2];
  int local_20 [2];
  
  iVar3 = *param_3;
  if (iVar3 == *(int *)(param_2 + 8)) {
    if (*(int *)(param_2 + 0x10) == 0) {
      FUN_0001911e(local_38,param_2,param_4);
      iVar3 = local_38[0];
      goto LAB_000192d0;
    }
    if (*param_4 < *(uint *)(iVar3 + 0x10)) {
LAB_0001925e:
      iVar6 = 0;
      iVar1 = iVar3;
      iVar5 = iVar3;
      goto LAB_000192b4;
    }
    if (*param_4 <= *(uint *)(iVar3 + 0x10)) goto LAB_000192d0;
    local_3c = iVar3;
    FUN_00018edc(&local_3c);
    if (local_3c != param_2) {
      if (*(uint *)(local_3c + 0x10) <= *param_4) {
        FUN_0001911e(local_30,param_2,param_4);
        iVar3 = local_30[0];
        goto LAB_000192d0;
      }
      iVar6 = *param_3;
      iVar3 = local_3c;
      goto LAB_00019256;
    }
    iVar1 = *param_3;
    param_2 = local_3c;
    iVar3 = iVar1;
  }
  else {
    if (iVar3 != param_2) {
      local_40 = iVar3;
      FUN_00018f64(&local_40);
      iVar3 = *param_3;
      bVar4 = *param_4 < *(uint *)(iVar3 + 0x10);
      if ((!bVar4) || (iVar6 = local_40, *param_4 <= *(uint *)(local_40 + 0x10))) {
        local_3c = iVar3;
        FUN_00018edc(&local_3c);
        bVar2 = false;
        if (!bVar4) {
          if (*(uint *)(*param_3 + 0x10) < *param_4) {
            if ((local_3c == param_2) || (*param_4 < *(uint *)(local_3c + 0x10))) {
              iVar6 = *param_3;
              if (*(int *)(iVar6 + 0xc) != 0) {
                iVar6 = 0;
                iVar1 = local_3c;
                iVar5 = local_3c;
                goto LAB_000192b4;
              }
              goto LAB_000192a4;
            }
            bVar2 = true;
          }
          else {
            bVar2 = false;
          }
        }
        if (bVar4 == bVar2) {
          iVar3 = *param_3;
        }
        else {
          FUN_0001911e(local_20,param_2,param_4);
          iVar3 = local_20[0];
        }
LAB_000192d0:
        *param_1 = iVar3;
        return param_1;
      }
LAB_00019256:
      if (*(int *)(iVar6 + 0xc) != 0) goto LAB_0001925e;
LAB_000192a4:
      iVar1 = iVar6;
      iVar5 = 0;
      goto LAB_000192b4;
    }
    iVar1 = *(int *)(iVar3 + 0xc);
    param_2 = iVar3;
    if (*param_4 <= *(uint *)(iVar1 + 0x10)) {
      FUN_0001911e(local_28,iVar3,param_4);
      iVar3 = local_28[0];
      goto LAB_000192d0;
    }
  }
  iVar5 = 0;
  iVar6 = iVar3;
LAB_000192b4:
  FUN_000190b4(param_1,param_2,iVar1,param_4,iVar5,iVar6);
  return param_1;
}


// ===== FUN_000192da @ 000192da =====

int FUN_000192da(int param_1,uint *param_2)

{
  int iVar1;
  int local_20;
  int local_1c;
  uint local_18 [3];
  
  local_1c = param_1;
  iVar1 = *(int *)(param_1 + 4);
  while (iVar1 != 0) {
    if (*(uint *)(iVar1 + 0x10) < *param_2) {
      iVar1 = *(int *)(iVar1 + 0xc);
    }
    else {
      local_1c = iVar1;
      iVar1 = *(int *)(iVar1 + 8);
    }
  }
  if ((local_1c == param_1) || (*param_2 < *(uint *)(local_1c + 0x10))) {
    local_18[0] = *param_2;
    local_18[1] = 0;
    FUN_0001919e(&local_20,param_1,&local_1c,local_18);
    local_1c = local_20;
  }
  return local_1c + 0x14;
}


// ===== FUN_00019324 @ 00019324 =====

undefined4 FUN_00019324(undefined4 param_1)

{
  int iVar1;
  undefined4 *puVar2;
  undefined4 uVar3;
  int iVar4;
  uint local_24;
  undefined1 auStack_20 [32];
  
  FUN_00016048(auStack_20,param_1);
  local_24 = FUN_0001d836(auStack_20);
  FUN_00015f34(auStack_20);
  iVar4 = DAT_00019388 + 0x19346;
  iVar1 = *(int *)(DAT_00019388 + 0x1934a);
  while (iVar1 != 0) {
    if (*(uint *)(iVar1 + 0x10) < local_24) {
      iVar1 = *(int *)(iVar1 + 0xc);
    }
    else {
      iVar4 = iVar1;
      iVar1 = *(int *)(iVar1 + 8);
    }
  }
  if ((iVar4 != DAT_0001938c + 0x19364) && (local_24 < *(uint *)(iVar4 + 0x10))) {
    iVar4 = DAT_0001938c + 0x19364;
  }
  if (iVar4 == DAT_00019390 + 0x19374) {
    uVar3 = 0;
  }
  else {
    puVar2 = (undefined4 *)FUN_000192da(DAT_00019390 + 0x19374,&local_24);
    uVar3 = *puVar2;
  }
  return uVar3;
}


// ===== FUN_00019394 @ 00019394 =====

void FUN_00019394(undefined4 param_1,int param_2)

{
  void *pvVar1;
  undefined4 *puVar2;
  int iVar3;
  int iVar4;
  int iVar5;
  uint local_39c;
  undefined1 auStack_398 [24];
  undefined1 auStack_380 [24];
  undefined1 auStack_368 [24];
  undefined1 auStack_350 [24];
  undefined1 auStack_338 [24];
  undefined1 auStack_320 [24];
  undefined1 auStack_308 [24];
  undefined1 auStack_2f0 [24];
  undefined1 auStack_2d8 [24];
  undefined1 auStack_2c0 [24];
  undefined1 auStack_2a8 [24];
  undefined1 auStack_290 [24];
  undefined1 auStack_278 [24];
  undefined1 auStack_260 [24];
  undefined1 auStack_248 [24];
  undefined1 auStack_230 [24];
  undefined1 auStack_218 [24];
  undefined1 auStack_200 [24];
  undefined1 auStack_1e8 [24];
  undefined1 auStack_1d0 [24];
  undefined1 auStack_1b8 [24];
  undefined1 auStack_1a0 [24];
  undefined1 auStack_188 [24];
  undefined1 auStack_170 [24];
  undefined1 auStack_158 [24];
  undefined1 auStack_140 [24];
  undefined1 auStack_128 [24];
  undefined1 auStack_110 [24];
  undefined1 auStack_f8 [24];
  undefined1 auStack_e0 [24];
  undefined1 auStack_c8 [24];
  undefined1 auStack_b0 [24];
  undefined1 auStack_98 [24];
  undefined1 auStack_80 [24];
  undefined1 auStack_68 [24];
  char acStack_50 [64];
  
  iVar5 = DAT_00019690;
  iVar4 = DAT_00019690 + 0x193a2;
  if (*(int *)(DAT_00019690 + 0x193b2) != 0) {
    sprintf(acStack_50,(char *)(DAT_00019694 + 0x193b2),param_1);
    FUN_00018f08(auStack_398,acStack_50);
    local_39c = FUN_0001d836(auStack_398);
    FUN_00015f34(auStack_398);
    iVar5 = *(int *)(iVar5 + 0x193a6);
    while (iVar3 = iVar5, iVar3 != 0) {
      if (*(uint *)(iVar3 + 0x10) < local_39c) {
        iVar5 = *(int *)(iVar3 + 0xc);
      }
      else {
        iVar5 = *(int *)(iVar3 + 8);
        iVar4 = iVar3;
      }
    }
    if ((iVar4 != DAT_00019698 + 0x193ea) && (local_39c < *(uint *)(iVar4 + 0x10))) {
      iVar4 = DAT_00019698 + 0x193ea;
    }
    iVar5 = DAT_0001969c + 0x193fa;
    if (iVar4 != iVar5) {
      FUN_00016048(auStack_380,param_2);
      FUN_0001d8a0(auStack_368,auStack_380);
      FUN_000187a8(param_2,auStack_368);
      FUN_00015f34(auStack_368);
      FUN_00015f34(auStack_380);
      FUN_00016048(auStack_350,param_2);
      iVar4 = DAT_000196a0 + 0x19434;
      FUN_00018f08(auStack_338,DAT_000196a4 + 0x19436);
      FUN_00018f08(auStack_320,iVar4);
      FUN_0001ddb0(auStack_308,auStack_350,auStack_338,auStack_320);
      FUN_000187a8(param_2,auStack_308);
      FUN_00015f34(auStack_308);
      FUN_00015f34(auStack_320);
      FUN_00015f34(auStack_338);
      FUN_00015f34(auStack_350);
      FUN_00016048(auStack_2f0,param_2);
      FUN_00018f08(auStack_2d8,DAT_000196a8 + 0x1947c);
      FUN_00018f08(auStack_2c0,iVar4);
      FUN_0001ddb0(auStack_2a8,auStack_2f0,auStack_2d8,auStack_2c0);
      FUN_000187a8(param_2,auStack_2a8);
      FUN_00015f34(auStack_2a8);
      FUN_00015f34(auStack_2c0);
      FUN_00015f34(auStack_2d8);
      FUN_00015f34(auStack_2f0);
      FUN_00016048(auStack_290,param_2);
      FUN_00018f08(auStack_278,DAT_000196ac + 0x194c2);
      FUN_00018f08(auStack_260,iVar4);
      FUN_0001ddb0(auStack_248,auStack_290,auStack_278,auStack_260);
      FUN_000187a8(param_2,auStack_248);
      FUN_00015f34(auStack_248);
      FUN_00015f34(auStack_260);
      FUN_00015f34(auStack_278);
      FUN_00015f34(auStack_290);
      FUN_00016048(auStack_230,param_2);
      FUN_00018f08(auStack_218,DAT_000196b0 + 0x19508);
      FUN_00018f08(auStack_200,iVar4);
      FUN_0001ddb0(auStack_1e8,auStack_230,auStack_218,auStack_200);
      FUN_000187a8(param_2,auStack_1e8);
      FUN_00015f34(auStack_1e8);
      FUN_00015f34(auStack_200);
      FUN_00015f34(auStack_218);
      FUN_00015f34(auStack_230);
      FUN_00016048(auStack_1d0,param_2);
      FUN_00018f08(auStack_1b8,DAT_000196b4 + 0x1954e);
      FUN_00018f08(auStack_1a0,iVar4);
      FUN_0001ddb0(auStack_188,auStack_1d0,auStack_1b8,auStack_1a0);
      FUN_000187a8(param_2,auStack_188);
      FUN_00015f34(auStack_188);
      FUN_00015f34(auStack_1a0);
      FUN_00015f34(auStack_1b8);
      FUN_00015f34(auStack_1d0);
      FUN_00016048(auStack_170,param_2);
      FUN_00018f08(auStack_158,DAT_000196b8 + 0x19594);
      FUN_00018f08(auStack_140,iVar4);
      FUN_0001ddb0(auStack_128,auStack_170,auStack_158,auStack_140);
      FUN_000187a8(param_2,auStack_128);
      FUN_00015f34(auStack_128);
      FUN_00015f34(auStack_140);
      FUN_00015f34(auStack_158);
      FUN_00015f34(auStack_170);
      FUN_00016048(auStack_110,param_2);
      FUN_00018f08(auStack_f8,DAT_000196bc + 0x195da);
      FUN_00018f08(auStack_e0,iVar4);
      FUN_0001ddb0(auStack_c8,auStack_110,auStack_f8,auStack_e0);
      FUN_000187a8(param_2,auStack_c8);
      FUN_00015f34(auStack_c8);
      FUN_00015f34(auStack_e0);
      FUN_00015f34(auStack_f8);
      FUN_00015f34(auStack_110);
      FUN_00016048(auStack_b0,param_2);
      FUN_00018f08(auStack_98,DAT_000196c0 + 0x19620);
      FUN_00018f08(auStack_80,DAT_000196c4 + 0x1962a);
      FUN_0001ddb0(auStack_68,auStack_b0,auStack_98,auStack_80);
      FUN_000187a8(param_2,auStack_68);
      FUN_00015f34(auStack_68);
      FUN_00015f34(auStack_80);
      FUN_00015f34(auStack_98);
      FUN_00015f34(auStack_b0);
      pvVar1 = operator_new__(((*(int *)(param_2 + 0x10) - *(int *)(param_2 + 0x14)) + 1) * 2);
      FUN_0001d81c(pvVar1,*(undefined4 *)(param_2 + 0x14));
      puVar2 = (undefined4 *)FUN_000192da(iVar5,&local_39c);
      if ((void *)*puVar2 != (void *)0x0) {
        operator_delete__((void *)*puVar2);
      }
      puVar2 = (undefined4 *)FUN_000192da(DAT_000196c8 + 0x19686,&local_39c);
      *puVar2 = pvVar1;
    }
  }
  return;
}


// ===== FUN_000196cc @ 000196cc =====

void FUN_000196cc(undefined4 param_1,int param_2)

{
  void *pvVar1;
  undefined4 *puVar2;
  undefined4 local_2c;
  undefined1 auStack_28 [24];
  
  pvVar1 = operator_new__(((*(int *)(param_2 + 0x10) - *(int *)(param_2 + 0x14)) + 1) * 2);
  FUN_00016048(auStack_28,param_1);
  local_2c = FUN_0001d836(auStack_28);
  FUN_00015f34(auStack_28);
  FUN_0001d81c(pvVar1,*(undefined4 *)(param_2 + 0x14));
  puVar2 = (undefined4 *)FUN_000192da(DAT_00019718 + 0x1970e,&local_2c);
  *puVar2 = pvVar1;
  return;
}


// ===== FUN_0001971c @ 0001971c =====

void FUN_0001971c(int param_1,int param_2)

{
  char *pcVar1;
  char *pcVar2;
  uint uVar3;
  char *pcVar4;
  int iVar5;
  char local_80 [16];
  char *local_70;
  char *local_6c;
  undefined1 local_68 [16];
  undefined1 *local_58;
  undefined1 *local_54;
  undefined1 auStack_50 [24];
  undefined1 auStack_38 [28];
  
  local_70 = local_80;
  local_6c = local_80;
  FUN_00015fd8(local_80,0x10);
  *local_70 = '\0';
  for (iVar5 = 0; iVar5 != param_2; iVar5 = iVar5 + 1) {
    if ((*(char *)(param_1 + iVar5) == '\n' || *(char *)(param_1 + iVar5) == '\r') ||
       (iVar5 == param_2 + -1)) {
      if (iVar5 == param_2 + -1) {
        FUN_00016f9c(local_80);
      }
      pcVar4 = local_6c;
      if (3 < (uint)((int)local_70 - (int)local_6c)) {
        if ((byte)(*local_6c + 0xbfU) < 0x3a) {
          pcVar1 = strchr(local_6c,0x20);
          pcVar2 = pcVar1;
          if (pcVar1 != (char *)0x0) {
            pcVar2 = (char *)0x1;
          }
          if (pcVar4 < pcVar1) {
            uVar3 = (uint)pcVar2 & 1;
          }
          else {
            uVar3 = 0;
          }
          if (uVar3 != 0) {
            local_58 = local_68;
            local_54 = local_68;
            FUN_00015fd8(local_68,0x10);
            *local_58 = 0;
            for (; pcVar4 < pcVar1; pcVar4 = pcVar4 + 1) {
              FUN_00016f9c(local_68,*pcVar4);
            }
            if (local_58 + (1 - (int)local_54) < local_70 + -(int)local_6c) {
              FUN_00016048(auStack_38,local_68);
              FUN_00018f08(auStack_50,pcVar4 + 1);
              FUN_000196cc(auStack_38,auStack_50);
              FUN_00015f34(auStack_50);
              FUN_00015f34(auStack_38);
            }
            FUN_00015f34(local_68);
          }
        }
        if (local_6c != local_70) {
          *local_6c = '\0';
          local_70 = local_6c;
        }
      }
    }
    else {
      FUN_00016f9c(local_80);
    }
  }
  FUN_00015f34(local_80);
  return;
}


// ===== FUN_00019824 @ 00019824 =====

void FUN_00019824(void)

{
  int iVar1;
  int iVar2;
  int iVar3;
  int local_2f0 [4];
  undefined1 auStack_2e0 [24];
  undefined1 auStack_2c8 [24];
  undefined1 auStack_2b0 [24];
  undefined1 auStack_298 [24];
  undefined1 auStack_280 [24];
  undefined1 auStack_268 [24];
  undefined1 auStack_250 [24];
  undefined1 auStack_238 [24];
  undefined1 auStack_220 [24];
  undefined1 auStack_208 [24];
  undefined1 auStack_1f0 [24];
  undefined1 auStack_1d8 [24];
  undefined1 auStack_1c0 [24];
  undefined1 auStack_1a8 [24];
  undefined1 auStack_190 [24];
  undefined1 auStack_178 [24];
  undefined1 auStack_160 [24];
  undefined1 auStack_148 [24];
  undefined1 auStack_130 [24];
  undefined1 auStack_118 [24];
  undefined1 auStack_100 [24];
  undefined1 auStack_e8 [24];
  undefined1 auStack_d0 [24];
  undefined1 auStack_b8 [24];
  undefined1 auStack_a0 [24];
  undefined1 auStack_88 [24];
  undefined1 auStack_70 [24];
  undefined1 auStack_58 [24];
  undefined1 auStack_40 [24];
  undefined1 auStack_28 [24];
  
  iVar1 = DAT_00019ae0;
  iVar2 = DAT_00019ae0 + 0x19832;
  local_2f0[0] = *(int *)(DAT_00019ae0 + 0x1983a);
  while (local_2f0[0] != iVar2) {
    if (*(void **)(local_2f0[0] + 0x14) != (void *)0x0) {
      operator_delete__(*(void **)(local_2f0[0] + 0x14));
    }
    FUN_00018edc(local_2f0);
  }
  if (*(int *)(iVar1 + 0x19842) != 0) {
    FUN_00018f26(iVar2,*(undefined4 *)(iVar1 + 0x19836));
    *(int *)(iVar1 + 0x1983a) = iVar2;
    *(undefined4 *)(iVar1 + 0x19836) = 0;
    *(int *)(iVar1 + 0x1983e) = iVar2;
    *(undefined4 *)(iVar1 + 0x19842) = 0;
  }
  FUN_00018f08(auStack_2e0,DAT_00019ae4 + 0x19868);
  FUN_00018f08(auStack_2c8,DAT_00019ae8 + 0x19872);
  FUN_000196cc(auStack_2e0,auStack_2c8);
  FUN_00015f34(auStack_2c8);
  FUN_00015f34(auStack_2e0);
  FUN_00018f08(auStack_2b0,DAT_00019aec + 0x19890);
  FUN_00018f08(auStack_298,DAT_00019af0 + 0x1989a);
  FUN_000196cc(auStack_2b0,auStack_298);
  FUN_00015f34(auStack_298);
  FUN_00015f34(auStack_2b0);
  FUN_00018f08(auStack_280,DAT_00019af4 + 0x198b8);
  iVar1 = FUN_00014eec();
  if (iVar1 == 0) {
    iVar1 = DAT_00019af8 + 0x198c6;
  }
  else {
    iVar1 = DAT_00019afc + 0x198cc;
  }
  FUN_00018f08(auStack_268,iVar1);
  FUN_000196cc(auStack_280,auStack_268);
  FUN_00015f34(auStack_268);
  FUN_00015f34(auStack_280);
  iVar1 = DAT_00019b04;
  FUN_00018f08(auStack_250,DAT_00019b00 + 0x198ee);
  iVar2 = DAT_00019b0c;
  FUN_00018f08(auStack_238,DAT_00019b08 + 0x198fa);
  FUN_000196cc(auStack_250,auStack_238);
  FUN_00015f34(auStack_238);
  FUN_00015f34(auStack_250);
  FUN_00018f08(auStack_220,DAT_00019b10 + 0x1991a);
  FUN_00018f08(auStack_208,DAT_00019b14 + 0x19926);
  FUN_000196cc(auStack_220,auStack_208);
  FUN_00015f34(auStack_208);
  FUN_00015f34(auStack_220);
  FUN_00018f08(auStack_1f0,DAT_00019b18 + 0x19944);
  FUN_00018f08(auStack_1d8,DAT_00019b1c + 0x1994e);
  FUN_000196cc(auStack_1f0,auStack_1d8);
  FUN_00015f34(auStack_1d8);
  FUN_00015f34(auStack_1f0);
  FUN_00018f08(auStack_1c0,DAT_00019b20 + 0x1996c);
  FUN_00018f08(auStack_1a8,DAT_00019b24 + 0x19976);
  FUN_000196cc(auStack_1c0,auStack_1a8);
  FUN_00015f34(auStack_1a8);
  FUN_00015f34(auStack_1c0);
  FUN_00018f08(auStack_190,DAT_00019b28 + 0x19994);
  FUN_00018f08(auStack_178,DAT_00019b2c + 0x1999e);
  FUN_000196cc(auStack_190,auStack_178);
  FUN_00015f34(auStack_178);
  FUN_00015f34(auStack_190);
  FUN_00018f08(auStack_160,DAT_00019b30 + 0x199bc);
  FUN_00018f08(auStack_148,DAT_00019b34 + 0x199c6);
  FUN_000196cc(auStack_160,auStack_148);
  FUN_00015f34(auStack_148);
  FUN_00015f34(auStack_160);
  iVar3 = 0;
  FUN_00018f08(auStack_130,DAT_00019b38 + 0x199e6);
  FUN_00018f08(auStack_118,DAT_00019b3c + 0x199f0);
  FUN_000196cc(auStack_130,auStack_118);
  FUN_00015f34(auStack_118);
  FUN_00015f34(auStack_130);
  FUN_00018f08(auStack_100,DAT_00019b40 + 0x19a0e);
  FUN_00018f08(auStack_e8,DAT_00019b44 + 0x19a18);
  FUN_000196cc(auStack_100,auStack_e8);
  FUN_00015f34(auStack_e8);
  FUN_00015f34(auStack_100);
  FUN_00018f08(auStack_d0,DAT_00019b48 + 0x19a36);
  FUN_00018f08(auStack_b8,DAT_00019b4c + 0x19a40);
  FUN_000196cc(auStack_d0,auStack_b8);
  FUN_00015f34(auStack_b8);
  FUN_00015f34(auStack_d0);
  FUN_00018f08(auStack_a0,DAT_00019b50 + 0x19a5e);
  FUN_00018f08(auStack_88,DAT_00019b54 + 0x19a68);
  FUN_000196cc(auStack_a0,auStack_88);
  FUN_00015f34(auStack_88);
  FUN_00015f34(auStack_a0);
  FUN_00018f08(auStack_70,DAT_00019b58 + 0x19a86);
  FUN_00018f08(auStack_58,DAT_00019b5c + 0x19a90);
  FUN_000196cc(auStack_70,auStack_58);
  FUN_00015f34(auStack_58);
  FUN_00015f34(auStack_70);
  do {
    sprintf((char *)local_2f0,(char *)(iVar1 + 0x19918),iVar3);
    FUN_00018f08(auStack_40,local_2f0);
    FUN_00018f08(auStack_28,iVar2 + 0x19924);
    FUN_000196cc(auStack_40,auStack_28);
    FUN_00015f34(auStack_28);
    iVar3 = iVar3 + 1;
    FUN_00015f34(auStack_40);
  } while (iVar3 != 0x6c);
  return;
}


// ===== _INIT_1 @ 00019b60 =====

void _INIT_1(void)

{
  int iVar1;
  int iVar2;
  undefined4 uVar3;
  undefined4 *puVar4;
  undefined4 local_20;
  undefined4 uStack_1c;
  undefined4 uStack_18;
  undefined4 uStack_14;
  
  memset(&local_20,0,0x10);
  iVar1 = DAT_00019ba4;
  puVar4 = (undefined4 *)(DAT_00019ba4 + 0x19b7e);
  *puVar4 = local_20;
  *(undefined4 *)(iVar1 + 0x19b82) = uStack_1c;
  *(undefined4 *)(iVar1 + 0x19b86) = uStack_18;
  *(undefined4 *)(iVar1 + 0x19b8a) = uStack_14;
  iVar2 = DAT_00019ba8 + 0x19b8c;
  uVar3 = *(undefined4 *)(DAT_00019bac + 0x19b8e);
  *(undefined1 *)puVar4 = 0;
  *(undefined4 *)(iVar1 + 0x19b82) = 0;
  *(undefined4 **)(iVar1 + 0x19b86) = puVar4;
  *(undefined4 **)(iVar1 + 0x19b8a) = puVar4;
  *(undefined4 *)(iVar1 + 0x19b8e) = 0;
  (*(code *)(DAT_00022ca8 + 0x22cac))(puVar4,iVar2,uVar3);
  return;
}


// ===== FUN_00019bb0 @ 00019bb0 =====

void FUN_00019bb0(int param_1,uint param_2,uint param_3,uint param_4,uint param_5,uint param_6)

{
  int iVar1;
  undefined4 uVar2;
  int iVar3;
  int iVar4;
  undefined4 unaff_r4;
  undefined4 *puVar5;
  undefined4 unaff_r5;
  undefined4 unaff_r6;
  undefined4 unaff_r7;
  int iVar6;
  undefined4 unaff_r8;
  int iVar7;
  float fVar8;
  uint uVar9;
  uint uVar10;
  float fVar11;
  undefined4 unaff_s16;
  undefined8 uVar12;
  
  fVar11 = DAT_00019cac;
  fVar8 = ((float)param_3 / (float)param_5) * DAT_00019cac;
  uVar9 = (uint)(0.0 < fVar8) * (int)fVar8;
  fVar8 = ((float)param_4 / (float)param_6) * DAT_00019cac;
  uVar10 = (uint)(0.0 < fVar8) * (int)fVar8;
  if (uVar9 < 0x21) {
    iVar6 = 1;
    if (0x20 < uVar10) {
      if (uVar10 - 0x21 < 0x22) {
        iVar6 = 2;
      }
      else {
        iVar6 = 3;
      }
    }
  }
  else if (uVar9 - 0x21 < 0x22) {
    iVar6 = 4;
    if (0x20 < uVar10) {
      if (uVar10 - 0x21 < 0x22) {
        iVar6 = 5;
      }
      else {
        iVar6 = 6;
      }
    }
  }
  else {
    iVar6 = 7;
    if (0x20 < uVar10) {
      if (uVar10 - 0x21 < 0x22) {
        iVar6 = 8;
      }
      else {
        iVar6 = 9;
      }
    }
  }
  uVar2 = FUN_0001856a();
  iVar4 = DAT_00019cb0 + 0x19c5a;
  *(undefined4 *)(iVar4 + iVar6 * 4) = uVar2;
  if (param_1 < 4 && param_2 < 2) {
    iVar4 = iVar4 + (param_1 + param_2 * 4) * 8;
    *(int *)(iVar4 + 0x28) = iVar6;
    *(undefined4 *)(iVar4 + 0x2c) = uVar2;
  }
  if (param_1 == 2) {
    fVar8 = (float)uVar9 / fVar11;
    fVar11 = (float)uVar10 / fVar11;
    uVar12 = CONCAT44(unaff_r4,unaff_s16);
    iVar6 = *(int *)(DAT_0001b960 + 0x1b80a);
    if (iVar6 != -1) {
      puVar5 = (undefined4 *)(DAT_0001b964 + 0x1bcd2);
      iVar7 = *(int *)(DAT_0001b964 + 0x1bd46);
      for (iVar4 = 0; iVar1 = DAT_0001b96c, iVar4 != iVar7; iVar4 = iVar4 + 1) {
        iVar3 = FUN_0001b6f4(fVar8,fVar11,puVar5[-3],puVar5[-2],puVar5[-1],*puVar5);
        iVar1 = DAT_0001b968;
        puVar5 = puVar5 + 4;
        if (iVar3 != 0) {
          *(int *)(DAT_0001b968 + 0x1bce4) = iVar4 + iVar6 * 8;
          uVar2 = FUN_0001856a();
          *(undefined4 *)(iVar1 + 0x1bce0) = uVar2;
          *(undefined4 *)(iVar1 + 0x1bd7c) = 3;
          return;
        }
      }
      iVar6 = FUN_0001b6f4(fVar8,fVar11,*(undefined4 *)(DAT_0001b96c + 0x1bda0),
                           *(undefined4 *)(DAT_0001b96c + 0x1bda4),
                           *(undefined4 *)(DAT_0001b96c + 0x1bda8),
                           *(undefined4 *)(DAT_0001b96c + 0x1bdac));
      if (iVar6 == 0) {
        if (1 < *(int *)((int)&DAT_0001bd08 + iVar1)) {
          iVar4 = FUN_0001b744(fVar8,fVar11,*(undefined4 *)(&LAB_0001bdb0 + iVar1),
                               *(undefined4 *)((int)&DAT_0001bdb4 + iVar1),
                               *(undefined4 *)((int)&DAT_0001bdb8 + iVar1),
                               *(undefined4 *)((int)&DAT_0001bdbc + iVar1),
                               *(undefined4 *)((int)&DAT_0001bdc0 + iVar1),
                               *(undefined4 *)((int)&DAT_0001bdc4 + iVar1),
                               *(undefined4 *)((int)&DAT_0001bdc8 + iVar1),
                               *(undefined4 *)(iVar1 + 0x1bdcc),uVar12,unaff_r5,unaff_r6,unaff_r7,
                               unaff_r8);
          iVar6 = DAT_0001b970;
          if (iVar4 == 0) {
            iVar4 = FUN_0001b744(fVar8,fVar11,*(undefined4 *)(iVar1 + 0x1bdd4),
                                 *(undefined4 *)(iVar1 + 0x1bdd8),*(undefined4 *)(iVar1 + 0x1bddc),
                                 *(undefined4 *)((int)&DAT_0001bde0 + iVar1),
                                 *(undefined4 *)(iVar1 + 0x1bde4),*(undefined4 *)(iVar1 + 0x1bde8),
                                 *(undefined4 *)(iVar1 + 0x1bdec),*(undefined4 *)(iVar1 + 0x1bdf0),
                                 uVar12,unaff_r5,unaff_r6,unaff_r7,unaff_r8);
            iVar6 = DAT_0001b97c;
            if (iVar4 != 0) {
              iVar4 = *(int *)(DAT_0001b97c + 0x1b944) + 1;
              if (*(int *)(DAT_0001b97c + 0x1b944) == *(int *)((int)&DAT_0001bd08 + iVar1) + -1) {
                iVar4 = 0;
              }
              *(int *)(DAT_0001b97c + 0x1b944) = iVar4;
              *(int *)(iVar6 + 0x1b948) = iVar4 << 3;
              *(undefined4 *)(iVar1 + 0x1bdf4) = 3;
            }
          }
          else {
            iVar4 = *(int *)(DAT_0001b970 + 0x1b8e0);
            *(int *)(DAT_0001b970 + 0x1b8e0) = iVar4 + -1;
            if (iVar4 == 0) {
              *(int *)(iVar6 + 0x1b8e0) = *(int *)((int)&DAT_0001bd08 + iVar1) + -1;
            }
            *(int *)(DAT_0001b974 + 0x1b8f8) = *(int *)(DAT_0001b974 + 0x1b8f4) << 3;
            *(undefined4 *)(FUN_0001be60 + DAT_0001b978 + 4) = 3;
          }
        }
      }
      else {
        *(undefined4 *)((int)&DAT_0001bd00 + iVar1 + 4) = 0xfffffffe;
        uVar2 = FUN_0001856a();
        *(undefined4 *)((int)&DAT_0001bd00 + iVar1) = uVar2;
      }
    }
    return;
  }
  return;
}


// ===== FUN_00019cb4 @ 00019cb4 =====

bool FUN_00019cb4(int param_1)

{
  uint uVar1;
  int iVar2;
  
  iVar2 = *(int *)(DAT_00019cd0 + 0x19cbc + param_1 * 4);
  uVar1 = FUN_0001856a();
  return uVar1 < iVar2 + 0x96U;
}


// ===== FUN_00019cd4 @ 00019cd4 =====

bool FUN_00019cd4(int param_1,int param_2)

{
  uint uVar1;
  
  uVar1 = FUN_0001856a();
  if (((*(int *)(DAT_00019d20 + 0x19d1c) == param_1) &&
      (*(uint *)(DAT_00019d20 + 0x19d18) < *(uint *)((int)&DAT_00019d20 + DAT_00019d20))) &&
     (param_2 + *(uint *)((int)&DAT_00019d20 + DAT_00019d20) <= uVar1)) {
    return true;
  }
  if (*(int *)(DAT_00019d24 + 0x19d54) != param_1) {
    return false;
  }
  if (*(uint *)(DAT_00019d24 + 0x19d58) <= *(uint *)(DAT_00019d24 + 0x19d50)) {
    return false;
  }
  return param_2 + *(uint *)(DAT_00019d24 + 0x19d58) <= uVar1;
}


// ===== FUN_00019d28 @ 00019d28 =====

undefined4 FUN_00019d28(int param_1,int param_2,uint param_3,uint param_4)

{
  uint uVar1;
  uint uVar2;
  int iVar3;
  
  uVar1 = FUN_0001856a();
  iVar3 = DAT_00019d88 + 0x19d66;
  do {
    if ((*(int *)(iVar3 + 0x10) == param_1) && (*(int *)(iVar3 + 8) == param_2)) {
      uVar2 = *(uint *)(iVar3 + 0xc);
      if ((*(uint *)(iVar3 + 0x14) < uVar2) &&
         ((uVar1 < uVar2 + 0x96 &&
          (uVar1 = uVar2 - *(uint *)(iVar3 + 0x14), uVar1 <= param_4 && param_3 <= uVar1)))) {
        return 1;
      }
    }
    iVar3 = iVar3 + 0x20;
    if (iVar3 == DAT_00019d88 + 0x19da6) {
      return 0;
    }
  } while( true );
}


// ===== FUN_00019d8c @ 00019d8c =====

void FUN_00019d8c(code param_1)

{
  int iVar1;
  undefined4 uVar2;
  
  uVar2 = FUN_0001856a();
  iVar1 = DAT_00019da0;
  *(undefined4 *)(&UNK_00019e02 + DAT_00019da0) = uVar2;
  FUN_00019e04[iVar1 + 2] = param_1;
  return;
}


// ===== FUN_00019da4 @ 00019da4 =====

code FUN_00019da4(void)

{
  return FUN_00019e10[DAT_00019db0 + 6];
}


// ===== FUN_00019db4 @ 00019db4 =====

bool FUN_00019db4(int param_1)

{
  uint uVar1;
  int iVar2;
  
  if (FUN_00019e28[DAT_00019dd8] == (code)0x0) {
    return false;
  }
  iVar2 = *(int *)((int)&DAT_00019e24 + DAT_00019dd8);
  uVar1 = FUN_0001856a();
  return (uint)(param_1 + iVar2) <= uVar1;
}


// ===== FUN_00019ddc @ 00019ddc =====

undefined4 * FUN_00019ddc(undefined4 *param_1)

{
  void *pvVar1;
  uint uVar2;
  
  pvVar1 = (void *)*param_1;
  if (pvVar1 != (void *)0x0) {
    uVar2 = param_1[2] - (int)pvVar1 & 0xfffffff8;
    if (uVar2 < 0x81) {
      std::__node_alloc::_M_deallocate(pvVar1,uVar2);
    }
    else {
      operator_delete(pvVar1);
    }
  }
  return param_1;
}


// ===== FUN_00019e04 @ 00019e04 =====

undefined4 FUN_00019e04(void)

{
  return *(undefined4 *)(DAT_00019e0c + 0x19e0a);
}


// ===== FUN_00019e10 @ 00019e10 =====

int FUN_00019e10(void)

{
  return DAT_00019e18 + 0x19e1a;
}


// ===== FUN_00019e28 @ 00019e28 =====

int FUN_00019e28(int param_1,char *param_2)

{
  size_t sVar1;
  
  *(int *)(param_1 + 0x10) = param_1;
  *(int *)(param_1 + 0x14) = param_1;
  sVar1 = strlen(param_2);
  FUN_00016020(param_1,param_2,param_2 + sVar1);
  return param_1;
}


// ===== FUN_00019e48 @ 00019e48 =====

void FUN_00019e48(int *param_1,undefined4 *param_2)

{
  int iVar1;
  int iVar2;
  FILE *__stream;
  size_t sVar3;
  char *pcVar4;
  int iVar5;
  int *piVar6;
  undefined4 *puVar7;
  undefined4 local_1850;
  undefined1 auStack_184c [4];
  undefined1 auStack_1848 [4];
  undefined1 auStack_1844 [4];
  undefined1 auStack_1840 [4];
  undefined4 uStack_183c;
  undefined4 local_1838 [4];
  undefined1 auStack_1828 [1024];
  char acStack_1428 [1024];
  char acStack_1028 [4100];
  
  iVar1 = DAT_00019f34;
  local_1838[0] = *(undefined4 *)(DAT_00019f28 + 0x19e5a);
  local_1838[1] = *(undefined4 *)(DAT_00019f28 + 0x19e5e);
  local_1838[2] = *(undefined4 *)(DAT_00019f28 + 0x19e62);
  local_1838[3] = *(undefined4 *)(DAT_00019f28 + 0x19e66);
  __stream = fopen((char *)(DAT_00019f2c + 0x19e6c),(char *)(DAT_00019f30 + 0x19e6e));
  iVar2 = DAT_00019f38;
  piVar6 = (int *)(DAT_00019f3c + 0x19e82);
  do {
    do {
      pcVar4 = fgets(acStack_1028,0x1000,__stream);
      if ((pcVar4 == (char *)0x0) || (*piVar6 != 0)) {
        fclose(__stream);
        if (*(int *)(DAT_00019f40 + 0x19f22) != 0) {
          FUN_0001a57c(*(undefined4 *)(FUN_00019f44 + DAT_00019f40 + 2));
        }
        return;
      }
      puVar7 = &uStack_183c;
      iVar5 = sscanf(acStack_1028,(char *)(iVar2 + 0x19eee),&local_1850,auStack_184c,auStack_1828,
                     auStack_1848,auStack_1844,auStack_1840,puVar7,acStack_1428);
    } while (iVar5 != 8);
    for (iVar5 = 0; iVar5 != 4; iVar5 = iVar5 + 1) {
      puVar7 = puVar7 + 1;
      pcVar4 = strstr(acStack_1428,(char *)*puVar7);
      if (pcVar4 != (char *)0x0) {
        *(undefined4 *)(iVar1 + 0x19e78) = local_1850;
        sVar3 = strlen(acStack_1428);
        FUN_00016390(iVar1 + 0x19e88,acStack_1428,acStack_1428 + sVar3);
        *param_1 = iVar5;
        *param_2 = local_1850;
        break;
      }
    }
  } while( true );
}


// ===== FUN_00019f44 @ 00019f44 =====

void FUN_00019f44(undefined4 param_1,void *param_2)

{
  void *pvVar1;
  
  while (param_2 != (void *)0x0) {
    FUN_00019f44(param_1,*(undefined4 *)((int)param_2 + 0xc));
    pvVar1 = *(void **)((int)param_2 + 8);
    FUN_00015f48((int)param_2 + 0x10);
    std::__node_alloc::_M_deallocate(param_2,0x2c);
    param_2 = pvVar1;
  }
  return;
}


// ===== FUN_00019f6e @ 00019f6e =====

int FUN_00019f6e(int param_1)

{
  if (*(int *)(param_1 + 0x10) != 0) {
    FUN_00019f44(param_1,*(undefined4 *)(param_1 + 4));
    *(int *)(param_1 + 8) = param_1;
    *(undefined4 *)(param_1 + 4) = 0;
    *(int *)(param_1 + 0xc) = param_1;
    *(undefined4 *)(param_1 + 0x10) = 0;
  }
  return param_1;
}


// ===== FUN_00019f8a @ 00019f8a =====

uint FUN_00019f8a(void *param_1,int param_2,void *param_3,int param_4)

{
  uint uVar1;
  size_t __n;
  size_t sVar2;
  size_t sVar3;
  
  sVar3 = param_2 - (int)param_1;
  sVar2 = param_4 - (int)param_3;
  __n = sVar2;
  if ((int)sVar3 <= (int)sVar2) {
    __n = sVar3;
  }
  uVar1 = memcmp(param_1,param_3,__n);
  if (uVar1 == 0) {
    if ((int)sVar2 <= (int)sVar3) {
      return (uint)((int)sVar2 < (int)sVar3);
    }
    uVar1 = 0xffffffff;
  }
  return uVar1;
}


// ===== FUN_00019fb6 @ 00019fb6 =====

uint FUN_00019fb6(int param_1,int param_2,undefined4 param_3,undefined4 param_4)

{
  uint uVar1;
  
  uVar1 = FUN_00019f8a(*(undefined4 *)(param_1 + 0x14),*(undefined4 *)(param_1 + 0x10),
                       *(undefined4 *)(param_2 + 0x14),*(undefined4 *)(param_2 + 0x10),param_4);
  return uVar1 >> 0x1f;
}


// ===== FUN_00019fcc @ 00019fcc =====

int FUN_00019fcc(int param_1,undefined4 *param_2)

{
  int iVar1;
  int iVar2;
  int iVar3;
  undefined1 auStack_48 [24];
  undefined1 auStack_30 [24];
  
  iVar1 = *(int *)(param_1 + 4);
  iVar3 = param_1;
  while (iVar2 = iVar1, iVar2 != 0) {
    FUN_00019e28(auStack_48,*param_2);
    iVar1 = FUN_00019fb6(iVar2 + 0x10,auStack_48);
    FUN_00015f48(auStack_48);
    if (iVar1 == 0) {
      iVar1 = *(int *)(iVar2 + 8);
      iVar3 = iVar2;
    }
    else {
      iVar1 = *(int *)(iVar2 + 0xc);
    }
  }
  if (iVar3 != param_1) {
    FUN_00019e28(auStack_30,*param_2);
    iVar1 = FUN_00019fb6(auStack_30,iVar3 + 0x10);
    FUN_00015f48(auStack_30);
    if (iVar1 != 0) {
      iVar3 = param_1;
    }
  }
  return iVar3;
}


// ===== FUN_0001a036 @ 0001a036 =====

void FUN_0001a036(int *param_1)

{
  int iVar1;
  int iVar2;
  int iVar3;
  
  iVar2 = *param_1;
  iVar1 = *(int *)(iVar2 + 0xc);
  if (*(int *)(iVar2 + 0xc) == 0) {
    for (iVar3 = *(int *)(iVar2 + 4); iVar2 == *(int *)(iVar3 + 0xc); iVar3 = *(int *)(iVar3 + 4)) {
      iVar2 = iVar3;
    }
    if (*(int *)(iVar2 + 0xc) == iVar3) {
      iVar3 = iVar2;
    }
  }
  else {
    do {
      iVar3 = iVar1;
      iVar1 = *(int *)(iVar3 + 8);
    } while (*(int *)(iVar3 + 8) != 0);
  }
  *param_1 = iVar3;
  return;
}


// ===== FUN_0001a062 @ 0001a062 =====

void FUN_0001a062(undefined4 *param_1)

{
  char *pcVar1;
  char *pcVar2;
  char *pcVar3;
  
  pcVar2 = (char *)*param_1;
  if ((*pcVar2 == '\0') && (*(char **)(*(int *)(pcVar2 + 4) + 4) == pcVar2)) {
    pcVar3 = *(char **)(*(char **)(*(int *)(pcVar2 + 4) + 4) + 0xc);
  }
  else {
    pcVar1 = *(char **)(pcVar2 + 8);
    if (*(char **)(pcVar2 + 8) == (char *)0x0) {
      for (pcVar3 = *(char **)(pcVar2 + 4); pcVar2 == *(char **)(pcVar3 + 8);
          pcVar3 = *(char **)(pcVar3 + 4)) {
        pcVar2 = pcVar3;
      }
    }
    else {
      do {
        pcVar3 = pcVar1;
        pcVar1 = *(char **)(pcVar3 + 0xc);
      } while (*(char **)(pcVar3 + 0xc) != (char *)0x0);
    }
  }
  *param_1 = pcVar3;
  return;
}


// ===== FUN_0001a098 @ 0001a098 =====

uint FUN_0001a098(int *param_1,uint param_2)

{
  uint extraout_r1;
  uint uVar1;
  
  uVar1 = param_1[1] - *param_1 >> 3;
  if (0x1fffffff - uVar1 < param_2) {
    std::__stl_throw_length_error((char *)(DAT_0001a0d0 + 0x1a0b2));
    param_2 = extraout_r1;
  }
  if (uVar1 < param_2) {
    param_2 = uVar1 + param_2;
  }
  else {
    param_2 = uVar1 * 2;
  }
  if (0x1fffffff < param_2) {
    return 0x1fffffff;
  }
  if (param_2 < uVar1) {
    param_2 = 0x1fffffff;
  }
  return param_2;
}


// ===== FUN_0001a0d4 @ 0001a0d4 =====

void FUN_0001a0d4(uint *param_1,uint param_2,undefined4 *param_3,undefined4 param_4,int param_5,
                 char param_6)

{
  uint uVar1;
  uint uVar2;
  undefined4 *puVar3;
  void *pvVar4;
  uint uVar5;
  int iVar6;
  uint uVar7;
  int iVar8;
  uint uVar9;
  undefined4 *puVar10;
  undefined4 in_r12;
  uint local_2c;
  undefined4 *puStack_28;
  
  local_2c = param_2;
  puStack_28 = param_3;
  uVar1 = FUN_0001a098(param_1,param_5,param_3,param_4,param_1);
  if (uVar1 < 0x20000000) {
    uVar9 = uVar1;
    if (uVar1 != 0) {
      local_2c = uVar1 << 3;
      uVar1 = std::__node_alloc::allocate(&local_2c);
      uVar9 = local_2c >> 3;
    }
    uVar5 = *param_1;
    iVar8 = 0;
    uVar2 = (int)(param_2 - uVar5) >> 3;
    for (uVar7 = uVar2; 0 < (int)uVar7; uVar7 = uVar7 - 1) {
      iVar6 = uVar1 + iVar8;
      if (iVar6 != 0) {
        *(undefined4 *)(uVar1 + iVar8) = *(undefined4 *)(uVar5 + iVar8);
        in_r12 = *(undefined4 *)(uVar5 + iVar8 + 4);
      }
      if (iVar6 != 0) {
        *(undefined4 *)(iVar6 + 4) = in_r12;
      }
      iVar8 = iVar8 + 8;
    }
    puVar3 = (undefined4 *)(uVar1 + (uVar2 & ~((int)(param_2 - uVar5) >> 0x1f)) * 8);
    if (param_5 == 1) {
      if (puVar3 != (undefined4 *)0x0) {
        *puVar3 = *param_3;
        puVar3[1] = param_3[1];
      }
      puVar10 = puVar3 + 2;
    }
    else {
      puVar10 = puVar3 + param_5 * 2;
      for (iVar8 = (param_5 << 3) >> 3; 0 < iVar8; iVar8 = iVar8 + -1) {
        if (puVar3 != (undefined4 *)0x0) {
          *puVar3 = *param_3;
          puVar3[1] = param_3[1];
        }
        puVar3 = puVar3 + 2;
      }
    }
    if (param_6 == '\0') {
      uVar2 = param_1[1];
      iVar8 = 0;
      uVar5 = (int)(uVar2 - param_2) >> 3;
      for (uVar7 = uVar5; 0 < (int)uVar7; uVar7 = uVar7 - 1) {
        iVar6 = (int)puVar10 + iVar8;
        if (iVar6 != 0) {
          *(undefined4 *)((int)puVar10 + iVar8) = *(undefined4 *)(param_2 + iVar8);
          puVar3 = *(undefined4 **)(param_2 + iVar8 + 4);
        }
        iVar8 = iVar8 + 8;
        if (iVar6 != 0) {
          *(undefined4 **)(iVar6 + 4) = puVar3;
        }
      }
      puVar10 = puVar10 + (uVar5 & ~((int)(uVar2 - param_2) >> 0x1f)) * 2;
    }
    pvVar4 = (void *)*param_1;
    if (pvVar4 != (void *)0x0) {
      uVar7 = param_1[2] - (int)pvVar4 & 0xfffffff8;
      if (uVar7 < 0x81) {
        std::__node_alloc::_M_deallocate(pvVar4,uVar7);
      }
      else {
        operator_delete(pvVar4);
      }
    }
    *param_1 = uVar1;
    param_1[1] = (uint)puVar10;
    param_1[2] = uVar1 + uVar9 * 8;
    return;
  }
  puts((char *)(DAT_0001a1f0 + 0x1a0fa));
                    /* WARNING: Subroutine does not return */
  abort();
}


// ===== FUN_0001a1f4 @ 0001a1f4 =====

undefined8 FUN_0001a1f4(undefined4 param_1,int param_2,undefined4 param_3)

{
  int iVar1;
  int iVar2;
  uint local_14;
  undefined4 uStack_10;
  
  local_14 = 0x2c;
  uStack_10 = param_3;
  iVar1 = std::__node_alloc::allocate(&local_14);
  iVar2 = iVar1 + 0x10;
  if (iVar2 != 0) {
    *(int *)(iVar1 + 0x20) = iVar2;
    *(int *)(iVar1 + 0x24) = iVar2;
    FUN_00016020(iVar2,*(undefined4 *)(param_2 + 0x14),*(undefined4 *)(param_2 + 0x10));
    *(undefined4 *)(iVar1 + 0x28) = *(undefined4 *)(param_2 + 0x18);
  }
  *(undefined4 *)(iVar1 + 8) = 0;
  *(undefined4 *)(iVar1 + 0xc) = 0;
  return CONCAT44(param_1,iVar1);
}


// ===== FUN_0001a224 @ 0001a224 =====

int * FUN_0001a224(int *param_1,int param_2,int param_3,undefined4 param_4,int param_5,int param_6)

{
  int iVar1;
  
  if (param_3 == param_2) {
    iVar1 = FUN_0001a1f4(param_3,param_4);
    *(int *)(param_3 + 8) = iVar1;
    *(int *)(param_3 + 4) = iVar1;
    *(int *)(param_3 + 0xc) = iVar1;
  }
  else if ((param_6 == 0) &&
          ((param_5 != 0 ||
           (iVar1 = FUN_00019fb6(param_4,param_3 + 0x10,param_3,0,param_4), iVar1 != 0)))) {
    iVar1 = FUN_0001a1f4(param_2,param_4);
    *(int *)(param_3 + 8) = iVar1;
    if (param_3 == *(int *)(param_2 + 8)) {
      *(int *)(param_2 + 8) = iVar1;
    }
  }
  else {
    iVar1 = FUN_0001a1f4(param_2,param_4);
    *(int *)(param_3 + 0xc) = iVar1;
    if (param_3 == *(int *)(param_2 + 0xc)) {
      *(int *)(param_2 + 0xc) = iVar1;
    }
  }
  *(int *)(iVar1 + 4) = param_3;
  FUN_00019016(iVar1,param_2 + 4);
  *(int *)(param_2 + 0x10) = *(int *)(param_2 + 0x10) + 1;
  *param_1 = iVar1;
  return param_1;
}


// ===== FUN_0001a298 @ 0001a298 =====

int * FUN_0001a298(int *param_1,int param_2,undefined4 param_3)

{
  int iVar1;
  int iVar2;
  int iVar3;
  int local_24;
  int local_20;
  int local_1c;
  
  iVar1 = 1;
  iVar2 = *(int *)(param_2 + 4);
  iVar3 = param_2;
  while (iVar2 != 0) {
    iVar1 = FUN_00019fb6(param_3,iVar2 + 0x10);
    iVar3 = iVar2;
    if (iVar1 == 0) {
      iVar2 = *(int *)(iVar2 + 0xc);
    }
    else {
      iVar2 = *(int *)(iVar2 + 8);
    }
  }
  local_24 = iVar3;
  if (iVar1 != 0) {
    if (iVar3 == *(int *)(param_2 + 8)) {
      FUN_0001a224(&local_20,param_2,iVar3,param_3,iVar3,0);
      goto LAB_0001a310;
    }
    FUN_0001a062(&local_24);
  }
  iVar2 = local_24;
  iVar1 = FUN_00019fb6(local_24 + 0x10,param_3);
  if (iVar1 == 0) {
    *param_1 = iVar2;
    *(undefined1 *)(param_1 + 1) = 0;
    return param_1;
  }
  FUN_0001a224(&local_1c,param_2,iVar3,param_3,0,0);
  local_20 = local_1c;
LAB_0001a310:
  *param_1 = local_20;
  *(undefined1 *)(param_1 + 1) = 1;
  return param_1;
}


// ===== FUN_0001a324 @ 0001a324 =====

int * FUN_0001a324(int *param_1,int param_2,int *param_3,undefined4 param_4)

{
  int iVar1;
  int iVar2;
  int iVar3;
  int iVar4;
  int iVar5;
  int local_48;
  int local_44;
  int local_40 [2];
  int local_38 [2];
  int local_30 [2];
  int local_28 [2];
  
  iVar4 = *param_3;
  if (iVar4 == *(int *)(param_2 + 8)) {
    if (*(int *)(param_2 + 0x10) == 0) {
      FUN_0001a298(local_40,param_2,param_4);
LAB_0001a49a:
      *param_1 = local_40[0];
      return param_1;
    }
    iVar1 = FUN_00019fb6(param_4,iVar4 + 0x10);
    iVar2 = iVar4;
    if (iVar1 == 0) {
      iVar1 = FUN_00019fb6(iVar4 + 0x10,param_4);
      if (iVar1 == 0) {
        *param_1 = iVar4;
        return param_1;
      }
      local_44 = iVar4;
      FUN_0001a036(&local_44);
      iVar2 = local_44;
      if (local_44 == param_2) {
        iVar4 = local_44;
        iVar1 = *param_3;
        iVar3 = 0;
        iVar5 = *param_3;
        goto LAB_0001a47e;
      }
      iVar4 = FUN_00019fb6(param_4,local_44 + 0x10);
      if (iVar4 == 0) {
        FUN_0001a298(local_38,param_2,param_4);
        local_40[0] = local_38[0];
        goto LAB_0001a49a;
      }
      iVar1 = *param_3;
      iVar3 = *(int *)(iVar1 + 0xc);
      iVar4 = param_2;
      iVar5 = iVar1;
      if (iVar3 == 0) goto LAB_0001a47e;
    }
  }
  else {
    if (iVar4 == param_2) {
      iVar1 = *(int *)(iVar4 + 0xc);
      iVar2 = FUN_00019fb6(iVar1 + 0x10,param_4);
      if (iVar2 == 0) {
        FUN_0001a298(local_30,iVar4,param_4);
        local_40[0] = local_30[0];
        goto LAB_0001a49a;
      }
      iVar3 = 0;
      iVar5 = iVar4;
      goto LAB_0001a47e;
    }
    local_48 = iVar4;
    FUN_0001a062(&local_48);
    iVar2 = *param_3;
    iVar4 = FUN_00019fb6(param_4,iVar2 + 0x10);
    iVar1 = local_48;
    if ((iVar4 == 0) || (iVar3 = FUN_00019fb6(local_48 + 0x10,param_4), iVar3 == 0)) {
      local_44 = iVar2;
      FUN_0001a036(&local_44);
      iVar1 = 0;
      if (((iVar4 != 0) || (iVar1 = FUN_00019fb6(*param_3 + 0x10,param_4), iVar1 == 0)) ||
         ((local_44 != param_2 && (iVar2 = FUN_00019fb6(param_4,local_44 + 0x10), iVar2 == 0)))) {
        if (iVar4 == iVar1) {
          local_40[0] = *param_3;
        }
        else {
          FUN_0001a298(local_28,param_2,param_4);
          local_40[0] = local_28[0];
        }
        goto LAB_0001a49a;
      }
      iVar1 = *param_3;
      iVar3 = *(int *)(iVar1 + 0xc);
      iVar4 = param_2;
      iVar5 = iVar1;
      if (iVar3 != 0) {
        iVar1 = local_44;
        iVar3 = local_44;
        iVar5 = 0;
      }
      goto LAB_0001a47e;
    }
    if (*(int *)(iVar1 + 0xc) == 0) {
      iVar4 = param_2;
      iVar3 = 0;
      iVar5 = iVar1;
      goto LAB_0001a47e;
    }
  }
  iVar4 = param_2;
  iVar1 = iVar2;
  iVar3 = iVar2;
  iVar5 = 0;
LAB_0001a47e:
  FUN_0001a224(param_1,iVar4,iVar1,param_4,iVar3,iVar5);
  return param_1;
}


// ===== FUN_0001a4a4 @ 0001a4a4 =====

int FUN_0001a4a4(int param_1,undefined4 *param_2)

{
  int iVar1;
  int iVar2;
  int iVar3;
  int local_84;
  int local_80;
  undefined1 auStack_7c [24];
  undefined1 auStack_64 [16];
  undefined4 local_54;
  undefined4 local_50;
  undefined1 auStack_4c [24];
  undefined1 auStack_34 [16];
  undefined1 *local_24;
  undefined1 *local_20;
  undefined4 local_1c;
  
  iVar1 = *(int *)(param_1 + 4);
  iVar3 = param_1;
  while (iVar2 = iVar1, iVar2 != 0) {
    FUN_00019e28(auStack_4c,*param_2);
    iVar1 = FUN_00019fb6(iVar2 + 0x10,auStack_4c);
    FUN_00015f48(auStack_4c);
    if (iVar1 == 0) {
      iVar1 = *(int *)(iVar2 + 8);
      iVar3 = iVar2;
    }
    else {
      iVar1 = *(int *)(iVar2 + 0xc);
    }
  }
  if (iVar3 != param_1) {
    FUN_00019e28(auStack_7c,*param_2);
    iVar1 = FUN_00019fb6(auStack_7c,iVar3 + 0x10);
    FUN_00015f48(auStack_7c);
    if (iVar1 == 0) goto LAB_0001a53c;
  }
  FUN_00019e28(auStack_64,*param_2);
  local_24 = auStack_34;
  local_20 = auStack_34;
  FUN_00016020(auStack_34,local_50,local_54);
  local_1c = 0;
  local_80 = iVar3;
  FUN_0001a324(&local_84,param_1,&local_80,auStack_34);
  FUN_00015f48(auStack_34);
  FUN_00015f48(auStack_64);
  iVar3 = local_84;
LAB_0001a53c:
  return iVar3 + 0x28;
}


// ===== FUN_0001a548 @ 0001a548 =====

int FUN_0001a548(undefined4 param_1,undefined4 param_2,undefined4 param_3,undefined4 param_4)

{
  int iVar1;
  int *piVar2;
  int iVar3;
  undefined4 local_14;
  
  piVar2 = (int *)(DAT_0001a578 + 0x1a556);
  iVar3 = DAT_0001a578 + 0x1a57e;
  local_14 = param_1;
  iVar1 = FUN_00019fcc(iVar3,&local_14,param_3,param_4,param_1);
  if (iVar1 == iVar3) {
    iVar1 = 0;
  }
  else {
    iVar1 = *piVar2;
    piVar2 = (int *)FUN_0001a4a4(iVar3,&local_14);
    iVar1 = iVar1 + *piVar2;
  }
  return iVar1;
}


// ===== FUN_0001a57c @ 0001a57c =====

void * FUN_0001a57c(undefined4 param_1)

{
  int iVar1;
  int iVar2;
  int iVar3;
  undefined1 *puVar4;
  void *__src;
  undefined4 *puVar5;
  int iVar6;
  int iVar7;
  void *__src_00;
  int iVar8;
  int iVar9;
  int iVar10;
  int iVar11;
  undefined4 auStack_a8 [2];
  undefined1 auStack_a0 [4];
  int local_9c;
  int local_98;
  int local_94;
  undefined1 *local_90;
  uint local_8c;
  undefined1 auStack_88 [4];
  undefined1 auStack_84 [4];
  int local_80;
  undefined4 local_7c;
  undefined4 local_78;
  undefined1 auStack_74 [24];
  undefined1 auStack_5c [32];
  int local_3c;
  ushort local_2e;
  ushort local_2c;
  
  FUN_00019e28(auStack_74,param_1);
  __src = (void *)FUN_000186c8(auStack_74,auStack_84);
  FUN_00015f48(auStack_74);
  if (__src != (void *)0x0) {
    memcpy(auStack_5c,__src,0x34);
    local_8c = (uint)local_2c;
    iVar10 = -(local_8c * 0x28 + 8);
    local_90 = auStack_a0 + iVar10;
    __src_00 = (void *)((int)__src + local_3c);
    for (iVar7 = 0; iVar2 = DAT_0001a7bc, iVar1 = DAT_0001a7b8, iVar7 < (int)local_8c;
        iVar7 = iVar7 + 1) {
      memcpy(local_90 + iVar7 * 0x28,__src_00,0x28);
      __src_00 = (void *)((int)__src_00 + (uint)local_2e);
    }
    iVar9 = DAT_0001a7b8 + 0x1a608;
    for (iVar7 = 0; iVar7 < (int)local_8c; iVar7 = iVar7 + 1) {
      if (*(int *)(local_90 + iVar7 * 0x28 + 8) << 0x1d < 0) {
        local_7c = *(undefined4 *)(local_90 + iVar7 * 0x28 + 0xc);
        puVar5 = *(undefined4 **)(iVar1 + 0x1a60c);
        local_78 = *(undefined4 *)(local_90 + iVar7 * 0x28 + 0x14);
        if (puVar5 == *(undefined4 **)(iVar1 + 0x1a610)) {
          *(undefined4 *)((int)auStack_a8 + iVar10) = 1;
          *(undefined4 *)((int)auStack_a8 + iVar10 + 4) = 1;
          FUN_0001a0d4(iVar9,puVar5,&local_7c,auStack_88);
        }
        else {
          if (puVar5 != (undefined4 *)0x0) {
            *puVar5 = local_7c;
            puVar5[1] = local_78;
          }
          *(int *)(iVar2 + 0x1a612) = *(int *)(iVar2 + 0x1a612) + 8;
        }
      }
    }
    local_94 = DAT_0001a7c0 + 0x1a688;
    iVar10 = 0;
    while (puVar4 = local_90, iVar10 < (int)local_8c) {
      iVar7 = iVar10;
      if (*(int *)(local_90 + iVar10 * 0x28 + 4) == 0xb ||
          *(int *)(local_90 + iVar10 * 0x28 + 4) == 2) {
        iVar1 = *(int *)(local_90 + iVar10 * 0x28 + 0x18);
        iVar2 = *(int *)(local_90 + iVar10 * 0x28 + 0x24);
        if (iVar2 == 0) {
          iVar9 = 0;
        }
        else {
          iVar9 = __udivsi3(*(undefined4 *)(local_90 + iVar10 * 0x28 + 0x14),iVar2);
        }
        iVar8 = 0;
        for (iVar11 = 0; iVar11 < iVar9; iVar11 = iVar11 + 1) {
          iVar6 = *(int *)(puVar4 + iVar10 * 0x28 + 0x10);
          iVar3 = iVar8 + iVar6;
          iVar6 = CONCAT13(*(undefined1 *)((int)__src + iVar3 + 3),
                           CONCAT12(*(undefined1 *)((int)__src + iVar3 + 2),
                                    CONCAT11(*(undefined1 *)((int)__src + iVar3 + 1),
                                             *(undefined1 *)((int)__src + iVar8 + iVar6)))) +
                  *(int *)(puVar4 + iVar1 * 0x28 + 0x10);
          local_80 = (int)__src + iVar6;
          if (*(char *)((int)__src + iVar6) != '\0') {
            local_9c = iVar9;
            local_98 = iVar7;
            puVar5 = (undefined4 *)FUN_0001a4a4(local_94,&local_80);
            *puVar5 = *(undefined4 *)((int)__src + iVar3 + 4);
            iVar9 = local_9c;
            iVar7 = local_98;
          }
          iVar8 = iVar8 + iVar2;
        }
      }
      iVar10 = iVar7 + 1;
    }
    free(__src);
    __src = *(void **)(DAT_0001a7c4 + 0x1a7e0);
    if (__src != (void *)0x0) {
      __src = (void *)0x1;
    }
  }
  return __src;
}


// ===== _INIT_2 @ 0001a7c8 =====

void _INIT_2(void)

{
  int iVar1;
  int iVar2;
  int iVar3;
  undefined4 *puVar4;
  undefined4 uVar5;
  undefined4 local_28;
  undefined4 uStack_24;
  undefined4 uStack_20;
  undefined4 uStack_1c;
  
  iVar2 = DAT_0001a84c;
  iVar1 = DAT_0001a844;
  uVar5 = *(undefined4 *)(DAT_0001a848 + 0x1a7d8);
  iVar3 = DAT_0001a844 + 0x1a7e4;
  *(undefined4 *)(DAT_0001a844 + 0x1a7d8) = 0;
  *(undefined4 *)(iVar1 + 0x1a7dc) = 0;
  *(undefined4 *)(iVar1 + 0x1a7e0) = 0;
  __aeabi_atexit(iVar1 + 0x1a7d8,iVar2 + 0x1a7ec,uVar5);
  *(int *)(iVar1 + 0x1a7f4) = iVar3;
  *(int *)(iVar1 + 0x1a7f8) = iVar3;
  FUN_00015fd8(iVar3,0x10);
  iVar2 = DAT_0001a850;
  **(undefined1 **)(iVar1 + 0x1a7f4) = 0;
  __aeabi_atexit(iVar3,iVar2 + 0x1a806,uVar5);
  memset(&local_28,0,0x10);
  puVar4 = (undefined4 *)(iVar1 + 0x1a7fc);
  *puVar4 = local_28;
  *(undefined4 *)(iVar1 + 0x1a800) = uStack_24;
  *(undefined4 *)(iVar1 + 0x1a804) = uStack_20;
  *(undefined4 *)(iVar1 + 0x1a808) = uStack_1c;
  iVar2 = DAT_0001a854 + 0x1a830;
  *(undefined1 *)(iVar1 + 0x1a7fc) = 0;
  *(undefined4 *)(iVar1 + 0x1a800) = 0;
  *(undefined4 **)(iVar1 + 0x1a804) = puVar4;
  *(undefined4 **)(iVar1 + 0x1a808) = puVar4;
  *(undefined4 *)(iVar1 + 0x1a80c) = 0;
  (*(code *)(DAT_00022ca8 + 0x22cac))(puVar4,iVar2,uVar5);
  return;
}


// ===== FUN_0001a858 @ 0001a858 =====

void FUN_0001a858(float param_1,float param_2,float param_3,float param_4,float param_5,
                 float param_6,float param_7,float param_8,undefined4 param_9)

{
  (**(code **)(DAT_0001a8dc + 0x1a8c2))
            (param_1 * DAT_0001a8d4,param_2 * DAT_0001a8d8,param_3 * DAT_0001a8d4,
             param_4 * DAT_0001a8d8,param_5 * DAT_0001a8d4,param_6 * DAT_0001a8d8,
             param_7 * DAT_0001a8d4,param_8 * DAT_0001a8d8,param_9);
  return;
}


// ===== FUN_0001aa40 @ 0001aa40 =====

float FUN_0001aa40(float param_1)

{
  return param_1 * (float)(longlong)*(int *)(*(int *)(DAT_0001aa60 + 0x1aa5a) + 0xc);
}


// ===== FUN_0001aa64 @ 0001aa64 =====

float FUN_0001aa64(float param_1)

{
  return param_1 * (float)(longlong)*(int *)(*(int *)(DAT_0001aa84 + 0x1aa7e) + 0x10);
}


// ===== FUN_0001aa88 @ 0001aa88 =====

void FUN_0001aa88(undefined4 param_1,undefined4 param_2,undefined4 param_3,int param_4,float param_5
                 ,float param_6,undefined4 *param_7,int param_8)

{
  int iVar1;
  undefined4 uVar2;
  undefined4 uVar3;
  undefined1 *__src;
  code *pcVar4;
  undefined1 auStack_6c [72];
  
  __src = *(undefined1 **)(DAT_0001ac04 + 0x1aab0);
  memcpy(auStack_6c,__src,0x44);
  __src[0x18] = 0;
  __src[0x19] = 0;
  __src[0x1a] = 0;
  if (param_4 == 1) {
    __src[0x18] = 1;
  }
  else if (param_4 == 2) {
    __src[0x1a] = 1;
  }
  else if (param_4 == 0) {
    __src[0x19] = 1;
  }
  if (param_8 == 1) {
    (**(code **)(DAT_0001ac08 + 0x1ab14))(2);
    param_5 = (float)((double)param_5 * DAT_0001abe8);
    param_6 = param_6 * DAT_0001ac00;
  }
  else if (param_8 == 2) {
    (**(code **)(DAT_0001ac10 + 0x1ab64))(0);
  }
  else if (param_8 == 0) {
    (**(code **)(DAT_0001ac0c + 0x1ab38))(2);
    param_5 = (float)((double)param_5 * DAT_0001abf0);
    param_6 = (float)((double)param_6 * DAT_0001abf8);
  }
  __src[4] = SUB41(param_5,0);
  __src[5] = (char)((uint)param_5 >> 8);
  __src[7] = (char)((uint)param_5 >> 0x18);
  __src[6] = (char)((uint)param_5 >> 0x10);
  __src[8] = SUB41(param_6,0);
  __src[9] = (char)((uint)param_6 >> 8);
  __src[10] = (char)((uint)param_6 >> 0x10);
  __src[0xb] = (char)((uint)param_6 >> 0x18);
  uVar3 = *param_7;
  __src[0x3d] = 0;
  __src[0x3e] = 0;
  __src[0x3f] = 0;
  __src[0x40] = 0;
  __src[0x1b] = 0;
  __src[0x41] = 0xff;
  iVar1 = DAT_0001ac14;
  *__src = (char)uVar3;
  __src[1] = (char)((uint)uVar3 >> 8);
  __src[3] = (char)((uint)uVar3 >> 0x18);
  __src[2] = (char)((uint)uVar3 >> 0x10);
  __src[0x3c] = 1;
  __src[0x1d] = 1;
  pcVar4 = *(code **)(iVar1 + 0x1abd6);
  uVar3 = FUN_0001aa40(param_2);
  uVar2 = FUN_0001aa64(param_3);
  (*pcVar4)(uVar3,uVar2,param_1);
  memcpy(__src,auStack_6c,0x44);
  return;
}


// ===== FUN_0001ac18 @ 0001ac18 =====

void FUN_0001ac18(undefined4 param_1,undefined4 param_2,undefined4 param_3,undefined4 param_4,
                 undefined4 param_5,undefined4 param_6,undefined4 param_7,undefined4 param_8,
                 int param_9)

{
  int iVar1;
  undefined4 uVar2;
  undefined4 uVar3;
  undefined4 uVar4;
  undefined4 uVar5;
  undefined4 uVar6;
  undefined4 uVar7;
  undefined4 uVar8;
  undefined4 uVar9;
  int iVar10;
  code *pcVar11;
  
  uVar2 = FUN_0001aa40();
  uVar3 = FUN_0001aa64(param_2);
  uVar4 = FUN_0001aa40(param_3);
  uVar5 = FUN_0001aa64(param_4);
  uVar6 = FUN_0001aa40(param_5);
  iVar1 = DAT_0001ace4;
  pcVar11 = *(code **)(DAT_0001ace4 + 0x1ac72);
  uVar7 = FUN_0001aa64(param_6);
  uVar8 = FUN_0001aa40(param_7);
  uVar9 = FUN_0001aa64(param_8);
  (*pcVar11)(uVar2,uVar3,uVar4,uVar5,uVar6,uVar7,uVar8,uVar9,param_9,param_9,param_9,param_9);
  (**(code **)(iVar1 + 0x1ac76))(1,0);
  (**(code **)(iVar1 + 0x1ac76))(7,1);
  (**(code **)(iVar1 + 0x1ac76))(6,0);
  (**(code **)(iVar1 + 0x1ac76))(8,0);
  iVar10 = *(byte *)(param_9 + 3) - 0xff;
  if (iVar10 != 0) {
    iVar10 = 1;
  }
  (**(code **)(iVar1 + 0x1ac76))(0xc,iVar10);
  (**(code **)(iVar1 + 0x1ac7a))(5,*(undefined4 *)(iVar1 + 0x1ac7e),4);
  (**(code **)(iVar1 + 0x1ac76))(6,1);
  (**(code **)(iVar1 + 0x1ac76))(8,1);
  (**(code **)(iVar1 + 0x1ac76))(7,2);
  return;
}


// ===== FUN_0001add8 @ 0001add8 =====

float FUN_0001add8(float param_1)

{
  return param_1 * (float)(longlong)*(int *)(*(int *)(DAT_0001adf8 + 0x1ae2e) + 0xc);
}


// ===== FUN_0001adfc @ 0001adfc =====

float FUN_0001adfc(float param_1)

{
  return param_1 * (float)(longlong)*(int *)(*(int *)(DAT_0001ae1c + 0x1ae52) + 0x10);
}


// ===== FUN_0001ae20 @ 0001ae20 =====

void FUN_0001ae20(undefined4 param_1,undefined4 param_2,undefined4 param_3,int param_4,float param_5
                 ,float param_6,undefined4 *param_7,int param_8)

{
  int iVar1;
  undefined4 uVar2;
  undefined4 uVar3;
  undefined1 *__src;
  code *pcVar4;
  undefined1 auStack_80 [92];
  
  __src = *(undefined1 **)(DAT_0001af9c + 0x1ae84);
  memcpy(auStack_80,__src,0x58);
  __src[0x18] = 0;
  __src[0x19] = 0;
  __src[0x1a] = 0;
  if (param_4 == 1) {
    __src[0x18] = 1;
  }
  else if (param_4 == 2) {
    __src[0x1a] = 1;
  }
  else if (param_4 == 0) {
    __src[0x19] = 1;
  }
  if (param_8 == 1) {
    (**(code **)(DAT_0001afa0 + 0x1aee8))(2);
    param_5 = (float)((double)param_5 * DAT_0001af80);
    param_6 = param_6 * DAT_0001af98;
  }
  else if (param_8 == 2) {
    (**(code **)(DAT_0001afa8 + 0x1af38))(0);
  }
  else if (param_8 == 0) {
    (**(code **)(DAT_0001afa4 + 0x1af0c))(2);
    param_5 = (float)((double)param_5 * DAT_0001af88);
    param_6 = (float)((double)param_6 * DAT_0001af90);
  }
  __src[4] = SUB41(param_5,0);
  __src[5] = (char)((uint)param_5 >> 8);
  __src[7] = (char)((uint)param_5 >> 0x18);
  __src[6] = (char)((uint)param_5 >> 0x10);
  __src[8] = SUB41(param_6,0);
  __src[9] = (char)((uint)param_6 >> 8);
  __src[10] = (char)((uint)param_6 >> 0x10);
  __src[0xb] = (char)((uint)param_6 >> 0x18);
  uVar3 = *param_7;
  __src[0x41] = 0;
  __src[0x42] = 0;
  __src[0x43] = 0;
  __src[0x44] = 0;
  __src[0x1b] = 0;
  __src[0x1f] = 0;
  __src[0x45] = 0xff;
  iVar1 = DAT_0001afac;
  *__src = (char)uVar3;
  __src[1] = (char)((uint)uVar3 >> 8);
  __src[3] = (char)((uint)uVar3 >> 0x18);
  __src[2] = (char)((uint)uVar3 >> 0x10);
  __src[0x40] = 1;
  __src[0x1d] = 1;
  pcVar4 = *(code **)((int)&DAT_0001afac + iVar1);
  uVar3 = FUN_0001add8(param_2);
  uVar2 = FUN_0001adfc(param_3);
  (*pcVar4)(uVar3,uVar2,param_1);
  memcpy(__src,auStack_80,0x58);
  return;
}


// ===== FUN_0001afb0 @ 0001afb0 =====

void FUN_0001afb0(undefined4 param_1,undefined4 param_2,undefined4 param_3,undefined4 param_4,
                 undefined4 param_5,undefined4 param_6,undefined4 param_7,undefined4 param_8,
                 undefined4 param_9)

{
  undefined4 uVar1;
  undefined4 uVar2;
  undefined4 uVar3;
  undefined4 uVar4;
  undefined4 uVar5;
  undefined4 uVar6;
  undefined4 uVar7;
  undefined4 uVar8;
  code *pcVar9;
  
  pcVar9 = *(code **)(DAT_0001b020 + 0x1b01c);
  uVar1 = FUN_0001add8();
  uVar2 = FUN_0001adfc(param_2);
  uVar3 = FUN_0001add8(param_3);
  uVar4 = FUN_0001adfc(param_4);
  uVar5 = FUN_0001add8(param_5);
  uVar6 = FUN_0001adfc(param_6);
  uVar7 = FUN_0001add8(param_7);
  uVar8 = FUN_0001adfc(param_8);
  (*pcVar9)(uVar1,uVar2,uVar3,uVar4,uVar5,uVar6,uVar7,uVar8,param_9);
  return;
}


// ===== FUN_0001b0ec @ 0001b0ec =====

float FUN_0001b0ec(float param_1)

{
  return param_1 * (float)(longlong)*(int *)(*(int *)(DAT_0001b10c + 0x1b15e) + 4);
}


// ===== FUN_0001b110 @ 0001b110 =====

float FUN_0001b110(float param_1)

{
  return param_1 * (float)(longlong)*(int *)(*(int *)(DAT_0001b130 + 0x1b182) + 8);
}


// ===== FUN_0001b2d0 @ 0001b2d0 =====

void FUN_0001b2d0(undefined4 param_1,undefined4 param_2,undefined4 param_3,undefined4 param_4,
                 undefined4 param_5,undefined4 param_6,undefined4 param_7,undefined4 param_8,
                 undefined4 param_9)

{
  undefined4 uVar1;
  undefined4 uVar2;
  undefined4 uVar3;
  undefined4 uVar4;
  undefined4 uVar5;
  undefined4 uVar6;
  undefined4 uVar7;
  undefined4 uVar8;
  code *pcVar9;
  
  pcVar9 = *(code **)(DAT_0001b340 + 0x1b358);
  uVar1 = FUN_0001b0ec();
  uVar2 = FUN_0001b110(param_2);
  uVar3 = FUN_0001b0ec(param_3);
  uVar4 = FUN_0001b110(param_4);
  uVar5 = FUN_0001b0ec(param_5);
  uVar6 = FUN_0001b110(param_6);
  uVar7 = FUN_0001b0ec(param_7);
  uVar8 = FUN_0001b110(param_8);
  (*pcVar9)(uVar1,uVar2,uVar3,uVar4,uVar5,uVar6,uVar7,uVar8,param_9);
  return;
}


// ===== FUN_0001b514 @ 0001b514 =====

int FUN_0001b514(undefined4 param_1)

{
  int iVar1;
  
  iVar1 = DAT_0001b528 + 0x1b5ae;
  FUN_0001d81c(iVar1,param_1);
  return iVar1;
}


// ===== FUN_0001b52c @ 0001b52c =====

void FUN_0001b52c(float param_1)

{
  int iVar1;
  int iVar2;
  code *pcVar3;
  float fVar4;
  undefined1 auStack_28 [4];
  undefined1 auStack_24 [4];
  
  iVar1 = DAT_0001b610;
  memcpy(auStack_28,(void *)(DAT_0001b610 + 0x1b54e),4);
  iVar2 = DAT_0001b614;
  fVar4 = param_1 / DAT_0001b5ec + DAT_0001b5f0;
  (**(code **)(DAT_0001b614 + 0x1b5ae))
            (DAT_0001b5f4,DAT_0001b5f0,DAT_0001b5f8,DAT_0001b5f0,DAT_0001b5f4,fVar4,DAT_0001b5f8,
             fVar4,auStack_28);
  (**(code **)(iVar2 + 0x1b5ae))
            (DAT_0001b600,fVar4,DAT_0001b604,fVar4,0x3f000000,fVar4 + DAT_0001b5fc,0x3f000000,
             fVar4 + DAT_0001b5fc,auStack_28);
  memcpy(auStack_24,(void *)(iVar1 + 0x1b552),4);
  pcVar3 = *(code **)(iVar2 + 0x1b5b2);
  FUN_0001d81c(iVar2 + 0x1b606,DAT_0001b618 + 0x1b5c6);
  (*pcVar3)(iVar2 + 0x1b606,0x3f000000,DAT_0001b60c,0,DAT_0001b608,0x3fc00000,auStack_24,1);
  return;
}


// ===== FUN_0001b61c @ 0001b61c =====

void FUN_0001b61c(void)

{
  int iVar1;
  int iVar2;
  
  if (*(char *)(DAT_0001b644 + 0x1b624) != '\0') {
    *(char *)(DAT_0001b644 + 0x1b624) = '\0';
    iVar2 = FUN_0001856a();
    iVar1 = DAT_0001b648;
    *(int *)(DAT_0001b648 + 0x1baca) = iVar2 + 7000;
    *(undefined4 *)(iVar1 + 0x1bace) = 0;
  }
  return;
}


// ===== FUN_0001b64c @ 0001b64c =====

void FUN_0001b64c(void)

{
  int iVar1;
  
  iVar1 = DAT_0001b65c;
  *(undefined4 *)(DAT_0001b65c + 0x1bae4) = 0;
  *(undefined4 *)(iVar1 + 0x1bae8) = 0;
  return;
}


// ===== FUN_0001b660 @ 0001b660 =====

undefined4 FUN_0001b660(int param_1)

{
  int iVar1;
  uint uVar2;
  
  uVar2 = FUN_0001856a();
  iVar1 = DAT_0001b688;
  if (uVar2 < (uint)(param_1 + *(int *)((int)&DAT_0001bb04 + DAT_0001b688 + 2))) {
    *(undefined4 *)((int)&DAT_0001bb04 + DAT_0001b688 + 2) = 0;
    return *(undefined4 *)((int)&DAT_0001bb08 + iVar1 + 2);
  }
  return 0xffffffff;
}


// ===== FUN_0001b68c @ 0001b68c =====

void FUN_0001b68c(void)

{
  int iVar1;
  
  iVar1 = DAT_0001b6ac;
  *(undefined4 *)(DAT_0001b6ac + 0x1b69a) = 0xffffffff;
  *(undefined4 *)(iVar1 + 0x1b69e) = 0xffffffff;
  iVar1 = DAT_0001b6b0;
  *(undefined4 *)((int)&DAT_0001bb38 + DAT_0001b6b0 + 2) = 0xffffffff;
  *(undefined4 *)((int)&DAT_0001bb34 + iVar1 + 2) = 0;
  *(undefined4 *)((int)&DAT_0001bb3c + iVar1 + 2) = 0;
  return;
}


// ===== FUN_0001b6b4 @ 0001b6b4 =====

void FUN_0001b6b4(uint param_1)

{
  int iVar1;
  
  iVar1 = DAT_0001b6e4;
  if ((-1 < (int)param_1) &&
     (param_1 < (uint)(DAT_0001b6dc *
                      (*(int *)((int)&DAT_0001bb64 + DAT_0001b6e0 + 2) -
                       *(int *)((int)&DAT_0001bb60 + DAT_0001b6e0 + 2) >> 3)))) {
    *(uint *)((int)&DAT_0001b6dc + DAT_0001b6e4 + 2) = param_1;
    *(int *)(iVar1 + 0x1b6da) = (int)param_1 >> 3;
  }
  return;
}


// ===== FUN_0001b6e8 @ 0001b6e8 =====

undefined4 FUN_0001b6e8(void)

{
  return *(undefined4 *)(FUN_0001b6f4 + DAT_0001b6f0 + 2);
}


// ===== FUN_0001b6f4 @ 0001b6f4 =====

bool FUN_0001b6f4(float param_1,float param_2,float param_3,float param_4,float param_5,
                 float param_6)

{
  if ((param_1 < param_3 == (NAN(param_1) || NAN(param_3))) &&
     (param_2 < param_4 == (NAN(param_2) || NAN(param_4)))) {
    if (param_5 < param_1) {
      return false;
    }
    return param_2 <= param_6;
  }
  return false;
}


// ===== FUN_0001b744 @ 0001b744 =====

void FUN_0001b744(float param_1)

{
  float __x;
  
  __x = sqrtf(param_1);
  sqrtf(__x);
  return;
}


// ===== FUN_0001be2c @ 0001be2c =====

void * FUN_0001be2c(undefined4 param_1,undefined4 param_2,undefined4 param_3,undefined4 param_4)

{
  int iVar1;
  int iVar2;
  int iVar3;
  int iVar4;
  int iVar5;
  int iVar6;
  void *pvVar7;
  undefined4 uVar8;
  int iVar9;
  int iVar10;
  undefined4 uStack_1c;
  undefined8 uStack_18;
  
  uStack_18 = FUN_00014eec();
  iVar6 = DAT_0001b4f4;
  iVar5 = DAT_0001b4f0;
  iVar4 = DAT_0001b3ec;
  iVar3 = DAT_0001b3e8;
  iVar2 = DAT_0001b0c8;
  iVar9 = DAT_0001b0c4;
  iVar1 = DAT_0001ada8;
  iVar10 = DAT_0001ada4;
  uStack_1c = (undefined4)((ulonglong)uStack_18 >> 0x20);
  pvVar7 = (void *)uStack_18;
  switch(pvVar7) {
  case (void *)0x0:
    uVar8 = FUN_0001a548(DAT_0001ada0 + 0x1acf4);
    *(undefined4 *)(iVar10 + 0x1ad1a) = uVar8;
    uVar8 = FUN_0001a548(DAT_0001adac + 0x1ad04);
    *(undefined4 *)(iVar10 + 0x1ad1e) = uVar8;
    uVar8 = FUN_0001a548(DAT_0001adb0 + 0x1ad0e);
    *(undefined4 *)(iVar10 + 0x1ad22) = uVar8;
    uVar8 = FUN_0001a548(DAT_0001adb4 + 0x1ad18);
    *(undefined4 *)(iVar10 + 0x1ad26) = uVar8;
    uVar8 = FUN_0001a548(DAT_0001adb8 + 0x1ad22);
    iVar9 = DAT_0001adbc + 0x1ad30;
    *(undefined4 *)(iVar10 + 0x1ad2a) = uVar8;
    FUN_000183f4(uVar8,4,iVar9,iVar10 + 0x1ad2e);
    uVar8 = FUN_0001a548(DAT_0001adc0 + 0x1ad3a);
    *(undefined4 *)(iVar10 + 0x1ad0e) = uVar8;
    uVar8 = FUN_0001a548(DAT_0001adc4 + 0x1ad44);
    *(undefined4 *)(iVar10 + 0x1ad12) = uVar8;
    uVar8 = FUN_0001a548(DAT_0001adc8 + 0x1ad4e);
    *(undefined4 *)(iVar10 + 0x1ad16) = uVar8;
    uVar8 = FUN_0001a548(DAT_0001adcc + 0x1ad58);
    iVar9 = DAT_0001add0;
    *(undefined4 *)(iVar10 + 0x1ad0a) = uVar8;
    *(int *)(iVar10 + 0x1ad32) = iVar9 + 0x1ad64;
    *(int *)(iVar10 + 0x1ad36) = DAT_0001add4 + 0x1ad6e;
    memcpy(&uStack_18,(void *)(iVar1 + 0x1ad02),4);
    memcpy((void *)(iVar10 + 0x1ad3a),&uStack_18,4);
    memcpy((void *)((int)&uStack_18 + 4),(void *)(iVar1 + 0x1ad06),4);
    pvVar7 = memcpy((void *)(iVar10 + 0x1ad3e),(void *)((int)&uStack_18 + 4),4);
    *(undefined1 *)(iVar10 + 0x1ad42) = 0xdc;
    return pvVar7;
  case (void *)0x1:
    uVar8 = FUN_0001a548(DAT_0001b0c0 + 0x1b030);
    *(undefined4 *)(iVar9 + 0x1b092) = uVar8;
    uVar8 = FUN_0001a548(DAT_0001b0cc + 0x1b040);
    iVar10 = DAT_0001b0d0 + 0x1b04e;
    *(undefined4 *)(iVar9 + 0x1b096) = uVar8;
    FUN_000183f4(uVar8,4,iVar10,iVar9 + 0x1b09a);
    uVar8 = FUN_0001a548(DAT_0001b0d4 + 0x1b058);
    *(undefined4 *)(iVar9 + 0x1b086) = uVar8;
    uVar8 = FUN_0001a548(DAT_0001b0d8 + 0x1b062);
    *(undefined4 *)(iVar9 + 0x1b08a) = uVar8;
    uVar8 = FUN_0001a548(DAT_0001b0dc + 0x1b06c);
    *(undefined4 *)(iVar9 + 0x1b08e) = uVar8;
    uVar8 = FUN_0001a548(DAT_0001b0e0 + 0x1b076);
    iVar10 = DAT_0001b0e4;
    *(undefined4 *)(iVar9 + 0x1b082) = uVar8;
    *(int *)(iVar9 + 0x1b06e) = iVar10 + 0x1b082;
    *(int *)(iVar9 + 0x1b072) = DAT_0001b0e8 + 0x1b08c;
    memcpy(&uStack_18,(void *)(iVar2 + 0x1b03e),4);
    memcpy((void *)(iVar9 + 0x1b076),&uStack_18,4);
    memcpy((void *)((int)&uStack_18 + 4),(void *)(iVar2 + 0x1b042),4);
    pvVar7 = memcpy((void *)(iVar9 + 0x1b07a),(void *)((int)&uStack_18 + 4),4);
    *(undefined1 *)(iVar9 + 0x1b07e) = 0xdc;
    return pvVar7;
  case (void *)0x2:
    uVar8 = FUN_0001a548(DAT_0001b3e4 + 0x1b350);
    *(undefined4 *)(iVar3 + 0x1b3ce) = uVar8;
    uVar8 = FUN_0001a548(DAT_0001b3f0 + 0x1b360);
    iVar10 = DAT_0001b3f4 + 0x1b36e;
    *(undefined4 *)(iVar3 + 0x1b3d2) = uVar8;
    FUN_000183f4(uVar8,4,iVar10,iVar3 + 0x1b3d6);
    uVar8 = FUN_0001a548(DAT_0001b3f8 + 0x1b378);
    *(undefined4 *)(iVar3 + 0x1b3c2) = uVar8;
    uVar8 = FUN_0001a548(DAT_0001b3fc + 0x1b382);
    *(undefined4 *)(iVar3 + 0x1b3c6) = uVar8;
    uVar8 = FUN_0001a548(DAT_0001b400 + 0x1b38c);
    *(undefined4 *)(iVar3 + 0x1b3ca) = uVar8;
    uVar8 = FUN_0001a548(DAT_0001b404 + 0x1b396);
    iVar10 = DAT_0001b408;
    *(undefined4 *)(iVar3 + 0x1b3be) = uVar8;
    *(int *)(iVar3 + 0x1b38e) = iVar10 + 0x1b3a4;
    *(int *)(iVar3 + 0x1b392) = DAT_0001b40c + 0x1b3ae;
    memcpy(&uStack_18,(void *)(iVar4 + 0x1b366),4);
    memcpy((void *)(iVar3 + 0x1b396),&uStack_18,4);
    memcpy((void *)((int)&uStack_18 + 4),(void *)(iVar4 + 0x1b36a),4);
    pvVar7 = memcpy((void *)(iVar3 + 0x1b39a),(void *)((int)&uStack_18 + 4),4);
    *(undefined1 *)(iVar3 + 0x1b39e) = 0xb4;
    return pvVar7;
  case (void *)0x3:
    uStack_18._0_4_ = param_3;
    uStack_18._4_4_ = param_4;
    uVar8 = FUN_0001a548(DAT_0001b4ec + 0x1b44c);
    *(undefined4 *)(iVar5 + 0x1b452) = uVar8;
    uVar8 = FUN_0001a548(DAT_0001b4f8 + 0x1b45c);
    iVar10 = DAT_0001b4fc + 0x1b46a;
    *(undefined4 *)(iVar5 + 0x1b4d6) = uVar8;
    FUN_00018494(uVar8,4,iVar10,iVar5 + 0x1b4da);
    uVar8 = FUN_0001a548(DAT_0001b500 + 0x1b476);
    *(undefined4 *)(iVar5 + 0x1b456) = uVar8;
    uVar8 = FUN_0001a548(DAT_0001b504 + 0x1b480);
    *(undefined4 *)(iVar5 + 0x1b45a) = uVar8;
    uVar8 = FUN_0001a548(DAT_0001b508 + 0x1b48a);
    iVar10 = DAT_0001b50c;
    *(undefined4 *)(iVar5 + 0x1b45e) = uVar8;
    *(int *)(iVar5 + 0x1b48a) = iVar10 + 0x1b498;
    *(int *)(iVar5 + 0x1b48e) = DAT_0001b510 + 0x1b4a4;
    memcpy(&uStack_1c,(void *)(iVar6 + 0x1b462),4);
    memcpy((void *)(iVar5 + 0x1b492),&uStack_1c,4);
    memcpy(&uStack_18,(void *)(iVar6 + 0x1b45a),4);
    memcpy((void *)(iVar5 + 0x1b4de),&uStack_18,4);
    memcpy((void *)((int)&uStack_18 + 4),(void *)(iVar6 + 0x1b45e),4);
    memcpy((void *)(iVar5 + 0x1b496),(void *)((int)&uStack_18 + 4),4);
    *(undefined1 *)(iVar5 + 0x1b49a) = 0xdc;
    return pvVar7;
  default:
    return pvVar7;
  }
}


// ===== FUN_0001be60 @ 0001be60 =====

void FUN_0001be60(int *param_1,int *param_2)

{
  int *piVar1;
  uint uVar2;
  
  for (; param_1 != param_2; param_1 = param_1 + 10) {
    piVar1 = (int *)param_1[9];
    if ((piVar1 != param_1) && (piVar1 != (int *)0x0)) {
      uVar2 = *param_1 - (int)piVar1 & 0xfffffffe;
      if (uVar2 < 0x81) {
        std::__node_alloc::_M_deallocate(piVar1,uVar2);
      }
      else {
        operator_delete(piVar1);
      }
    }
  }
  return;
}


// ===== FUN_0001be8e @ 0001be8e =====

void FUN_0001be8e(int *param_1,int *param_2)

{
  void *pvVar1;
  uint uVar2;
  int iVar3;
  
  while (iVar3 = *param_1, iVar3 != *param_2) {
    pvVar1 = *(void **)(iVar3 + -4);
    if ((pvVar1 != (void *)(iVar3 + -0x28)) && (pvVar1 != (void *)0x0)) {
      uVar2 = *(int *)(iVar3 + -0x28) - (int)pvVar1 & 0xfffffffe;
      if (uVar2 < 0x81) {
        std::__node_alloc::_M_deallocate(pvVar1,uVar2);
      }
      else {
        operator_delete(pvVar1);
      }
    }
    *param_1 = *param_1 + -0x28;
  }
  return;
}


// ===== FUN_0001becc @ 0001becc =====

undefined4 * FUN_0001becc(undefined4 *param_1,undefined4 param_2)

{
  void *pvVar1;
  uint uVar2;
  undefined4 uStack_14;
  undefined4 local_10;
  undefined4 local_c;
  
  local_10 = param_1[1];
  local_c = *param_1;
  uStack_14 = param_2;
  FUN_0001be8e(&local_10,&local_c,0,&uStack_14,param_1);
  pvVar1 = (void *)*param_1;
  if (pvVar1 != (void *)0x0) {
    uVar2 = param_1[2] - (int)pvVar1 & 0xfffffff8;
    if (uVar2 < 0x81) {
      std::__node_alloc::_M_deallocate(pvVar1,uVar2);
    }
    else {
      operator_delete(pvVar1);
    }
  }
  return param_1;
}


// ===== FUN_0001bf04 @ 0001bf04 =====

uint FUN_0001bf04(undefined4 param_1,uint *param_2,int param_3,int param_4)

{
  uint uVar1;
  uint uVar2;
  int iVar3;
  uint *local_1c;
  
  uVar2 = *param_2;
  local_1c = param_2;
  if (DAT_0001bf68 < uVar2) {
    puts((char *)(DAT_0001bf70 + 0x1bf1c));
                    /* WARNING: Subroutine does not return */
    abort();
  }
  if (uVar2 != 0) {
    local_1c = (uint *)(uVar2 * 0x28);
    uVar2 = std::__node_alloc::allocate((uint *)&local_1c);
    uVar1 = __udivsi3(local_1c,0x28);
    *param_2 = uVar1;
  }
  uVar1 = uVar2;
  for (iVar3 = DAT_0001bf6c * (param_4 - param_3 >> 3); 0 < iVar3; iVar3 = iVar3 + -1) {
    if (uVar1 != 0) {
      FUN_00017360(uVar1,param_3);
    }
    param_3 = param_3 + 0x28;
    uVar1 = uVar1 + 0x28;
  }
  return uVar2;
}


// ===== FUN_0001bf74 @ 0001bf74 =====

int * FUN_0001bf74(int *param_1,int *param_2)

{
  void *pvVar1;
  uint uVar2;
  uint uVar3;
  uint uVar4;
  int iVar5;
  int iVar6;
  int iVar7;
  undefined1 auStack_34 [4];
  undefined1 auStack_30 [4];
  uint local_2c;
  int local_28;
  int local_24 [2];
  
  iVar5 = DAT_0001c0b0;
  if (param_2 != param_1) {
    iVar6 = *param_2;
    iVar7 = *param_1;
    uVar4 = DAT_0001c0b0 * (param_2[1] - iVar6 >> 3);
    uVar2 = DAT_0001c0b0 * (param_1[2] - iVar7 >> 3);
    if (uVar4 < uVar2 || uVar4 - uVar2 == 0) {
      uVar3 = DAT_0001c0b0 * (param_1[1] - iVar7 >> 3);
      iVar5 = iVar7;
      uVar2 = uVar4;
      if (uVar3 < uVar4) {
        for (iVar5 = ((int)(uVar3 * 0x28) >> 3) * DAT_0001c0b0; 0 < iVar5; iVar5 = iVar5 + -1) {
          if (iVar6 != iVar7) {
            FUN_000171a8(iVar7,*(undefined4 *)(iVar6 + 0x24),*(undefined4 *)(iVar6 + 0x20));
          }
          iVar6 = iVar6 + 0x28;
          iVar7 = iVar7 + 0x28;
        }
        iVar5 = param_1[1];
        iVar6 = *param_2 + (iVar5 - *param_1 & 0xfffffff8U);
        for (iVar7 = DAT_0001c0b0 * (param_2[1] - iVar6 >> 3); 0 < iVar7; iVar7 = iVar7 + -1) {
          if (iVar5 != 0) {
            FUN_00017360(iVar5,iVar6);
          }
          iVar6 = iVar6 + 0x28;
          iVar5 = iVar5 + 0x28;
        }
      }
      else {
        for (; 0 < (int)uVar2; uVar2 = uVar2 - 1) {
          if (iVar6 != iVar5) {
            FUN_000171a8(iVar5,*(undefined4 *)(iVar6 + 0x24),*(undefined4 *)(iVar6 + 0x20));
          }
          iVar6 = iVar6 + 0x28;
          iVar5 = iVar5 + 0x28;
        }
        FUN_0001be60((uVar4 & ~((int)uVar4 >> 0x1f)) * 0x28 + iVar7,param_1[1],0,auStack_30);
      }
    }
    else {
      local_2c = uVar4;
      iVar6 = FUN_0001bf04(param_1,&local_2c,iVar6);
      local_24[0] = param_1[1];
      local_28 = *param_1;
      FUN_0001be8e(local_24,&local_28,0,auStack_34);
      pvVar1 = (void *)*param_1;
      if (pvVar1 != (void *)0x0) {
        uVar2 = (param_1[2] - (int)pvVar1 >> 3) * iVar5 * 0x28;
        if (uVar2 < 0x81) {
          std::__node_alloc::_M_deallocate(pvVar1,uVar2);
        }
        else {
          operator_delete(pvVar1);
        }
      }
      *param_1 = iVar6;
      param_1[2] = local_2c * 0x28 + iVar6;
    }
    param_1[1] = uVar4 * 0x28 + *param_1;
  }
  return param_1;
}


// ===== FUN_0001c0b4 @ 0001c0b4 =====

void FUN_0001c0b4(int param_1,int param_2,undefined4 param_3,undefined4 param_4)

{
  int iVar1;
  int iVar2;
  uint uVar3;
  uint uVar4;
  
  if (param_1 != DAT_0001c13c + 0x1c652) {
    FUN_00016390(DAT_0001c13c + 0x1c652,*(undefined4 *)(param_1 + 0x14),
                 *(undefined4 *)(param_1 + 0x10),param_1,param_4);
  }
  if (param_2 != DAT_0001c140 + 0x1c67e) {
    FUN_00016390(DAT_0001c140 + 0x1c67e,*(undefined4 *)(param_2 + 0x14),
                 *(undefined4 *)(param_2 + 0x10));
  }
  iVar1 = DAT_0001c144;
  FUN_0001bf74(DAT_0001c144 + 0x1c590,param_3);
  iVar2 = DAT_0001c148;
  *(undefined4 *)(iVar1 + 0x1c584) = 0;
  *(undefined4 *)(iVar2 + 0x1c104) = 0;
  *(undefined4 *)(iVar2 + 0x1c108) = 0;
  *(undefined4 *)(iVar1 + 0x1c588) = 0xffffffff;
  *(undefined4 *)(iVar1 + 0x1c654) = 0;
  *(undefined4 *)(iVar1 + 0x1c678) = 0;
  *(undefined4 *)(iVar1 + 0x1c620) = 0;
  uVar3 = DAT_0001c138 * (*(int *)(iVar1 + 0x1c594) - *(int *)(iVar1 + 0x1c590) >> 3);
  uVar4 = uVar3 >> 3;
  *(uint *)(iVar1 + 0x1c58c) = uVar4;
  if ((uVar3 & 7) != 0) {
    *(uint *)(iVar1 + 0x1c58c) = uVar4 + 1;
  }
  return;
}


// ===== _INIT_3 @ 0001c14c =====

void _INIT_3(void)

{
  int iVar1;
  int iVar2;
  undefined4 uVar3;
  int iVar4;
  int iVar5;
  
  iVar2 = DAT_0001c1cc;
  iVar1 = DAT_0001c1c8;
  iVar4 = DAT_0001c1c8 + 0x1c6ea;
  *(int *)(DAT_0001c1c8 + 0x1c6fa) = iVar4;
  *(int *)(iVar1 + 0x1c6fe) = iVar4;
  iVar5 = DAT_0001c1d0;
  FUN_00015fd8(iVar4,0x10);
  uVar3 = *(undefined4 *)(iVar5 + 0x1c176);
  **(undefined1 **)(iVar1 + 0x1c6fa) = 0;
  iVar5 = iVar1 + 0x1c702;
  __aeabi_atexit(iVar4,iVar2 + 0x1c17a,uVar3);
  *(int *)(iVar1 + 0x1c712) = iVar5;
  *(int *)(iVar1 + 0x1c716) = iVar5;
  FUN_00015fd8(iVar5,0x10);
  **(undefined1 **)(iVar1 + 0x1c712) = 0;
  __aeabi_atexit(iVar5,iVar2 + 0x1c17a,uVar3);
  iVar2 = DAT_0001c1d4;
  *(undefined4 *)(iVar1 + 0x1c5fe) = 0;
  *(undefined4 *)(iVar1 + 0x1c602) = 0;
  *(undefined4 *)(iVar1 + 0x1c606) = 0;
  (*(code *)(DAT_00022ca8 + 0x22cac))(iVar1 + 0x1c5fe,iVar2 + 0x1c1c0,uVar3);
  return;
}


// ===== FUN_0001c200 @ 0001c200 =====

void FUN_0001c200(int *param_1)

{
  char *pcVar1;
  
  pcVar1 = (char *)FUN_00015d5c(*param_1);
  if (*pcVar1 == '\0') {
    *param_1 = *param_1 + 1;
  }
  return;
}


// ===== FUN_0001c216 @ 0001c216 =====

int FUN_0001c216(void)

{
  byte *pbVar1;
  int iVar2;
  
  pbVar1 = (byte *)FUN_00015d5c();
  iVar2 = 1 - (uint)*pbVar1;
  if (1 < *pbVar1) {
    iVar2 = 0;
  }
  return iVar2;
}


// ===== FUN_0001c28c @ 0001c28c =====

void FUN_0001c28c(ushort *param_1)

{
  int iVar1;
  uint uVar2;
  bool bVar3;
  uint local_c;
  
  uVar2 = 0x18;
  local_c = 0x18;
  iVar1 = std::__node_alloc::allocate(&local_c);
  bVar3 = iVar1 != -0x10;
  if (bVar3) {
    uVar2 = (uint)*param_1;
  }
  if (bVar3) {
    *(short *)(iVar1 + 0x10) = (short)uVar2;
    uVar2 = *(uint *)(param_1 + 2);
  }
  if (bVar3) {
    *(uint *)(iVar1 + 0x14) = uVar2;
  }
  *(undefined4 *)(iVar1 + 8) = 0;
  *(undefined4 *)(iVar1 + 0xc) = 0;
  return;
}


// ===== FUN_0001c2b2 @ 0001c2b2 =====

void * FUN_0001c2b2(void *param_1,void *param_2,void *param_3)

{
  if (param_2 != param_1) {
    param_3 = memcpy(param_3,param_1,(int)param_2 - (int)param_1);
    param_3 = (void *)((int)param_3 + ((int)param_2 - (int)param_1));
  }
  return param_3;
}


// ===== FUN_0001c3fc @ 0001c3fc =====

int FUN_0001c3fc(int param_1,uint param_2,uint param_3)

{
  int iVar1;
  size_t __n;
  int iVar2;
  void *__src;
  void *__dest;
  uint uVar3;
  undefined8 uVar4;
  
  iVar2 = *(int *)(param_1 + 0x14);
  iVar1 = *(int *)(param_1 + 0x10);
  uVar3 = iVar1 - iVar2;
  if (uVar3 < param_2) {
    uVar4 = std::__stl_throw_out_of_range((char *)(DAT_0001c440 + 0x1c410));
    param_2 = (uint)((ulonglong)uVar4 >> 0x20);
    iVar1 = (int)uVar4;
  }
  uVar3 = uVar3 - param_2;
  if (uVar3 < param_3) {
    param_3 = uVar3;
  }
  __dest = (void *)(iVar2 + param_2);
  __src = (void *)(iVar2 + param_2 + param_3);
  if (__dest != __src) {
    __n = (iVar1 - (int)__src) + 1;
    if (__n != 0) {
      memmove(__dest,__src,__n);
    }
    *(int *)(param_1 + 0x10) = (int)__dest + (*(int *)(param_1 + 0x10) - (int)__src);
  }
  return param_1;
}


// ===== FUN_0001c444 @ 0001c444 =====

uint * FUN_0001c444(uint *param_1,uint param_2)

{
  uint local_c;
  
  *param_1 = 0;
  param_1[1] = 0;
  param_1[2] = 0;
  if (0x1fffffff < param_2) {
    local_c = param_2;
    puts((char *)(DAT_0001c484 + 0x1c45c));
                    /* WARNING: Subroutine does not return */
    abort();
  }
  local_c = param_2;
  if (param_2 != 0) {
    local_c = param_2 << 3;
    param_2 = std::__node_alloc::allocate(&local_c);
    local_c = local_c >> 3;
  }
  *param_1 = param_2;
  param_1[1] = param_2;
  param_1[2] = param_2 + local_c * 8;
  return param_1;
}


// ===== FUN_0001c488 @ 0001c488 =====

undefined8 FUN_0001c488(int *param_1,int *param_2,undefined4 param_3)

{
  int iVar1;
  uint uVar2;
  int iVar3;
  int iVar4;
  int iVar5;
  uint uVar6;
  undefined4 unaff_r7;
  bool bVar7;
  int *piStack_1c;
  undefined4 uStack_18;
  
  piStack_1c = param_2;
  uStack_18 = param_3;
  FUN_0001c444(param_1,param_2[1] - *param_2 >> 3,&piStack_1c);
  iVar1 = *param_2;
  iVar5 = param_2[1];
  iVar3 = *param_1;
  iVar4 = 0;
  uVar6 = iVar5 - iVar1 >> 3;
  for (uVar2 = uVar6; 0 < (int)uVar2; uVar2 = uVar2 - 1) {
    bVar7 = iVar3 + iVar4 != 0;
    if (bVar7) {
      unaff_r7 = *(undefined4 *)(iVar1 + iVar4);
    }
    if (bVar7) {
      *(undefined4 *)(iVar3 + iVar4) = unaff_r7;
      unaff_r7 = *(undefined4 *)(iVar1 + iVar4 + 4);
    }
    if (bVar7) {
      *(undefined4 *)(iVar3 + iVar4 + 4) = unaff_r7;
    }
    iVar4 = iVar4 + 8;
  }
  param_1[1] = iVar3 + (uVar6 & ~(iVar5 - iVar1 >> 0x1f)) * 8;
  return CONCAT44(param_1,param_1);
}


// ===== FUN_0001c4d2 @ 0001c4d2 =====

int FUN_0001c4d2(int param_1,int param_2)

{
  int iVar1;
  undefined4 uVar2;
  int iVar3;
  int iVar4;
  int iVar5;
  void *local_24;
  int local_20;
  int local_1c;
  
  uVar2 = FUN_00019e10();
  FUN_0001c488(&local_24,uVar2);
  iVar4 = 0;
  for (iVar5 = 0; (iVar5 != param_2 && (iVar5 != local_20 - (int)local_24 >> 3)); iVar5 = iVar5 + 1)
  {
    *(undefined4 *)(param_1 + iVar4) = *(undefined4 *)((int)local_24 + iVar4);
    iVar1 = iVar4 + 4;
    iVar3 = param_1 + iVar4;
    iVar4 = iVar4 + 8;
    *(undefined4 *)(iVar3 + 4) = *(undefined4 *)((int)local_24 + iVar1);
  }
  if (local_24 != (void *)0x0) {
    std::__node_alloc::deallocate(local_24,local_1c - (int)local_24 & 0xfffffff8);
  }
  return iVar5;
}


// ===== FUN_0001c522 @ 0001c522 =====

int FUN_0001c522(int param_1)

{
  *(int *)(param_1 + 0x10) = param_1;
  *(int *)(param_1 + 0x14) = param_1;
  FUN_00015fd8(param_1,0x10);
  **(undefined1 **)(param_1 + 0x10) = 0;
  return param_1;
}


// ===== FUN_0001c53a @ 0001c53a =====

undefined4 FUN_0001c53a(undefined4 param_1,void *param_2,size_t param_3)

{
  int iVar1;
  undefined4 uVar2;
  uint uVar3;
  undefined1 auStack_30 [20];
  int local_1c;
  
  uVar3 = 1 - (int)param_2;
  if ((void *)0x1 < param_2) {
    uVar3 = 0;
  }
  if (param_3 == 0) {
    uVar3 = uVar3 | 1;
  }
  if (uVar3 == 0) {
    memset(param_2,0,param_3);
    FUN_0001c522(auStack_30);
    iVar1 = FUN_000167fc(param_1,auStack_30);
    if (iVar1 == 0) {
      uVar2 = 0;
    }
    else {
      for (uVar3 = 0; (*(char *)(local_1c + uVar3) != '\0' && (uVar3 < param_3 - 1));
          uVar3 = uVar3 + 1) {
        *(char *)((int)param_2 + uVar3) = *(char *)(local_1c + uVar3);
      }
      uVar2 = 1;
    }
    FUN_00015f34(auStack_30);
  }
  else {
    uVar2 = 0;
  }
  return uVar2;
}


// ===== FUN_0001c596 @ 0001c596 =====

undefined4 FUN_0001c596(undefined4 param_1,void *param_2,size_t param_3)

{
  int iVar1;
  undefined4 uVar2;
  uint uVar3;
  undefined1 auStack_30 [20];
  int local_1c;
  
  uVar3 = 1 - (int)param_2;
  if ((void *)0x1 < param_2) {
    uVar3 = 0;
  }
  if (param_3 == 0) {
    uVar3 = uVar3 | 1;
  }
  if (uVar3 == 0) {
    memset(param_2,0,param_3);
    FUN_0001c522(auStack_30);
    iVar1 = FUN_0001685c(param_1,auStack_30);
    if (iVar1 == 0) {
      uVar2 = 0;
    }
    else {
      for (uVar3 = 0; (*(char *)(local_1c + uVar3) != '\0' && (uVar3 < param_3 - 1));
          uVar3 = uVar3 + 1) {
        *(char *)((int)param_2 + uVar3) = *(char *)(local_1c + uVar3);
      }
      uVar2 = 1;
    }
    FUN_00015f34(auStack_30);
  }
  else {
    uVar2 = 0;
  }
  return uVar2;
}


// ===== FUN_0001c5f4 @ 0001c5f4 =====

void FUN_0001c5f4(undefined4 param_1,code *param_2)

{
  void *pvVar1;
  int iVar2;
  uint uVar3;
  int iVar4;
  void *pvVar5;
  void *__s2;
  int iVar6;
  void *local_a4;
  void *local_a0;
  int local_9c;
  undefined1 auStack_98 [24];
  undefined1 auStack_80 [24];
  undefined1 auStack_68 [16];
  int local_58;
  void *local_54;
  undefined1 auStack_50 [24];
  undefined1 auStack_38 [28];
  
  iVar4 = 0;
  local_a4 = (void *)0x0;
  local_a0 = (void *)0x0;
  local_9c = 0;
  FUN_00016048(auStack_98,param_1);
  iVar2 = FUN_00018df0(auStack_98,&local_a4);
  FUN_00015f34(auStack_98);
  pvVar5 = local_a0;
  pvVar1 = local_a4;
  if (iVar2 != 0) {
    __s2 = (void *)(DAT_0001c6d4 + 0x1c69a);
    for (iVar2 = 0; pvVar5 = local_a0, pvVar1 = local_a4,
        iVar2 < DAT_0001c6d0 * ((int)local_a0 - (int)local_a4 >> 3); iVar2 = iVar2 + 1) {
      FUN_00016048(auStack_80,(int)local_a4 + iVar4);
      FUN_0001dec8(auStack_68,auStack_80,1);
      if (local_58 - (int)local_54 == 2) {
        uVar3 = memcmp(local_54,__s2,2);
        iVar6 = 1 - uVar3;
        if (1 < uVar3) {
          iVar6 = 0;
        }
      }
      else {
        iVar6 = 0;
      }
      FUN_00015f34(auStack_68);
      FUN_00015f34(auStack_80);
      if (iVar6 != 0) {
        FUN_00016048(auStack_50,param_1);
        FUN_00016048(auStack_38,(int)local_a4 + iVar4);
        (*param_2)(auStack_50,auStack_38);
        FUN_00015f34(auStack_38);
        FUN_00015f34(auStack_50);
      }
      iVar4 = iVar4 + 0x18;
    }
  }
  while (pvVar5 != pvVar1) {
    FUN_00015f34((void *)((int)pvVar5 + -0x18));
    pvVar5 = (void *)((int)pvVar5 + -0x18);
  }
  if (local_a4 != (void *)0x0) {
    std::__node_alloc::deallocate(local_a4,local_9c - (int)local_a4 & 0xfffffff8);
  }
  return;
}


// ===== FUN_0001c6d8 @ 0001c6d8 =====

int FUN_0001c6d8(int param_1,char *param_2)

{
  size_t sVar1;
  undefined1 *puVar2;
  
  *(int *)(param_1 + 0x10) = param_1;
  *(int *)(param_1 + 0x14) = param_1;
  sVar1 = strlen(param_2);
  FUN_00015fd8(param_1,sVar1 + 1);
  puVar2 = (undefined1 *)FUN_0001c2b2(param_2,param_2 + sVar1,*(undefined4 *)(param_1 + 0x14));
  *(undefined1 **)(param_1 + 0x10) = puVar2;
  *puVar2 = 0;
  return param_1;
}


// ===== FUN_0001c706 @ 0001c706 =====

int FUN_0001c706(int *param_1)

{
  int iVar1;
  int *piVar2;
  
  piVar2 = (int *)param_1[5];
  if (piVar2 == param_1) {
    iVar1 = (int)piVar2 + (0x10 - piVar2[4]);
  }
  else {
    iVar1 = *param_1 - param_1[4];
  }
  return iVar1;
}


// ===== FUN_0001c724 @ 0001c724 =====

void FUN_0001c724(undefined4 param_1,undefined4 param_2)

{
  int iVar1;
  int iVar2;
  undefined1 auStack_b8 [24];
  undefined1 auStack_a0 [16];
  undefined4 local_90;
  undefined4 local_8c;
  undefined1 auStack_88 [24];
  undefined1 auStack_70 [16];
  undefined4 local_60;
  undefined4 local_5c;
  undefined1 auStack_58 [24];
  undefined1 auStack_40 [24];
  undefined1 auStack_28 [28];
  
  iVar2 = DAT_0001c7d0;
  FUN_00016048(auStack_b8,param_1);
  iVar1 = iVar2 + 0x1c73a;
  FUN_0001da8e(auStack_a0,auStack_b8,1);
  FUN_00016390(iVar1,local_8c,local_90);
  FUN_00015f34(auStack_a0);
  FUN_00015f34(auStack_b8);
  FUN_00016048(auStack_88,param_2);
  iVar2 = iVar2 + 0x1c752;
  FUN_0001da8e(auStack_70,auStack_88,1);
  FUN_00016390(iVar2,local_5c,local_60);
  FUN_00015f34(auStack_70);
  FUN_00015f34(auStack_88);
  FUN_00016048(auStack_58,iVar2);
  FUN_0001c5f4(auStack_58,DAT_0001c7d4 + 0x1c794);
  FUN_00015f34(auStack_58);
  FUN_00016048(auStack_40,iVar1);
  FUN_0001c5f4(auStack_40,DAT_0001c7d8 + 0x1c7ac);
  FUN_00015f34(auStack_40);
  FUN_00016048(auStack_28,iVar2);
  FUN_0001c5f4(auStack_28,DAT_0001c7dc + 0x1c7c4);
  FUN_00015f34(auStack_28);
  return;
}


// ===== FUN_0001c7e0 @ 0001c7e0 =====

void FUN_0001c7e0(undefined4 param_1,undefined4 param_2)

{
  int iVar1;
  code *pcVar2;
  undefined1 auStack_40 [20];
  undefined4 local_2c;
  undefined1 auStack_28 [20];
  undefined4 local_14;
  
  FUN_000168dc(auStack_40,param_1,param_2);
  FUN_0001858c(DAT_0001c850 + 0x1c7fa,local_2c);
  FUN_00015f34(auStack_40);
  FUN_000168dc(auStack_28,param_1,param_2);
  iVar1 = dlopen(local_14,0);
  FUN_00015f34(auStack_28);
  FUN_0001858c(DAT_0001c854 + 0x1c824,iVar1);
  if ((iVar1 == 0) || (pcVar2 = (code *)dlsym(iVar1,DAT_0001c858 + 0x1c830), pcVar2 == (code *)0x0))
  {
    iVar1 = DAT_0001c864 + 0x1c84a;
  }
  else {
    (*pcVar2)(DAT_0001c85c + 0x1c86c);
    iVar1 = DAT_0001c860 + 0x1c844;
  }
  FUN_0001858c(iVar1);
  return;
}


// ===== FUN_0001c868 @ 0001c868 =====

void FUN_0001c868(undefined4 param_1,undefined4 param_2)

{
  void *__ptr;
  FILE *__s;
  size_t local_5c;
  undefined1 auStack_58 [20];
  undefined4 local_44;
  undefined1 auStack_40 [20];
  char *local_2c;
  undefined1 auStack_28 [28];
  
  FUN_000168dc(auStack_58,param_1,param_2);
  FUN_000168dc(auStack_40,DAT_0001c8e8 + 0x1c89c,param_2);
  FUN_00016048(auStack_28,auStack_58);
  __ptr = (void *)FUN_000186c8(auStack_28,&local_5c);
  FUN_00015f34(auStack_28);
  if (__ptr != (void *)0x0) {
    if ((local_5c != 0) &&
       (__s = fopen(local_2c,(char *)(DAT_0001c8ec + 0x1c8ae)), __s != (FILE *)0x0)) {
      FUN_0001858c(DAT_0001c8f0 + 0x1c8be,local_44,local_2c);
      fwrite(__ptr,1,local_5c,__s);
      fclose(__s);
    }
    free(__ptr);
  }
  FUN_00015f34(auStack_40);
  FUN_00015f34(auStack_58);
  return;
}


// ===== FUN_0001c8f4 @ 0001c8f4 =====

void FUN_0001c8f4(undefined4 param_1,undefined4 param_2)

{
  undefined1 auStack_40 [20];
  undefined4 local_2c;
  undefined1 auStack_28 [20];
  char *local_14;
  
  FUN_000168dc(auStack_40,param_1,param_2);
  FUN_0001858c(DAT_0001c930 + 0x1c90e,local_2c);
  FUN_00015f34(auStack_40);
  FUN_000168dc(auStack_28,param_1,param_2);
  remove(local_14);
  FUN_00015f34(auStack_28);
  return;
}


// ===== FUN_0001c934 @ 0001c934 =====

void FUN_0001c934(undefined4 param_1,void *param_2)

{
  void *pvVar1;
  
  while (param_2 != (void *)0x0) {
    FUN_0001c934(param_1,*(undefined4 *)((int)param_2 + 0xc));
    pvVar1 = *(void **)((int)param_2 + 8);
    std::__node_alloc::deallocate(param_2,0x18);
    param_2 = pvVar1;
  }
  return;
}


// ===== FUN_0001c956 @ 0001c956 =====

int FUN_0001c956(int param_1)

{
  if (*(int *)(param_1 + 0x10) != 0) {
    FUN_0001c934(param_1,*(undefined4 *)(param_1 + 4));
    *(int *)(param_1 + 8) = param_1;
    *(undefined4 *)(param_1 + 4) = 0;
    *(int *)(param_1 + 0xc) = param_1;
    *(undefined4 *)(param_1 + 0x10) = 0;
  }
  return param_1;
}


// ===== FUN_0001c972 @ 0001c972 =====

void FUN_0001c972(undefined4 param_1,void *param_2)

{
  void *pvVar1;
  
  while (param_2 != (void *)0x0) {
    FUN_0001c972(param_1,*(undefined4 *)((int)param_2 + 0xc));
    pvVar1 = *(void **)((int)param_2 + 8);
    FUN_00015f34((int)param_2 + 0x28);
    FUN_00015f34((int)param_2 + 0x10);
    std::__node_alloc::deallocate(param_2,0x44);
    param_2 = pvVar1;
  }
  return;
}


// ===== FUN_0001c9a4 @ 0001c9a4 =====

int FUN_0001c9a4(int param_1)

{
  if (*(int *)(param_1 + 0x10) != 0) {
    FUN_0001c972(param_1,*(undefined4 *)(param_1 + 4));
    *(int *)(param_1 + 8) = param_1;
    *(undefined4 *)(param_1 + 4) = 0;
    *(int *)(param_1 + 0xc) = param_1;
    *(undefined4 *)(param_1 + 0x10) = 0;
  }
  return param_1;
}


// ===== FUN_0001c9c0 @ 0001c9c0 =====

undefined8 FUN_0001c9c0(undefined4 *param_1,undefined1 *param_2,undefined1 *param_3)

{
  uint uVar1;
  undefined1 *__dest;
  undefined1 *puVar2;
  void *__src;
  uint uVar3;
  undefined1 *puVar4;
  undefined1 *local_24;
  undefined1 *puStack_20;
  
  if (param_2 != param_3) {
    uVar3 = (int)param_3 - (int)param_2;
    local_24 = param_2;
    puStack_20 = param_3;
    uVar1 = FUN_0001c706();
    if (uVar3 < uVar1) {
      *(undefined1 *)param_1[4] = *param_2;
      FUN_0001c2b2(param_2 + 1,param_3,param_1[4] + 1);
      *(undefined1 *)(param_1[4] + uVar3) = 0;
      param_1[4] = param_1[4] + uVar3;
    }
    else {
      __dest = (undefined1 *)FUN_00016294(param_1,uVar3);
      puVar4 = __dest;
      if (__dest != (undefined1 *)0x0) {
        local_24 = __dest;
        __dest = (undefined1 *)std::__node_alloc::allocate((uint *)&local_24);
        puVar4 = local_24;
      }
      __src = (void *)param_1[5];
      if ((void *)param_1[4] != __src) {
        memcpy(__dest,__src,(int)param_1[4] - (int)__src);
      }
      puVar2 = (undefined1 *)FUN_0001c2b2(param_2,param_3);
      *puVar2 = 0;
      FUN_00015f34(param_1);
      *param_1 = __dest + (int)puVar4;
      param_1[4] = puVar2;
      param_1[5] = __dest;
    }
  }
  return CONCAT44(param_1,param_1);
}


// ===== FUN_0001ca54 @ 0001ca54 =====

undefined8 FUN_0001ca54(int param_1,int param_2,char *param_3)

{
  size_t sVar1;
  int iVar2;
  int iVar3;
  int iStack_1c;
  char *pcStack_18;
  
  iStack_1c = param_2;
  pcStack_18 = param_3;
  sVar1 = strlen(param_3);
  iVar3 = *(int *)(param_2 + 0x14);
  iVar2 = *(int *)(param_2 + 0x10);
  *(int *)(param_1 + 0x10) = param_1;
  *(int *)(param_1 + 0x14) = param_1;
  FUN_00015fd8(param_1,(iVar2 - iVar3) + 1 + sVar1);
  **(undefined1 **)(param_1 + 0x10) = 0;
  FUN_000162cc(param_1,*(undefined4 *)(param_2 + 0x14),*(undefined4 *)(param_2 + 0x10));
  FUN_0001c9c0(param_1,param_3,param_3 + sVar1,&iStack_1c);
  return CONCAT44(param_1,param_1);
}


// ===== FUN_0001ca98 @ 0001ca98 =====

void FUN_0001ca98(undefined4 param_1)

{
  undefined1 auStack_38 [24];
  undefined1 auStack_20 [20];
  undefined4 local_c;
  
  FUN_0001c6d8(auStack_38,DAT_0001cac8 + 0x1caa4);
  FUN_0001ca54(auStack_20,auStack_38,param_1);
  FUN_0001858c(local_c);
  FUN_00015f34(auStack_20);
  FUN_00015f34(auStack_38);
  return;
}


// ===== FUN_0001cacc @ 0001cacc =====

void FUN_0001cacc(int *param_1)

{
  int iVar1;
  int iVar2;
  int iVar3;
  
  iVar2 = *param_1;
  iVar1 = *(int *)(iVar2 + 0xc);
  if (*(int *)(iVar2 + 0xc) == 0) {
    for (iVar3 = *(int *)(iVar2 + 4); iVar2 == *(int *)(iVar3 + 0xc); iVar3 = *(int *)(iVar3 + 4)) {
      iVar2 = iVar3;
    }
    if (*(int *)(iVar2 + 0xc) == iVar3) {
      iVar3 = iVar2;
    }
  }
  else {
    do {
      iVar3 = iVar1;
      iVar1 = *(int *)(iVar3 + 8);
    } while (*(int *)(iVar3 + 8) != 0);
  }
  *param_1 = iVar3;
  return;
}


// ===== FUN_0001caf8 @ 0001caf8 =====

uint FUN_0001caf8(int param_1,int param_2,undefined4 param_3,undefined4 param_4)

{
  uint uVar1;
  
  uVar1 = FUN_00019f8a(*(undefined4 *)(param_1 + 0x14),*(undefined4 *)(param_1 + 0x10),
                       *(undefined4 *)(param_2 + 0x14),*(undefined4 *)(param_2 + 0x10),param_4);
  return uVar1 >> 0x1f;
}


// ===== FUN_0001cb0e @ 0001cb0e =====

int FUN_0001cb0e(int param_1,undefined4 param_2)

{
  int iVar1;
  int iVar2;
  int iVar3;
  
  iVar1 = *(int *)(param_1 + 4);
  iVar3 = param_1;
  while (iVar2 = iVar1, iVar2 != 0) {
    iVar1 = FUN_0001caf8(iVar2 + 0x10,param_2);
    if (iVar1 == 0) {
      iVar1 = *(int *)(iVar2 + 8);
      iVar3 = iVar2;
    }
    else {
      iVar1 = *(int *)(iVar2 + 0xc);
    }
  }
  if ((iVar3 != param_1) && (iVar1 = FUN_0001caf8(param_2,iVar3 + 0x10), iVar1 != 0)) {
    iVar3 = param_1;
  }
  return iVar3;
}


// ===== FUN_0001cb4a @ 0001cb4a =====

void FUN_0001cb4a(int *param_1)

{
  int iVar1;
  int iVar2;
  int iVar3;
  
  iVar2 = *param_1;
  iVar1 = *(int *)(iVar2 + 0xc);
  if (*(int *)(iVar2 + 0xc) == 0) {
    for (iVar3 = *(int *)(iVar2 + 4); iVar2 == *(int *)(iVar3 + 0xc); iVar3 = *(int *)(iVar3 + 4)) {
      iVar2 = iVar3;
    }
    if (*(int *)(iVar2 + 0xc) == iVar3) {
      iVar3 = iVar2;
    }
  }
  else {
    do {
      iVar3 = iVar1;
      iVar1 = *(int *)(iVar3 + 8);
    } while (*(int *)(iVar3 + 8) != 0);
  }
  *param_1 = iVar3;
  return;
}


// ===== FUN_0001cb76 @ 0001cb76 =====

char * FUN_0001cb76(char *param_1,char *param_2,char *param_3)

{
  char cVar1;
  int iVar2;
  
  for (iVar2 = (int)param_2 - (int)param_1 >> 2; 0 < iVar2; iVar2 = iVar2 + -1) {
    cVar1 = *param_3;
    if (*param_1 == cVar1) {
      return param_1;
    }
    if (param_1[1] == cVar1) {
      return param_1 + 1;
    }
    if (param_1[2] == cVar1) {
      return param_1 + 2;
    }
    if (param_1[3] == cVar1) {
      return param_1 + 3;
    }
    param_1 = param_1 + 4;
  }
  iVar2 = (int)param_2 - (int)param_1;
  if (iVar2 != 2) {
    if (iVar2 != 3) {
      if (iVar2 != 1) {
        return param_2;
      }
      goto LAB_0001cbd2;
    }
    if (*param_1 == *param_3) {
      return param_1;
    }
    param_1 = param_1 + 1;
  }
  if (*param_1 == *param_3) {
    return param_1;
  }
  param_1 = param_1 + 1;
LAB_0001cbd2:
  if (*param_1 != *param_3) {
    param_1 = param_2;
  }
  return param_1;
}


// ===== FUN_0001cbe4 @ 0001cbe4 =====

char * FUN_0001cbe4(char *param_1)

{
  char *pcVar1;
  char *pcVar2;
  
  if ((*param_1 == '\0') && (*(char **)(*(int *)(param_1 + 4) + 4) == param_1)) {
    pcVar2 = *(char **)(*(char **)(*(int *)(param_1 + 4) + 4) + 0xc);
  }
  else {
    pcVar1 = *(char **)(param_1 + 8);
    if (*(char **)(param_1 + 8) == (char *)0x0) {
      for (pcVar2 = *(char **)(param_1 + 4); param_1 == *(char **)(pcVar2 + 8);
          pcVar2 = *(char **)(pcVar2 + 4)) {
        param_1 = pcVar2;
      }
    }
    else {
      do {
        pcVar2 = pcVar1;
        pcVar1 = *(char **)(pcVar2 + 0xc);
      } while (*(char **)(pcVar2 + 0xc) != (char *)0x0);
    }
  }
  return pcVar2;
}


// ===== FUN_0001cc16 @ 0001cc16 =====

undefined8 FUN_0001cc16(undefined4 param_1,int param_2,undefined4 param_3)

{
  int iVar1;
  uint local_14;
  undefined4 uStack_10;
  
  local_14 = 0x44;
  uStack_10 = param_3;
  iVar1 = std::__node_alloc::allocate(&local_14);
  if (iVar1 + 0x10 != 0) {
    FUN_00016048(iVar1 + 0x10,param_2);
    FUN_00016048(iVar1 + 0x28,param_2 + 0x18);
    *(undefined4 *)(iVar1 + 0x40) = *(undefined4 *)(param_2 + 0x30);
  }
  *(undefined4 *)(iVar1 + 8) = 0;
  *(undefined4 *)(iVar1 + 0xc) = 0;
  return CONCAT44(param_1,iVar1);
}


// ===== FUN_0001cc4c @ 0001cc4c =====

int * FUN_0001cc4c(int *param_1,int param_2,int param_3,ushort *param_4,int param_5,int param_6)

{
  int iVar1;
  
  if (param_3 == param_2) {
    iVar1 = FUN_0001c28c();
    *(int *)(param_3 + 8) = iVar1;
    *(int *)(param_3 + 4) = iVar1;
    *(int *)(param_3 + 0xc) = iVar1;
  }
  else if ((param_6 == 0) && ((param_5 != 0 || (*param_4 < *(ushort *)(param_3 + 0x10))))) {
    iVar1 = FUN_0001c28c();
    *(int *)(param_3 + 8) = iVar1;
    if (param_3 == *(int *)(param_2 + 8)) {
      *(int *)(param_2 + 8) = iVar1;
    }
  }
  else {
    iVar1 = FUN_0001c28c();
    *(int *)(param_3 + 0xc) = iVar1;
    if (param_3 == *(int *)(param_2 + 0xc)) {
      *(int *)(param_2 + 0xc) = iVar1;
    }
  }
  *(int *)(iVar1 + 4) = param_3;
  FUN_00019016(iVar1,param_2 + 4);
  *(int *)(param_2 + 0x10) = *(int *)(param_2 + 0x10) + 1;
  *param_1 = iVar1;
  return param_1;
}


// ===== FUN_0001ccb0 @ 0001ccb0 =====

int * FUN_0001ccb0(int *param_1,int param_2,ushort *param_3)

{
  int iVar1;
  undefined1 uVar2;
  int iVar3;
  int iVar4;
  bool bVar5;
  int local_20;
  int local_1c [2];
  
  bVar5 = true;
  iVar1 = *(int *)(param_2 + 4);
  iVar4 = param_2;
  while (iVar3 = iVar1, iVar3 != 0) {
    bVar5 = *(ushort *)(iVar3 + 0x10) <= *param_3;
    if (bVar5) {
      iVar1 = *(int *)(iVar3 + 0xc);
    }
    else {
      iVar1 = *(int *)(iVar3 + 8);
    }
    bVar5 = !bVar5;
    iVar4 = iVar3;
  }
  iVar1 = iVar4;
  if (bVar5) {
    if (iVar4 != *(int *)(param_2 + 8)) {
      iVar1 = FUN_0001cbe4(iVar4);
      goto LAB_0001cd00;
    }
    FUN_0001cc4c(&local_20,param_2,iVar4,param_3,iVar4,0);
  }
  else {
LAB_0001cd00:
    bVar5 = *param_3 <= *(ushort *)(iVar1 + 0x10);
    if (bVar5) {
      *param_1 = iVar1;
    }
    uVar2 = 0;
    if (bVar5) goto LAB_0001cd26;
    FUN_0001cc4c(local_1c,param_2,iVar4,param_3,0,0);
    local_20 = local_1c[0];
  }
  *param_1 = local_20;
  uVar2 = 1;
LAB_0001cd26:
  *(undefined1 *)(param_1 + 1) = uVar2;
  return param_1;
}


// ===== FUN_0001cd2e @ 0001cd2e =====

int * FUN_0001cd2e(int *param_1,int param_2,int *param_3,ushort *param_4)

{
  bool bVar1;
  ushort uVar2;
  int iVar3;
  bool bVar4;
  int iVar5;
  int iVar6;
  int iVar7;
  int local_44;
  int local_40 [2];
  int local_38 [2];
  int local_30 [2];
  int local_28 [2];
  
  iVar6 = *param_3;
  if (iVar6 == *(int *)(param_2 + 8)) {
    if (*(int *)(param_2 + 0x10) == 0) {
      FUN_0001ccb0(local_40,param_2,param_4);
      goto LAB_0001ce7e;
    }
    if (*(ushort *)(iVar6 + 0x10) <= *param_4) {
      if (*param_4 <= *(ushort *)(iVar6 + 0x10)) {
        *param_1 = iVar6;
        return param_1;
      }
      local_44 = iVar6;
      FUN_0001cacc(&local_44);
      if (local_44 == param_2) {
        param_2 = local_44;
        iVar3 = *param_3;
        iVar5 = 0;
        iVar7 = *param_3;
      }
      else {
        if (*(ushort *)(local_44 + 0x10) <= *param_4) {
          FUN_0001ccb0(local_38,param_2,param_4);
          local_40[0] = local_38[0];
          goto LAB_0001ce7e;
        }
        iVar3 = *param_3;
        if (*(int *)(iVar3 + 0xc) == 0) {
          iVar5 = 0;
          iVar7 = iVar3;
        }
        else {
          param_2 = param_2;
          iVar3 = local_44;
          iVar5 = local_44;
          iVar7 = 0;
        }
      }
      goto LAB_0001ce60;
    }
  }
  else {
    uVar2 = *param_4;
    if (iVar6 == param_2) {
      if (uVar2 <= *(ushort *)(*(int *)(iVar6 + 0xc) + 0x10)) {
        FUN_0001ccb0(local_30,iVar6,param_4);
        local_40[0] = local_30[0];
LAB_0001ce7e:
        *param_1 = local_40[0];
        return param_1;
      }
      param_2 = iVar6;
      iVar3 = *(int *)(iVar6 + 0xc);
      iVar5 = 0;
      iVar7 = iVar6;
      goto LAB_0001ce60;
    }
    iVar3 = FUN_0001cbe4(iVar6);
    bVar1 = uVar2 < *(ushort *)(iVar6 + 0x10);
    if ((!bVar1) || (uVar2 <= *(ushort *)(iVar3 + 0x10))) {
      local_44 = iVar6;
      FUN_0001cacc(&local_44);
      bVar4 = false;
      if (!bVar1) {
        if (*(ushort *)(*param_3 + 0x10) < *param_4) {
          if ((local_44 == param_2) || (*param_4 < *(ushort *)(local_44 + 0x10))) {
            iVar3 = *param_3;
            iVar5 = *(int *)(iVar3 + 0xc);
            iVar7 = iVar3;
            if (iVar5 != 0) {
              iVar3 = local_44;
              iVar5 = local_44;
              iVar7 = 0;
            }
            goto LAB_0001ce60;
          }
          bVar4 = true;
        }
        else {
          bVar4 = false;
        }
      }
      if (bVar1 == bVar4) {
        local_40[0] = *param_3;
      }
      else {
        FUN_0001ccb0(local_28,param_2,param_4);
        local_40[0] = local_28[0];
      }
      goto LAB_0001ce7e;
    }
    iVar5 = *(int *)(iVar3 + 0xc);
    iVar7 = iVar3;
    if (iVar5 == 0) goto LAB_0001ce60;
  }
  param_2 = param_2;
  iVar3 = iVar6;
  iVar5 = iVar6;
  iVar7 = 0;
LAB_0001ce60:
  FUN_0001cc4c(param_1,param_2,iVar3,param_4,iVar5,iVar7);
  return param_1;
}


// ===== FUN_0001ce88 @ 0001ce88 =====

int FUN_0001ce88(int param_1,ushort *param_2)

{
  int iVar1;
  int local_20;
  int local_1c;
  ushort local_18 [2];
  undefined4 local_14;
  
  local_1c = param_1;
  iVar1 = *(int *)(param_1 + 4);
  while (iVar1 != 0) {
    if (*(ushort *)(iVar1 + 0x10) < *param_2) {
      iVar1 = *(int *)(iVar1 + 0xc);
    }
    else {
      local_1c = iVar1;
      iVar1 = *(int *)(iVar1 + 8);
    }
  }
  if ((local_1c == param_1) || (*param_2 < *(ushort *)(local_1c + 0x10))) {
    local_18[0] = *param_2;
    local_14 = 0;
    FUN_0001cd2e(&local_20,param_1,&local_1c,local_18);
    local_1c = local_20;
  }
  return local_1c + 0x14;
}


// ===== FUN_0001ced4 @ 0001ced4 =====

int FUN_0001ced4(undefined4 param_1,int param_2)

{
  int iVar1;
  int *piVar2;
  int iVar3;
  ushort local_a;
  
  local_a = (ushort)param_1;
  FUN_0001d784(1);
  if (param_2 != 0) {
    iVar1 = DAT_0001cf40 + 0x1cf96;
    iVar3 = *(int *)(DAT_0001cf40 + 0x1cf9a);
    while (iVar3 != 0) {
      if (*(ushort *)(iVar3 + 0x10) < local_a) {
        iVar3 = *(int *)(iVar3 + 0xc);
      }
      else {
        iVar1 = iVar3;
        iVar3 = *(int *)(iVar3 + 8);
      }
    }
    if ((iVar1 != DAT_0001cf44 + 0x1cfb6) && (local_a < *(ushort *)(iVar1 + 0x10))) {
      iVar1 = DAT_0001cf44 + 0x1cfb6;
    }
    if (iVar1 == DAT_0001cf48 + 0x1cfc8) {
      piVar2 = (int *)FUN_0001ce88(iVar1,&local_a,local_a,DAT_0001cf48 + 0x1cfc8,param_1);
      *piVar2 = param_2;
      param_2 = 1;
    }
    else {
      param_2 = 0;
    }
  }
  FUN_0001d794(1);
  return param_2;
}


// ===== FUN_0001cf4c @ 0001cf4c =====

int * FUN_0001cf4c(int *param_1,int param_2,int param_3,undefined4 param_4,int param_5,int param_6)

{
  int iVar1;
  
  if (param_3 == param_2) {
    iVar1 = FUN_0001cc16(param_3,param_4);
    *(int *)(param_3 + 8) = iVar1;
    *(int *)(param_3 + 4) = iVar1;
    *(int *)(param_3 + 0xc) = iVar1;
  }
  else if ((param_6 == 0) &&
          ((param_5 != 0 ||
           (iVar1 = FUN_0001caf8(param_4,param_3 + 0x10,param_3,0,param_4), iVar1 != 0)))) {
    iVar1 = FUN_0001cc16(param_2,param_4);
    *(int *)(param_3 + 8) = iVar1;
    if (param_3 == *(int *)(param_2 + 8)) {
      *(int *)(param_2 + 8) = iVar1;
    }
  }
  else {
    iVar1 = FUN_0001cc16(param_2,param_4);
    *(int *)(param_3 + 0xc) = iVar1;
    if (param_3 == *(int *)(param_2 + 0xc)) {
      *(int *)(param_2 + 0xc) = iVar1;
    }
  }
  *(int *)(iVar1 + 4) = param_3;
  FUN_00019016(iVar1,param_2 + 4);
  *(int *)(param_2 + 0x10) = *(int *)(param_2 + 0x10) + 1;
  *param_1 = iVar1;
  return param_1;
}


// ===== FUN_0001cfc0 @ 0001cfc0 =====

int * FUN_0001cfc0(int *param_1,int param_2,int param_3,int param_4)

{
  int iVar1;
  int iVar2;
  int iVar3;
  int local_20;
  int local_1c;
  
  iVar1 = 1;
  iVar3 = param_2;
  iVar2 = *(int *)(param_2 + 4);
  local_20 = param_3;
  local_1c = param_4;
  while (iVar2 != 0) {
    iVar1 = FUN_0001caf8(param_3,iVar2 + 0x10);
    iVar3 = iVar2;
    if (iVar1 == 0) {
      iVar2 = *(int *)(iVar2 + 0xc);
    }
    else {
      iVar2 = *(int *)(iVar2 + 8);
    }
  }
  iVar2 = iVar3;
  if (iVar1 != 0) {
    if (iVar3 == *(int *)(param_2 + 8)) {
      FUN_0001cf4c(&local_20,param_2,iVar3,param_3,iVar3,0);
      goto LAB_0001d03c;
    }
    iVar2 = FUN_0001cbe4(iVar3);
  }
  iVar1 = FUN_0001caf8(iVar2 + 0x10,param_3);
  if (iVar1 == 0) {
    *param_1 = iVar2;
    *(undefined1 *)(param_1 + 1) = 0;
    return param_1;
  }
  FUN_0001cf4c(&local_1c,param_2,iVar3,param_3,0,0);
  local_20 = local_1c;
LAB_0001d03c:
  *param_1 = local_20;
  *(undefined1 *)(param_1 + 1) = 1;
  return param_1;
}


// ===== FUN_0001d052 @ 0001d052 =====

int * FUN_0001d052(int *param_1,int param_2,int *param_3,undefined4 param_4)

{
  int iVar1;
  int iVar2;
  int iVar3;
  int iVar4;
  int iVar5;
  int local_44;
  int local_40 [2];
  int local_38 [2];
  int local_30 [2];
  int local_28 [2];
  
  iVar5 = *param_3;
  iVar2 = iVar5;
  if (iVar5 == *(int *)(param_2 + 8)) {
    if (*(int *)(param_2 + 0x10) == 0) {
      FUN_0001cfc0(local_40,param_2,param_4);
LAB_0001d1be:
      *param_1 = local_40[0];
      return param_1;
    }
    iVar1 = FUN_0001caf8(param_4,iVar5 + 0x10);
    if (iVar1 == 0) {
      iVar2 = FUN_0001caf8(iVar5 + 0x10,param_4);
      if (iVar2 == 0) {
        *param_1 = iVar5;
        return param_1;
      }
      local_44 = iVar5;
      FUN_0001cb4a(&local_44);
      iVar2 = local_44;
      if (local_44 == param_2) {
        iVar5 = local_44;
        iVar1 = *param_3;
        iVar4 = 0;
        iVar3 = *param_3;
        goto LAB_0001d1a2;
      }
      iVar5 = FUN_0001caf8(param_4,local_44 + 0x10);
      if (iVar5 == 0) {
        FUN_0001cfc0(local_38,param_2,param_4);
        local_40[0] = local_38[0];
        goto LAB_0001d1be;
      }
      iVar1 = *param_3;
      iVar4 = *(int *)(iVar1 + 0xc);
      iVar5 = param_2;
      iVar3 = iVar1;
      if (iVar4 == 0) goto LAB_0001d1a2;
    }
  }
  else {
    if (iVar5 == param_2) {
      iVar1 = *(int *)(iVar5 + 0xc);
      iVar2 = FUN_0001caf8(iVar1 + 0x10,param_4);
      if (iVar2 == 0) {
        FUN_0001cfc0(local_30,iVar5,param_4);
        local_40[0] = local_30[0];
        goto LAB_0001d1be;
      }
      iVar4 = 0;
      iVar3 = iVar5;
      goto LAB_0001d1a2;
    }
    iVar1 = FUN_0001cbe4(iVar5);
    iVar4 = FUN_0001caf8(param_4,iVar5 + 0x10);
    if ((iVar4 == 0) || (iVar3 = FUN_0001caf8(iVar1 + 0x10,param_4), iVar3 == 0)) {
      local_44 = iVar5;
      FUN_0001cb4a(&local_44);
      iVar2 = 0;
      if (((iVar4 != 0) || (iVar2 = FUN_0001caf8(*param_3 + 0x10,param_4), iVar2 == 0)) ||
         ((local_44 != param_2 && (iVar5 = FUN_0001caf8(param_4,local_44 + 0x10), iVar5 == 0)))) {
        if (iVar4 == iVar2) {
          local_40[0] = *param_3;
        }
        else {
          FUN_0001cfc0(local_28,param_2,param_4);
          local_40[0] = local_28[0];
        }
        goto LAB_0001d1be;
      }
      iVar1 = *param_3;
      iVar4 = *(int *)(iVar1 + 0xc);
      iVar5 = param_2;
      iVar3 = iVar1;
      if (iVar4 != 0) {
        iVar1 = local_44;
        iVar4 = local_44;
        iVar3 = 0;
      }
      goto LAB_0001d1a2;
    }
    if (*(int *)(iVar1 + 0xc) == 0) {
      iVar5 = param_2;
      iVar4 = 0;
      iVar3 = iVar1;
      goto LAB_0001d1a2;
    }
  }
  iVar5 = param_2;
  iVar1 = iVar2;
  iVar4 = iVar2;
  iVar3 = 0;
LAB_0001d1a2:
  FUN_0001cf4c(param_1,iVar5,iVar1,param_4,iVar4,iVar3);
  return param_1;
}


// ===== FUN_0001d1c8 @ 0001d1c8 =====

int FUN_0001d1c8(int param_1,undefined4 param_2)

{
  int iVar1;
  int iVar2;
  int iVar3;
  int local_70;
  int local_6c;
  undefined1 auStack_68 [24];
  undefined4 local_50;
  undefined1 auStack_4c [24];
  undefined1 auStack_34 [24];
  undefined4 local_1c;
  
  iVar1 = *(int *)(param_1 + 4);
  iVar3 = param_1;
  while (iVar2 = iVar1, iVar2 != 0) {
    iVar1 = FUN_0001caf8(iVar2 + 0x10,param_2);
    if (iVar1 == 0) {
      iVar1 = *(int *)(iVar2 + 8);
      iVar3 = iVar2;
    }
    else {
      iVar1 = *(int *)(iVar2 + 0xc);
    }
  }
  if ((iVar3 == param_1) || (iVar1 = FUN_0001caf8(param_2,iVar3 + 0x10), iVar1 != 0)) {
    FUN_0001c522(auStack_68);
    local_50 = 0;
    FUN_00016048(auStack_4c,param_2);
    FUN_00016048(auStack_34,auStack_68);
    local_1c = local_50;
    local_6c = iVar3;
    FUN_0001d052(&local_70,param_1,&local_6c,auStack_4c);
    FUN_00015f34(auStack_34);
    FUN_00015f34(auStack_4c);
    FUN_00015f34(auStack_68);
    iVar3 = local_70;
  }
  return iVar3 + 0x28;
}


// ===== FUN_0001d24c @ 0001d24c =====

byte * FUN_0001d24c(byte *param_1,int param_2)

{
  int iVar1;
  int iVar2;
  undefined1 *puVar3;
  uint uVar4;
  undefined1 auStack_7c [24];
  undefined1 auStack_64 [24];
  undefined1 auStack_4c [24];
  undefined1 auStack_34 [16];
  undefined4 local_24;
  undefined4 local_20;
  int local_1c;
  
  FUN_0001d784(1);
  iVar1 = DAT_0001d2f4;
  if (param_1 != (byte *)0x0) {
    uVar4 = 1 - *param_1;
    if (1 < *param_1) {
      uVar4 = 0;
    }
    if (param_2 == 0) {
      uVar4 = uVar4 | 1;
    }
    if (uVar4 == 0) {
      FUN_0001c6d8(auStack_64,param_1);
      FUN_0001d8a0(auStack_7c,auStack_64);
      FUN_00015f34(auStack_64);
      iVar2 = FUN_0001cb0e(iVar1 + 0x1d342,auStack_7c);
      if (iVar2 == iVar1 + 0x1d342) {
        puVar3 = (undefined1 *)FUN_0001d1c8(iVar2,auStack_7c);
        FUN_0001c6d8(auStack_4c,param_1);
        FUN_00016048(auStack_34,auStack_4c);
        local_1c = param_2;
        if (puVar3 != auStack_34) {
          FUN_00016390(puVar3,local_20,local_24);
        }
        param_1 = (byte *)0x1;
        *(int *)(puVar3 + 0x18) = local_1c;
        FUN_00015f34(auStack_34);
        FUN_00015f34(auStack_4c);
      }
      else {
        param_1 = (byte *)0x0;
      }
      FUN_00015f34(auStack_7c);
    }
    else {
      param_1 = (byte *)0x0;
    }
  }
  FUN_0001d794(1);
  return param_1;
}


// ===== FUN_0001d2f8 @ 0001d2f8 =====

undefined4 FUN_0001d2f8(undefined4 param_1,undefined4 param_2,uint param_3)

{
  char cVar1;
  bool bVar2;
  char *pcVar3;
  char *pcVar4;
  undefined4 *puVar5;
  uint uVar6;
  int iVar7;
  undefined4 uVar8;
  char *pcVar9;
  int iVar10;
  undefined2 local_8a [3];
  undefined1 auStack_84 [4];
  undefined1 local_80 [4];
  undefined1 auStack_7c [16];
  char *local_6c;
  char *local_68;
  undefined1 auStack_64 [24];
  undefined1 auStack_4c [24];
  undefined1 auStack_34 [16];
  int local_24;
  int local_20;
  code *local_1c;
  
  local_8a[0] = (undefined2)param_3;
  iVar7 = DAT_0001d4b0 + 0x1d3b0;
  iVar10 = *(int *)(DAT_0001d4b0 + 0x1d3b4);
  while (iVar10 != 0) {
    if (*(ushort *)(iVar10 + 0x10) < param_3) {
      iVar10 = *(int *)(iVar10 + 0xc);
    }
    else {
      iVar7 = iVar10;
      iVar10 = *(int *)(iVar10 + 8);
    }
  }
  if ((iVar7 != DAT_0001d4b4 + 0x1d3d6) && (param_3 < *(ushort *)(iVar7 + 0x10))) {
    iVar7 = DAT_0001d4b4 + 0x1d3d6;
  }
  if (iVar7 == DAT_0001d4b8 + 0x1d3e8) {
    if (param_3 != 0x1000) {
      return 0;
    }
    FUN_0001c522(auStack_7c);
    uVar6 = FUN_00014eec();
    if (uVar6 < 3) {
      iVar7 = FUN_000167fc(param_1,auStack_7c);
      if (iVar7 == 0) {
        iVar7 = DAT_0001d4c0 + 0x1d388;
LAB_0001d3a6:
        FUN_0001858c(iVar7);
        goto LAB_0001d3aa;
      }
    }
    else {
      iVar7 = FUN_000167fc(param_1,auStack_7c);
      if (iVar7 == 0) {
        do {
          FUN_0001c522(auStack_34);
          iVar7 = FUN_0001685c(param_1,auStack_34);
          if (iVar7 == 0) {
            iVar7 = DAT_0001d4c4 + 0x1d3a8;
            goto LAB_0001d3a6;
          }
          for (uVar6 = 0; uVar6 < (uint)(local_24 - local_20); uVar6 = uVar6 + 1) {
            cVar1 = *(char *)(local_20 + uVar6);
            if (cVar1 == '(') {
              bVar2 = false;
              goto LAB_0001d404;
            }
            iVar7 = FUN_0001c706(auStack_7c);
            if (iVar7 == 1) {
              uVar8 = FUN_00016294(auStack_7c,1);
              FUN_00016f50(auStack_7c,uVar8);
            }
            local_6c[1] = '\0';
            *local_6c = cVar1;
            local_6c = local_6c + 1;
            if (0x40 < (uint)((int)local_6c - (int)local_68)) {
              iVar7 = DAT_0001d4c8 + 0x1d3ee;
              goto LAB_0001d4a2;
            }
          }
          bVar2 = true;
LAB_0001d404:
          FUN_00015f34(auStack_34);
        } while (bVar2);
      }
    }
    pcVar4 = local_68;
    pcVar3 = local_6c;
    if (local_6c != local_68) {
      local_80[0] = 0x28;
      pcVar9 = (char *)FUN_0001cb76(local_68,local_6c,local_80,auStack_84);
      if ((pcVar9 != pcVar3) && ((int)pcVar9 - (int)pcVar4 != -1)) {
        FUN_0001c3fc(auStack_7c,(int)pcVar9 - (int)pcVar4,0xffffffff);
      }
    }
    iVar7 = DAT_0001d4cc;
    FUN_00016048(auStack_4c,auStack_7c);
    FUN_0001d8a0(auStack_64,auStack_4c);
    iVar7 = iVar7 + 0x1d50a;
    FUN_00015f34(auStack_4c);
    iVar10 = FUN_0001cb0e(iVar7,auStack_64);
    if (iVar10 == iVar7) {
      iVar7 = DAT_0001d4d0 + 0x1d4a4;
LAB_0001d4a2:
      FUN_0001858c(iVar7,local_68);
LAB_0001d3aa:
                    /* WARNING: Subroutine does not return */
      exit(1);
    }
    iVar7 = FUN_0001d1c8(iVar7,auStack_64);
    FUN_00016048(auStack_34,iVar7);
    local_1c = *(code **)(iVar7 + 0x18);
    (*local_1c)(param_1,param_2,local_8a[0],local_20);
    FUN_00015f34(auStack_34);
    FUN_00015f34(auStack_64);
    FUN_00015f34(auStack_7c);
  }
  else {
    puVar5 = (undefined4 *)FUN_0001ce88(DAT_0001d4b8 + 0x1d3e8,local_8a);
    (*(code *)*puVar5)(param_1,param_2,local_8a[0],DAT_0001d4bc + 0x1d358);
  }
  return 1;
}


// ===== _INIT_4 @ 0001d4d4 =====

void _INIT_4(void)

{
  int iVar1;
  int iVar2;
  int iVar3;
  int iVar4;
  undefined4 uVar5;
  undefined4 *puVar6;
  undefined4 local_50;
  undefined4 uStack_4c;
  undefined4 uStack_48;
  undefined4 uStack_44;
  undefined4 local_40;
  undefined4 uStack_3c;
  undefined4 uStack_38;
  undefined4 uStack_34;
  undefined4 local_30;
  undefined4 uStack_2c;
  undefined4 uStack_28;
  undefined4 uStack_24;
  
  iVar3 = DAT_0001d5a4;
  iVar2 = DAT_0001d5a0;
  iVar1 = DAT_0001d59c;
  iVar4 = DAT_0001d59c + 0x1d4e2;
  FUN_0001c522(iVar4);
  uVar5 = *(undefined4 *)(iVar3 + 0x1d4ee);
  __aeabi_atexit(iVar4,iVar2 + 0x1d4ec,uVar5);
  FUN_0001c522(iVar1 + 0x1d4fa);
  __aeabi_atexit(iVar1 + 0x1d4fa,iVar2 + 0x1d4ec,uVar5);
  memset(&local_50,0,0x10);
  puVar6 = (undefined4 *)(iVar1 + 0x1d58a);
  *puVar6 = local_50;
  *(undefined4 *)(iVar1 + 0x1d58e) = uStack_4c;
  *(undefined4 *)(iVar1 + 0x1d592) = uStack_48;
  *(undefined4 *)(iVar1 + 0x1d596) = uStack_44;
  iVar2 = DAT_0001d5a8;
  local_40 = local_50;
  uStack_3c = uStack_4c;
  uStack_38 = uStack_48;
  uStack_34 = uStack_44;
  *(undefined4 **)(iVar1 + 0x1d592) = puVar6;
  *(undefined4 **)(iVar1 + 0x1d596) = puVar6;
  *(undefined1 *)(iVar1 + 0x1d58a) = 0;
  *(undefined4 *)(iVar1 + 0x1d58e) = 0;
  *(undefined4 *)(iVar1 + 0x1d59a) = 0;
  __aeabi_atexit(puVar6,iVar2 + 0x1d552,uVar5);
  memset(&local_30,0,0x10);
  puVar6 = (undefined4 *)((int)&DAT_0001d5a0 + iVar1 + 2);
  *puVar6 = local_30;
  *(undefined4 *)((int)&DAT_0001d5a4 + iVar1 + 2) = uStack_2c;
  *(undefined4 *)((int)&DAT_0001d5a8 + iVar1 + 2) = uStack_28;
  *(undefined4 *)((int)&DAT_0001d5ac + iVar1 + 2) = uStack_24;
  iVar2 = DAT_0001d5ac;
  local_40 = local_30;
  uStack_3c = uStack_2c;
  uStack_38 = uStack_28;
  uStack_34 = uStack_24;
  *(undefined1 *)((int)&DAT_0001d5a0 + iVar1 + 2) = 0;
  *(undefined4 *)((int)&DAT_0001d5a4 + iVar1 + 2) = 0;
  *(undefined4 **)((int)&DAT_0001d5a8 + iVar1 + 2) = puVar6;
  *(undefined4 **)((int)&DAT_0001d5ac + iVar1 + 2) = puVar6;
  *(undefined4 *)(FUN_0001d5b0 + iVar1 + 2) = 0;
  __aeabi_atexit(puVar6,iVar2 + 0x1d588,uVar5);
  *(int *)(iVar1 + 0x1d512) = DAT_0001c384 + 0x1c2d2;
  *(int *)(iVar1 + 0x1d516) = DAT_0001c388 + 0x1c2d8;
  *(int *)(iVar1 + 0x1d51a) = DAT_0001c38c + 0x1c2de;
  *(int *)(iVar1 + 0x1d51e) = DAT_0001c390 + 0x1c2e4;
  *(int *)(iVar1 + 0x1d522) = DAT_0001c394 + 0x1c2ea;
  *(int *)(iVar1 + 0x1d526) = DAT_0001c398 + 0x1c2f0;
  *(int *)(iVar1 + 0x1d52a) = DAT_0001c39c + 0x1c2f6;
  *(int *)(iVar1 + 0x1d52e) = DAT_0001c3a0 + 0x1c2fc;
  *(int *)(iVar1 + 0x1d532) = DAT_0001c3a4 + 0x1c302;
  *(int *)(iVar1 + 0x1d536) = DAT_0001c3a8 + 0x1c308;
  *(int *)(iVar1 + 0x1d53a) = DAT_0001c3ac + 0x1c30e;
  *(int *)(iVar1 + 0x1d53e) = DAT_0001c3b0 + 0x1c314;
  *(int *)(iVar1 + 0x1d542) = DAT_0001c3b4 + 0x1c31a;
  *(int *)(iVar1 + 0x1d546) = DAT_0001c3b8 + 0x1c320;
  *(int *)(iVar1 + 0x1d54a) = DAT_0001c3bc + 0x1c326;
  *(int *)(iVar1 + 0x1d54e) = DAT_0001c3c0 + 0x1c32c;
  *(int *)(iVar1 + 0x1d552) = DAT_0001c3c4 + 0x1c332;
  *(int *)(iVar1 + 0x1d556) = DAT_0001c3c8 + 0x1c338;
  *(int *)(iVar1 + 0x1d55a) = DAT_0001c3cc + 0x1c33e;
  *(int *)(iVar1 + 0x1d55e) = DAT_0001c3d0 + 0x1c344;
  *(int *)(iVar1 + 0x1d562) = DAT_0001c3d4 + 0x1c34a;
  *(int *)(iVar1 + 0x1d566) = DAT_0001c3d8 + 0x1c350;
  *(int *)(iVar1 + 0x1d56a) = DAT_0001c3dc + 0x1c356;
  *(int *)(iVar1 + 0x1d56e) = DAT_0001c3e0 + 0x1c35c;
  *(int *)(iVar1 + 0x1d572) = DAT_0001c3e4 + 0x1c362;
  *(int *)(iVar1 + 0x1d576) = DAT_0001c3e8 + 0x1c368;
  *(int *)(iVar1 + 0x1d57a) = DAT_0001c3ec + 0x1c36e;
  *(int *)(iVar1 + 0x1d57e) = DAT_0001c3f0 + 0x1c374;
  *(int *)(iVar1 + 0x1d582) = DAT_0001c3f4 + 0x1c37a;
  *(int *)(iVar1 + 0x1d586) = DAT_0001c3f8 + 0x1c380;
  return;
}


// ===== FUN_0001d5b0 @ 0001d5b0 =====

undefined1 * FUN_0001d5b0(uint *param_1,undefined1 *param_2,int param_3)

{
  bool bVar1;
  undefined1 *puVar2;
  int iVar3;
  int *piVar4;
  int iVar5;
  int iVar6;
  byte bVar7;
  uint uVar8;
  int iVar9;
  uint uVar10;
  int iVar11;
  int iVar12;
  uint uVar13;
  uint uVar14;
  byte abStack_68 [64];
  undefined1 auStack_28 [4];
  
  if (param_2 != (undefined1 *)0x0) {
    iVar9 = 0;
    uVar10 = 0;
    iVar11 = 0;
    puVar2 = param_2;
    while (uVar13 = (uint)(byte)param_2[iVar11], uVar13 != 0) {
      if (uVar13 == 0x20) {
        iVar11 = iVar11 + 1;
      }
      else {
        uVar14 = (uint)(byte)param_2[iVar11 + 1];
        if (uVar14 == 0) {
          return (undefined1 *)0x0;
        }
        puVar2 = (undefined1 *)(uint)(uVar13 == 0x3f);
        if (uVar14 == 0x3f) {
          puVar2 = (undefined1 *)0x1;
        }
        if (puVar2 == (undefined1 *)0x0) {
LAB_0001d60c:
          uVar8 = uVar13 - 0x61 & 0xff;
          if (uVar8 < 6) {
            uVar13 = uVar13 - 0x20;
          }
          if (uVar8 < 6) {
            uVar13 = uVar13 & 0xff;
          }
          if ((uVar14 - 0x61 & 0xff) < 6) {
            uVar14 = uVar14 - 0x20 & 0xff;
          }
          uVar8 = uVar13 - 0x30 & 0xff;
          if (5 < (uVar13 - 0x41 & 0xff) && 9 < uVar8) {
            return (undefined1 *)0x0;
          }
          bVar7 = (byte)(uVar14 - 0x30);
          bVar1 = 9 < (uVar14 - 0x30 & 0xff);
          if (5 < (uVar14 - 0x41 & 0xff) && bVar1) {
            return (undefined1 *)0x0;
          }
          if (9 < uVar8) {
            uVar8 = uVar13 - 0x37 & 0xff;
          }
          if (bVar1) {
            bVar7 = (char)uVar14 - 0x37;
          }
          if (iVar9 == 0x20) goto LAB_0001d744;
          iVar3 = iVar9 * 2;
          puVar2 = auStack_28 + iVar3;
          abStack_68[iVar3] = (byte)uVar10;
          abStack_68[iVar3 + 1] = bVar7 | (byte)(uVar8 << 4);
          iVar9 = iVar9 + 1;
        }
        else {
          if (uVar13 != uVar14) goto LAB_0001d744;
          if ((undefined1 *)(uint)(uVar13 == 0x3f) == (undefined1 *)0x0) goto LAB_0001d60c;
        }
        uVar10 = uVar10 + 1 & 0xff;
        iVar11 = iVar11 + 2;
      }
    }
    if (iVar9 == 0) {
      param_2 = (undefined1 *)0x0;
    }
    else {
      iVar3 = FUN_00019e04(puVar2);
      piVar4 = (int *)FUN_00019e10();
      iVar12 = *piVar4;
      for (iVar11 = 0; iVar11 != piVar4[1] - iVar12 >> 3; iVar11 = iVar11 + 1) {
        uVar13 = *(int *)(iVar12 + iVar11 * 8) + iVar3;
        uVar14 = (*(int *)(iVar12 + iVar11 * 8 + 4) - uVar10) + uVar13;
        for (; uVar13 < uVar14; uVar13 = uVar13 + 1) {
          iVar6 = 0;
          iVar5 = 0;
          do {
            if (*(byte *)(uVar13 + abStack_68[iVar6]) != abStack_68[iVar6 + 1]) goto LAB_0001d72e;
            iVar5 = iVar5 + 1;
            iVar6 = iVar6 + 2;
          } while (iVar5 < iVar9);
          if (param_3 == 0) {
            *param_1 = uVar13;
            return (undefined1 *)0x1;
          }
          param_3 = param_3 + -1;
LAB_0001d72e:
        }
      }
LAB_0001d744:
      param_2 = (undefined1 *)0x0;
    }
  }
  return param_2;
}


// ===== FUN_0001d74c @ 0001d74c =====

void FUN_0001d74c(undefined4 param_1,pthread_mutexattr_t param_2,undefined4 param_3)

{
  int iVar1;
  int iVar2;
  undefined4 *puVar3;
  pthread_mutexattr_t pStack_14;
  undefined4 uStack_10;
  
  iVar1 = DAT_0001d780;
  iVar2 = 0;
  puVar3 = (undefined4 *)(DAT_0001d780 + 0x1d756);
  *puVar3 = 0;
  *(undefined4 *)(iVar1 + 0x1d75a) = 0;
  pStack_14 = param_2;
  uStack_10 = param_3;
  do {
    pthread_mutexattr_init(&pStack_14);
    pthread_mutexattr_settype(&pStack_14,1);
    pthread_mutex_init((pthread_mutex_t *)(puVar3 + iVar2),&pStack_14);
    iVar2 = iVar2 + 1;
    pthread_mutexattr_destroy(&pStack_14);
  } while (iVar2 != 2);
  return;
}


// ===== FUN_0001d784 @ 0001d784 =====

void FUN_0001d784(int param_1)

{
                    /* WARNING: Could not recover jumptable at 0x00022cb4. Too many branches */
                    /* WARNING: Treating indirect jump as call */
  (*(code *)(DAT_00022cb8 + 0x22cbc))(DAT_0001d790 + 0x1d78a + param_1 * 4);
  return;
}


// ===== FUN_0001d794 @ 0001d794 =====

void FUN_0001d794(int param_1)

{
                    /* WARNING: Could not recover jumptable at 0x00022cc4. Too many branches */
                    /* WARNING: Treating indirect jump as call */
  (*(code *)(DAT_00022cc8 + 0x22ccc))(DAT_0001d7a0 + 0x1d79a + param_1 * 4);
  return;
}


// ===== FUN_0001d7a4 @ 0001d7a4 =====

undefined4 FUN_0001d7a4(void)

{
  return 0xfffffffe;
}


// ===== FUN_0001d7aa @ 0001d7aa =====

void FUN_0001d7aa(int param_1,int param_2,undefined4 param_3)

{
  if (param_2 == param_1) {
    return;
  }
                    /* WARNING: Could not recover jumptable at 0x00022cd4. Too many branches */
                    /* WARNING: Treating indirect jump as call */
  (*(code *)(DAT_00022cd8 + 0x22cdc))(param_3,param_1);
  return;
}


// ===== FUN_0001d7c4 @ 0001d7c4 =====

void FUN_0001d7c4(uint param_1,uint *param_2)

{
  uint local_c;
  
  if (param_1 != 0) {
    local_c = param_1;
    if (param_1 < 0x81) {
      std::__node_alloc::_M_allocate(&local_c);
    }
    else {
      operator_new(param_1);
    }
    *param_2 = local_c;
  }
  return;
}


// ===== FUN_0001d81c @ 0001d81c =====

void FUN_0001d81c(ushort *param_1,int param_2)

{
  byte bVar1;
  int iVar2;
  ushort *puVar3;
  
  puVar3 = param_1;
  for (iVar2 = 0; bVar1 = *(byte *)(param_2 + iVar2), bVar1 != 0; iVar2 = iVar2 + 1) {
    *puVar3 = (ushort)bVar1;
    puVar3 = puVar3 + 1;
  }
  param_1[iVar2] = (ushort)bVar1;
  return;
}


// ===== FUN_0001d836 @ 0001d836 =====

size_t FUN_0001d836(int param_1)

{
  byte *pbVar1;
  size_t sVar2;
  uint uVar3;
  size_t sVar4;
  char *__s;
  
  __s = *(char **)(param_1 + 0x14);
  sVar2 = strlen(__s);
  if (sVar2 != 0) {
    sVar4 = 0;
    uVar3 = 0;
    do {
      pbVar1 = (byte *)(__s + sVar4);
      sVar4 = sVar4 + 1;
      uVar3 = (uVar3 + *pbVar1) * 0x401;
      uVar3 = uVar3 ^ uVar3 >> 6;
    } while (sVar4 != sVar2);
    sVar2 = (uVar3 * 9 ^ uVar3 * 9 >> 0xb) * 0x8001;
  }
  return sVar2;
}


// ===== FUN_0001d868 @ 0001d868 =====

int FUN_0001d868(int param_1,int param_2,uint param_3,uint param_4)

{
  int iVar1;
  uint uVar2;
  
  *(int *)(param_1 + 0x10) = param_1;
  *(int *)(param_1 + 0x14) = param_1;
  iVar1 = *(int *)(param_2 + 0x14);
  uVar2 = *(int *)(param_2 + 0x10) - iVar1;
  if (uVar2 < param_3) {
    iVar1 = std::__stl_throw_out_of_range((char *)(DAT_0001d89c + 0x1d880));
  }
  uVar2 = uVar2 - param_3;
  if (uVar2 < param_4) {
    param_4 = uVar2;
  }
  FUN_00016020(param_1,iVar1 + param_3,iVar1 + param_3 + param_4);
  return param_1;
}


// ===== FUN_0001d8a0 @ 0001d8a0 =====

int FUN_0001d8a0(int param_1,int param_2,undefined4 param_3,undefined4 param_4)

{
  int iVar1;
  int iVar2;
  
  for (iVar2 = 0; iVar1 = *(int *)(param_2 + 0x14), iVar2 < *(int *)(param_2 + 0x10) - iVar1;
      iVar2 = iVar2 + 1) {
    *(char *)(iVar1 + iVar2) =
         (char)*(undefined2 *)
                (**(int **)(DAT_0001d8dc + 0x1d8b2) + (*(byte *)(iVar1 + iVar2) + 1) * 2);
  }
  *(int *)(param_1 + 0x10) = param_1;
  *(int *)(param_1 + 0x14) = param_1;
  FUN_00016020(param_1,*(undefined4 *)(param_2 + 0x14),*(undefined4 *)(param_2 + 0x10),param_2,
               param_4);
  return param_1;
}


// ===== FUN_0001d908 @ 0001d908 =====

char * FUN_0001d908(char *param_1,char *param_2,char *param_3,char *param_4)

{
  char cVar1;
  char *pcVar2;
  char *pcVar3;
  char *pcVar4;
  char *pcVar5;
  
  if (param_3 != param_4 && param_1 != param_2) {
    if (param_4 != param_3 + 1) {
      do {
        do {
          pcVar2 = param_1;
          if (pcVar2 == param_2) {
            return param_2;
          }
          param_1 = pcVar2 + 1;
        } while (*pcVar2 != *param_3);
        pcVar3 = pcVar2;
        pcVar4 = param_3;
        if (param_2 == param_1) {
          return param_2;
        }
        while( true ) {
          if (pcVar3[1] != pcVar4[1]) break;
          if (param_4 == pcVar4 + 2) {
            return pcVar2;
          }
          pcVar5 = pcVar3 + 2;
          pcVar3 = pcVar3 + 1;
          pcVar4 = pcVar4 + 1;
          if (pcVar5 == param_2) {
            return param_2;
          }
        }
      } while( true );
    }
    while (pcVar2 = param_1, param_1 != param_2) {
      cVar1 = *param_1;
      param_1 = param_1 + 1;
      if (cVar1 == *param_3) {
        return pcVar2;
      }
    }
  }
  return param_1;
}


// ===== FUN_0001d98e @ 0001d98e =====

uint FUN_0001d98e(int param_1,int param_2,uint param_3,int param_4)

{
  int iVar1;
  uint uVar2;
  int iVar3;
  int iVar4;
  int iStack_14;
  
  iVar4 = *(int *)(param_1 + 0x10);
  iVar3 = *(int *)(param_1 + 0x14);
  uVar2 = iVar4 - iVar3;
  if ((param_3 < uVar2) && (param_4 + param_3 <= uVar2)) {
    iStack_14 = param_4;
    iVar1 = FUN_0001d908(iVar3 + param_3,iVar4,param_2,param_2 + param_4,&iStack_14,param_2,param_3)
    ;
    if (iVar1 == iVar4) {
      param_3 = 0xffffffff;
    }
    else {
      param_3 = iVar1 - iVar3;
    }
  }
  else if (param_4 != 0 || uVar2 < param_3) {
    param_3 = 0xffffffff;
  }
  return param_3;
}


// ===== FUN_0001d9e2 @ 0001d9e2 =====

void FUN_0001d9e2(undefined4 param_1,undefined4 param_2,int param_3)

{
  if (param_3 == 0) {
    return;
  }
                    /* WARNING: Could not recover jumptable at 0x00022ce4. Too many branches */
                    /* WARNING: Treating indirect jump as call */
  (*(__cxa_begin_cleanup + DAT_00022ce8))();
  return;
}


// ===== FUN_0001d9ea @ 0001d9ea =====

undefined1 * FUN_0001d9ea(undefined1 *param_1,int param_2,undefined1 *param_3)

{
  int iVar1;
  undefined1 *puVar2;
  
  param_2 = param_2 - (int)param_1;
  puVar2 = param_3;
  for (iVar1 = param_2; 0 < iVar1; iVar1 = iVar1 + -1) {
    *puVar2 = *param_1;
    param_1 = param_1 + 1;
    puVar2 = puVar2 + 1;
  }
  if (-1 < param_2) {
    param_3 = param_3 + param_2;
  }
  return param_3;
}


// ===== FUN_0001da0c @ 0001da0c =====

int FUN_0001da0c(int param_1,int param_2,undefined4 param_3,undefined4 param_4)

{
  char cVar1;
  char cVar2;
  int iVar3;
  
  *(int *)(param_1 + 0x10) = param_1;
  *(int *)(param_1 + 0x14) = param_1;
  FUN_00015fd8(param_1,0x10,param_3,param_4,param_4);
  **(undefined1 **)(param_1 + 0x10) = 0;
  cVar1 = '\0';
  for (iVar3 = 0; iVar3 < *(int *)(param_2 + 0x10) - *(int *)(param_2 + 0x14); iVar3 = iVar3 + 1) {
    cVar2 = *(char *)(*(int *)(param_2 + 0x14) + iVar3);
    if (cVar2 == '\\') {
      cVar2 = '/';
    }
    if (cVar2 == '/' && cVar1 == '/') {
      cVar2 = '/';
    }
    else {
      FUN_00016f9c(param_1,cVar2);
    }
    cVar1 = cVar2;
  }
  return param_1;
}


// ===== FUN_0001da62 @ 0001da62 =====

int FUN_0001da62(int param_1,short *param_2,undefined4 param_3,undefined4 param_4)

{
  *(int *)(param_1 + 0x10) = param_1;
  *(int *)(param_1 + 0x14) = param_1;
  FUN_00015fd8(param_1,0x10,param_3,param_4,param_4);
  **(undefined1 **)(param_1 + 0x10) = 0;
  while( true ) {
    if (*param_2 == 0) break;
    FUN_00016f9c(param_1,(char)*param_2);
    param_2 = param_2 + 1;
  }
  return param_1;
}


// ===== FUN_0001da8e @ 0001da8e =====

int FUN_0001da8e(int param_1,int param_2,int param_3)

{
  int iVar1;
  int iVar2;
  bool bVar3;
  undefined1 auStack_64 [4];
  undefined1 auStack_60 [16];
  undefined1 *local_50;
  undefined1 *local_4c;
  undefined1 auStack_48 [16];
  undefined4 local_38;
  undefined4 local_34;
  undefined1 auStack_30 [16];
  undefined4 local_20;
  undefined4 local_1c;
  
  if (*(int *)(param_2 + 0x10) != *(int *)(param_2 + 0x14)) {
    local_50 = auStack_60;
    local_4c = auStack_60;
    FUN_00016020(auStack_60);
    FUN_0001da0c(auStack_48,auStack_60);
    FUN_00016390(param_2,local_34,local_38);
    FUN_00015f34(auStack_48);
    FUN_00015f34(auStack_60);
    iVar1 = *(int *)(param_2 + 0x14);
    if (*(int *)(param_2 + 0x10) != iVar1) {
      iVar2 = (*(int *)(param_2 + 0x10) - iVar1) + -1;
      bVar3 = *(char *)(iVar1 + iVar2) == '/';
      if (param_3 == 1) {
        if (!bVar3) {
          FUN_00016f9c(param_2,0x2f);
        }
      }
      else if ((param_3 == 2) && (bVar3)) {
        FUN_0001d868(auStack_30,param_2,0,iVar2,auStack_64);
        FUN_00016390(param_2,local_1c,local_20);
        FUN_00015f34(auStack_30);
      }
    }
  }
  *(int *)(param_1 + 0x10) = param_1;
  *(int *)(param_1 + 0x14) = param_1;
  FUN_00016020(param_1,*(undefined4 *)(param_2 + 0x14),*(undefined4 *)(param_2 + 0x10));
  return param_1;
}


// ===== FUN_0001db2c @ 0001db2c =====

void FUN_0001db2c(int *param_1,undefined1 *param_2,undefined1 *param_3,undefined1 *param_4,
                 char param_5)

{
  uint uVar1;
  undefined1 *puVar2;
  undefined1 *puVar3;
  uint uVar4;
  int iVar5;
  undefined1 *puVar6;
  int *piVar7;
  undefined1 *local_2c;
  undefined1 *puStack_28;
  
  if (param_3 == param_4) {
    return;
  }
  uVar4 = (int)param_4 - (int)param_3;
  piVar7 = param_1;
  local_2c = param_2;
  puStack_28 = param_3;
  uVar1 = FUN_0001c706();
  if (uVar1 <= uVar4) {
    local_2c = (undefined1 *)FUN_00016294(param_1,uVar4);
    iVar5 = FUN_0001d7c4(local_2c,&local_2c);
    puVar2 = (undefined1 *)FUN_0001d9ea(param_1[5],param_2,iVar5);
    puVar3 = puVar2;
    for (uVar1 = uVar4; 0 < (int)uVar1; uVar1 = uVar1 - 1) {
      *puVar3 = *param_3;
      puVar3 = puVar3 + 1;
      param_3 = param_3 + 1;
    }
    if (-1 < (int)uVar4) {
      puVar2 = puVar2 + uVar4;
    }
    puVar3 = (undefined1 *)FUN_0001d9ea(param_2,param_1[4],puVar2,uVar1,piVar7);
    *puVar3 = 0;
    FUN_00015f34(param_1);
    param_1[4] = (int)puVar3;
    param_1[5] = iVar5;
    *param_1 = (int)(local_2c + iVar5);
    return;
  }
  puVar3 = (undefined1 *)param_1[4];
  uVar1 = (int)puVar3 - (int)param_2;
  if (uVar1 < uVar4) {
    puVar6 = param_3 + uVar1 + 1;
    puVar2 = puVar6;
    for (iVar5 = (int)param_4 - (int)puVar6; 0 < iVar5; iVar5 = iVar5 + -1) {
      puVar3 = puVar3 + 1;
      *puVar3 = *puVar2;
      puVar2 = puVar2 + 1;
    }
    param_1[4] = param_1[4] + (uVar4 - uVar1);
    FUN_0001d9ea(param_2);
    param_1[4] = param_1[4] + uVar1;
    param_4 = puVar6;
    if (param_5 != '\0') {
LAB_0001dbf2:
      FUN_0001d9e2(param_2,param_3);
      return;
    }
  }
  else {
    FUN_0001d9ea(puVar3 + (1 - uVar4),puVar3 + 1,puVar3 + 1,puVar3,piVar7);
    param_1[4] = param_1[4] + uVar4;
    FUN_0001d9e2(param_2 + uVar4,param_2,(uVar1 + 1) - uVar4);
    if ((param_5 != '\0') && (param_2 <= param_4)) {
      if (param_3 < param_2) goto LAB_0001dbf2;
      param_3 = param_3 + uVar4;
      param_4 = param_4 + uVar4;
    }
  }
  FUN_0001d7aa(param_3,param_4,param_2);
  return;
}


// ===== FUN_0001dc56 @ 0001dc56 =====

int FUN_0001dc56(int param_1,uint param_2,uint param_3,uint param_4,uint param_5,char param_6)

{
  int iVar1;
  int iVar2;
  
  iVar1 = param_3 - param_2;
  iVar2 = param_5 - param_4;
  if (iVar1 < iVar2) {
    if ((param_6 == '\0') || (param_5 <= param_2 || param_3 <= param_4)) {
      FUN_0001d7aa(param_4,param_4 + iVar1,param_2);
    }
    else {
      if (param_4 < param_2) {
        iVar2 = *(int *)(param_1 + 0x14);
        FUN_0001db2c(param_1,param_3,param_4 + iVar1,param_5,1);
        FUN_0001d9e2(*(int *)(param_1 + 0x14) + (param_2 - iVar2),
                     *(int *)(param_1 + 0x14) + (param_4 - iVar2),iVar1);
        return param_1;
      }
      FUN_0001d9e2(param_2,param_4,iVar1,0,param_1,param_2);
      param_6 = '\x01';
    }
    FUN_0001db2c(param_1,param_3,param_4 + iVar1,param_5,param_6);
  }
  else {
    if ((param_6 == '\0') || (param_5 < param_2 || param_3 <= param_4)) {
      FUN_0001d7aa(param_4,param_5,param_2);
    }
    else {
      FUN_0001d9e2(param_2,param_4,iVar2,0,param_1,param_2);
    }
    param_2 = param_2 + iVar2;
    if (param_2 != param_3) {
      FUN_0001d9e2(param_2,param_3,(*(int *)(param_1 + 0x10) - param_3) + 1);
      *(uint *)(param_1 + 0x10) = *(int *)(param_1 + 0x10) + (param_2 - param_3);
    }
  }
  return param_1;
}


// ===== FUN_0001dd38 @ 0001dd38 =====

void FUN_0001dd38(int param_1,uint param_2,uint param_3,int param_4)

{
  int iVar1;
  uint extraout_r1;
  uint uVar2;
  int iVar3;
  int iVar4;
  uint uVar5;
  int iVar6;
  uint uVar7;
  uint uVar8;
  
  iVar4 = *(int *)(param_1 + 0x14);
  uVar5 = *(int *)(param_1 + 0x10) - iVar4;
  uVar2 = param_2;
  uVar8 = param_3;
  if (uVar5 < param_2) {
    std::__stl_throw_out_of_range((char *)(DAT_0001dda8 + 0x1dd56));
    uVar2 = extraout_r1;
  }
  uVar7 = uVar5 - uVar2;
  if (param_3 < uVar5 - uVar2) {
    uVar7 = param_3;
  }
  iVar1 = FUN_0001d7a4();
  iVar6 = *(int *)(param_4 + 0x10);
  iVar3 = *(int *)(param_4 + 0x14);
  if ((uVar7 - uVar5) + iVar1 < (uint)(iVar6 - iVar3)) {
    std::__stl_throw_length_error((char *)(DAT_0001ddac + 0x1dd80));
  }
  FUN_0001dc56(param_1,iVar4 + param_2,iVar4 + param_2 + uVar7,iVar3,iVar6,param_4 == param_1,uVar8)
  ;
  return;
}


// ===== FUN_0001ddb0 @ 0001ddb0 =====

int FUN_0001ddb0(int param_1,int param_2,int param_3,int param_4)

{
  int iVar1;
  int iVar2;
  int iVar3;
  
  iVar1 = 0;
  iVar3 = param_4;
  while( true ) {
    iVar2 = *(int *)(param_3 + 0x10) - *(int *)(param_3 + 0x14);
    iVar1 = FUN_0001d98e(param_2,*(int *)(param_3 + 0x14),iVar1,iVar2,iVar3);
    if (iVar1 == -1) break;
    FUN_0001dd38(param_2,iVar1,iVar2,param_4);
    iVar1 = (*(int *)(param_4 + 0x10) - *(int *)(param_4 + 0x14)) + iVar1;
  }
  *(int *)(param_1 + 0x10) = param_1;
  *(int *)(param_1 + 0x14) = param_1;
  FUN_00016020(param_1,*(undefined4 *)(param_2 + 0x14),*(undefined4 *)(param_2 + 0x10));
  return param_1;
}


// ===== FUN_0001de00 @ 0001de00 =====

int * FUN_0001de00(int *param_1,int *param_2,int *param_3,byte *param_4,byte *param_5)

{
  byte bVar1;
  int iVar2;
  int iVar3;
  byte abStack_38 [32];
  
  memset(abStack_38,0,0x20);
  for (; param_4 != param_5; param_4 = param_4 + 1) {
    bVar1 = *param_4 >> 3;
    abStack_38[bVar1] = (byte)(1 << (*param_4 & 7)) | abStack_38[bVar1];
  }
  iVar2 = *param_3;
  while ((iVar3 = *param_2, iVar3 != iVar2 &&
         (-1 < ((int)(uint)abStack_38[*(byte *)(iVar3 + -1) >> 3] >> (*(byte *)(iVar3 + -1) & 7)) <<
               0x1f))) {
    *param_2 = iVar3 + -1;
  }
  *param_1 = iVar3;
  return param_1;
}


// ===== FUN_0001de76 @ 0001de76 =====

int FUN_0001de76(int param_1,int param_2,uint param_3,int param_4)

{
  int iVar1;
  uint uVar2;
  undefined1 auStack_24 [4];
  undefined1 auStack_20 [4];
  int local_1c;
  int local_18;
  int local_14 [2];
  
  local_18 = *(int *)(param_1 + 0x14);
  iVar1 = *(int *)(param_1 + 0x10) - local_18;
  if (iVar1 != 0) {
    uVar2 = iVar1 - 1;
    if (uVar2 <= param_3) {
      param_3 = uVar2;
    }
    local_14[0] = local_18 + param_3 + 1;
    FUN_0001de00(&local_1c,local_14,&local_18,param_2,param_2 + param_4,0,auStack_20,auStack_24);
    if (local_1c != *(int *)(param_1 + 0x14)) {
      return (local_1c + -1) - *(int *)(param_1 + 0x14);
    }
  }
  return -1;
}


// ===== FUN_0001dec8 @ 0001dec8 =====

int FUN_0001dec8(int param_1,int param_2,int param_3)

{
  int iVar1;
  uint uVar2;
  undefined1 auStack_30 [4];
  undefined1 auStack_2c [4];
  undefined1 auStack_28 [24];
  
  uVar2 = FUN_0001de76(param_2,DAT_0001df40 + 0x1ded6,0xffffffff,1);
  iVar1 = DAT_0001df44;
  if ((uVar2 == 0xffffffff) || ((*(int *)(param_2 + 0x10) - *(int *)(param_2 + 0x14)) - 1U <= uVar2)
     ) {
    *(int *)(param_1 + 0x10) = param_1;
    *(int *)(param_1 + 0x14) = param_1;
    FUN_00016020(param_1,iVar1 + 0x1df32,iVar1 + 0x1df32);
  }
  else if (param_3 == 0) {
    FUN_0001d868(param_1,param_2,uVar2 + 1,0xffffffff,auStack_2c);
  }
  else {
    FUN_0001d868(auStack_28,param_2,uVar2 + 1,0xffffffff,auStack_30);
    FUN_0001d8a0(param_1,auStack_28);
    FUN_00015f34(auStack_28);
  }
  return param_1;
}


// ===== FUN_0001df48 @ 0001df48 =====

void FUN_0001df48(uint param_1,int param_2,int param_3,int param_4)

{
  int iVar1;
  int iVar2;
  
  if (param_4 != 0) {
    iVar1 = 0;
    for (iVar2 = 0; iVar2 != param_3; iVar2 = iVar2 + 1) {
      if ((void *)(iVar1 * 0x1000 + (int)(param_1 & 0xfffff000)) <= (void *)(param_1 + iVar2)) {
        iVar1 = iVar1 + 1;
      }
    }
    mprotect((void *)(param_1 & 0xfffff000),iVar1 * 0x1000,7);
  }
  for (iVar1 = 0; iVar1 != param_3; iVar1 = iVar1 + 1) {
    *(undefined1 *)(param_1 + iVar1) = *(undefined1 *)(param_2 + iVar1);
  }
  return;
}


// ===== FUN_0001dfbe @ 0001dfbe =====

void FUN_0001dfbe(uint param_1,int param_2,undefined4 param_3)

{
  int iVar1;
  uint local_c;
  undefined4 uStack_8;
  
  iVar1 = (param_2 - (param_1 & 0xfffffffe)) + -4;
  local_c = (uint)(iVar1 * 0x200) >> 0x15 | 0xf000 |
            ((uint)(iVar1 * 0x100000) >> 0x15 | 0xb800) << 0x10;
  uStack_8 = param_3;
  FUN_0001df48(param_1 & 0xfffffffe,&local_c,4,1,param_1);
  return;
}


// ===== FUN_0001dfec @ 0001dfec =====

void FUN_0001dfec(uint param_1,int param_2,undefined4 param_3)

{
  int iVar1;
  uint local_c;
  undefined4 uStack_8;
  
  iVar1 = (param_2 - (param_1 & 0xfffffffe)) + -4;
  local_c = (uint)(iVar1 * 0x200) >> 0x15 | 0xf000 |
            ((uint)(iVar1 * 0x100000) >> 0x15 | 0xf800) << 0x10;
  uStack_8 = param_3;
  FUN_0001df48(param_1 & 0xfffffffe,&local_c,4,1,param_1);
  return;
}


// ===== FUN_0001e01c @ 0001e01c =====

undefined8 FUN_0001e01c(uint param_1,uint param_2,undefined4 param_3,undefined4 param_4)

{
  uint uStack_20;
  uint uStack_1c;
  undefined4 uStack_18;
  uint local_14;
  
  uStack_20 = param_1;
  uStack_1c = param_2;
  uStack_18 = param_3;
  local_14 = param_4;
  memcpy(&uStack_20,(void *)(DAT_0001e044 + 0x1e030),0x10);
  local_14 = param_2 | 1;
  FUN_0001df48(param_1 & 0xfffffffe,&uStack_20,0x10,1);
  return CONCAT44(uStack_1c,uStack_20);
}


// ===== FUN_0001e048 @ 0001e048 =====

void FUN_0001e048(int param_1,int param_2,undefined4 param_3)

{
  int iVar1;
  int iVar2;
  uint local_c;
  undefined4 uStack_8;
  
  iVar1 = (param_2 - param_1) + -4;
  iVar2 = (param_2 - param_1) + -1;
  if (-1 < iVar1) {
    iVar2 = iVar1;
  }
  local_c = (iVar2 >> 2) - 1U & 0xffffff | 0xea000000;
  uStack_8 = param_3;
  FUN_0001df48(param_1,&local_c,4,1,param_1);
  return;
}


// ===== FUN_0001e070 @ 0001e070 =====

void FUN_0001e070(int param_1,int param_2,undefined4 param_3)

{
  int iVar1;
  int iVar2;
  uint local_c;
  undefined4 uStack_8;
  
  iVar1 = (param_2 - param_1) + -4;
  iVar2 = (param_2 - param_1) + -1;
  if (-1 < iVar1) {
    iVar2 = iVar1;
  }
  local_c = (iVar2 >> 2) - 1U & 0xffffff | 0xeb000000;
  uStack_8 = param_3;
  FUN_0001df48(param_1,&local_c,4,1,param_1);
  return;
}


// ===== FUN_0001e098 @ 0001e098 =====

void FUN_0001e098(undefined4 param_1,uint param_2,int param_3)

{
  uint uVar1;
  undefined4 uStack_18;
  uint local_14;
  int iStack_10;
  
  uVar1 = param_2 | 1;
  if (param_3 == 0) {
    uVar1 = param_2 & 0xfffffffe;
  }
  uStack_18 = param_1;
  local_14 = param_2;
  iStack_10 = param_3;
  memcpy(&uStack_18,(void *)(DAT_0001e0c4 + 0x1e0c0),8);
  local_14 = uVar1;
  FUN_0001df48(param_1,&uStack_18,8,1);
  return;
}


// ===== operator.delete @ 0001e0c8 =====

/* operator delete(void*) */

void operator_delete(void *param_1)

{
  if (param_1 != (void *)0x0) {
    free(param_1);
  }
  return;
}


// ===== operator.delete[] @ 0001e0d4 =====

/* operator delete[](void*) */

void operator_delete__(void *param_1)

{
  operator_delete(param_1);
  return;
}


// ===== FUN_0001e0dc @ 0001e0dc =====

void FUN_0001e0dc(void *param_1)

{
  if (param_1 != (void *)0x0) {
    free(param_1);
  }
  return;
}


// ===== FUN_0001e0fc @ 0001e0fc =====

int * FUN_0001e0fc(int *param_1)

{
  *param_1 = DAT_0001e110 + 0x1e10e;
  FUN_0001e484();
  return param_1;
}


// ===== FUN_0001e114 @ 0001e114 =====

void * FUN_0001e114(void *param_1)

{
  FUN_0001e0fc();
  operator_delete(param_1);
  return param_1;
}


// ===== FUN_0001e128 @ 0001e128 =====

undefined4 * FUN_0001e128(undefined4 *param_1)

{
  FUN_0001e588();
  *param_1 = &UNK_0001e140 + DAT_0001e13c;
  return param_1;
}


// ===== operator.new @ 0001e150 =====

/* operator new(unsigned int) */

void * operator_new(uint param_1)

{
  void *pvVar1;
  undefined4 uVar2;
  undefined4 *puVar3;
  
  puVar3 = (undefined4 *)(DAT_0001e198 + 0x1e15a);
  while( true ) {
    pvVar1 = malloc(param_1);
    if (pvVar1 != (void *)0x0) {
      return pvVar1;
    }
    if ((code *)*puVar3 == (code *)0x0) break;
    (*(code *)*puVar3)();
  }
  uVar2 = FUN_0001f798(4);
  FUN_0001e128();
                    /* WARNING: Subroutine does not return */
  FUN_0001f804(uVar2,&UNK_0001e196 + DAT_0001e19c,DAT_0001e1a0 + 0x1e186);
}


// ===== operator.new[] @ 0001e1c8 =====

/* operator new[](unsigned int) */

void * operator_new__(uint param_1)

{
  void *pvVar1;
  
  pvVar1 = operator_new(param_1);
  return pvVar1;
}


// ===== FUN_0001e1e4 @ 0001e1e4 =====

undefined4 FUN_0001e1e4(uint *param_1)

{
  int iVar1;
  undefined4 uVar2;
  uint uVar3;
  pthread_cond_t *__cond;
  pthread_mutex_t *__mutex;
  
  __mutex = (pthread_mutex_t *)(DAT_0001e23c + 0x1e1ee);
  pthread_mutex_lock(__mutex);
  uVar3 = *param_1;
  if ((int)(uVar3 << 0x1f) < 0) {
LAB_0001e21c:
    pthread_mutex_unlock((pthread_mutex_t *)(DAT_0001e244 + 0x1e222));
    uVar2 = 0;
  }
  else {
    if ((int)(uVar3 << 0x17) < 0) {
      __cond = (pthread_cond_t *)(DAT_0001e240 + 0x1e206);
      do {
        *param_1 = uVar3 | 0x200;
        pthread_cond_wait(__cond,__mutex);
        uVar3 = *param_1;
        if ((int)(uVar3 << 0x1f) < 0) goto LAB_0001e21c;
      } while ((int)(uVar3 << 0x17) < 0);
    }
    iVar1 = DAT_0001e248;
    *param_1 = 0x100;
    pthread_mutex_unlock((pthread_mutex_t *)(iVar1 + 0x1e234));
    uVar2 = 1;
  }
  return uVar2;
}


// ===== FUN_0001e24c @ 0001e24c =====

void FUN_0001e24c(int *param_1)

{
  int iVar1;
  
  pthread_mutex_lock((pthread_mutex_t *)(DAT_0001e274 + 0x1e256));
  iVar1 = *param_1;
  *param_1 = 1;
  if (iVar1 << 0x16 < 0) {
    pthread_cond_broadcast((pthread_cond_t *)(DAT_0001e278 + 0x1e268));
  }
  pthread_mutex_unlock((pthread_mutex_t *)(DAT_0001e27c + 0x1e270));
  return;
}


// ===== FUN_0001e280 @ 0001e280 =====

void FUN_0001e280(int *param_1)

{
  int iVar1;
  
  pthread_mutex_lock((pthread_mutex_t *)(DAT_0001e2a8 + 0x1e28a));
  iVar1 = *param_1;
  *param_1 = 0;
  if (iVar1 << 0x16 < 0) {
    pthread_cond_broadcast((pthread_cond_t *)(DAT_0001e2ac + 0x1e29c));
  }
  pthread_mutex_unlock((pthread_mutex_t *)(DAT_0001e2b0 + 0x1e2a4));
  return;
}


// ===== FUN_0001e2b4 @ 0001e2b4 =====

undefined4 FUN_0001e2b4(int param_1,int *param_2,int param_3)

{
  bool bVar1;
  bool bVar2;
  undefined4 uVar3;
  int iVar4;
  int iVar5;
  int *piVar6;
  uint uVar7;
  bool bVar8;
  int *local_44;
  int local_40;
  int local_3c;
  int local_38;
  int local_34;
  int local_30;
  int local_2c;
  int local_28;
  
  iVar5 = param_2[1];
  iVar4 = *param_2;
  if (param_1 == 1) {
    piVar6 = (int *)param_2[8];
    _Unwind_VRS_Get(param_3,0,0xd,0,&local_44);
    uVar7 = 6;
    if (piVar6 != local_44) {
      uVar7 = 2;
    }
  }
  else {
    if (param_1 != 0) {
      if (param_1 != 2) {
        return 9;
      }
      goto LAB_0001e376;
    }
    uVar7 = 1;
  }
  local_44 = param_2;
  _Unwind_VRS_Set(param_3,0,0xc,0,&local_44);
  if (param_3 == 0) {
    return 3;
  }
  bVar1 = DAT_0001e424 == iVar4;
  bVar2 = DAT_0001e428 == iVar5;
  bVar8 = bVar1 && bVar2;
  if (-1 < (int)(uVar7 << 0x1f)) {
    if (-1 < (int)(uVar7 << 0x1e)) {
      return 3;
    }
    if ((uVar7 & 4) != 0) {
      if (bVar8) {
        local_40 = param_2[-5];
        local_3c = local_40 >> 0x1f;
        local_38 = param_2[-4];
        local_34 = param_2[-3];
        local_30 = param_2[-2];
        local_2c = param_2[-1];
        FUN_000200d8(param_2,&local_40);
      }
      else {
        FUN_0001fd18(&local_40,uVar7,0,param_2,param_3);
        if (local_28 != 6) {
          FUN_0001fc98(param_2);
        }
      }
      FUN_00020044(param_2,param_3,&local_40);
      FUN_000200f4(param_2,param_3,&local_40);
      return 7;
    }
    FUN_0001fd18(&local_40,uVar7,bVar8,param_2,param_3);
    if (local_28 != 6) {
      uVar3 = FUN_0002009c();
      return uVar3;
    }
    FUN_00020044(param_2,param_3,&local_40);
    FUN_000200ec(param_2);
    return 7;
  }
  FUN_0001fd18(&local_40,uVar7,bVar8,param_2,param_3);
  if (local_28 == 6) {
    if (!bVar1 || !bVar2) {
      return 6;
    }
    param_2[-5] = local_40;
    param_2[-4] = local_38;
    param_2[-3] = local_34;
    param_2[-2] = local_30;
    param_2[-1] = local_2c;
    FUN_000200ac(param_2,param_3,&local_40);
    return 6;
  }
LAB_0001e376:
  uVar3 = FUN_0002009c(param_2,param_3);
  return uVar3;
}


// ===== FUN_0001e42c @ 0001e42c =====

int * FUN_0001e42c(int *param_1)

{
  *param_1 = DAT_0001e440 + 0x1e43e;
  FUN_0001f544();
  return param_1;
}


// ===== FUN_0001e444 @ 0001e444 =====

void * FUN_0001e444(void *param_1)

{
  FUN_0001e42c();
  operator_delete(param_1);
  return param_1;
}


// ===== FUN_0001e458 @ 0001e458 =====

undefined4 FUN_0001e458(int param_1,undefined4 param_2,undefined4 param_3,undefined4 param_4)

{
  int iVar1;
  undefined4 uVar2;
  undefined4 uVar3;
  
  uVar3 = param_4;
  iVar1 = FUN_0001f570();
  uVar2 = 1;
  if (iVar1 == 0) {
    uVar2 = (**(code **)(**(int **)(param_1 + 8) + 0x10))
                      (*(int **)(param_1 + 8),param_2,param_3,param_4,uVar3);
  }
  return uVar2;
}


// ===== FUN_0001e484 @ 0001e484 =====

void FUN_0001e484(int *param_1)

{
  *param_1 = DAT_0001e490 + 0x1e492;
  return;
}


// ===== FUN_0001e4f4 @ 0001e4f4 =====

void FUN_0001e4f4(void)

{
  *DAT_0001e500 = 0;
                    /* WARNING: Subroutine does not return */
  abort();
}


// ===== FUN_0001e504 @ 0001e504 =====

/* WARNING: Globals starting with '_' overlap smaller symbols at the same address */

void FUN_0001e504(void)

{
  (**(code **)(_LAB_0001e524 + 0x1e50c))();
                    /* WARNING: Subroutine does not return */
  abort();
}


// ===== FUN_0001e540 @ 0001e540 =====

int * FUN_0001e540(int *param_1)

{
  *param_1 = DAT_0001e554 + 0x1e552;
  operator_delete(param_1);
  return param_1;
}


// ===== FUN_0001e558 @ 0001e558 =====

int * FUN_0001e558(int *param_1)

{
  *param_1 = DAT_0001e56c + 0x1e56a;
  operator_delete(param_1);
  return param_1;
}


// ===== FUN_0001e570 @ 0001e570 =====

int * FUN_0001e570(int *param_1)

{
  *param_1 = DAT_0001e584 + 0x1e582;
  operator_delete(param_1);
  return param_1;
}


// ===== FUN_0001e588 @ 0001e588 =====

void FUN_0001e588(int *param_1)

{
  *param_1 = DAT_0001e594 + 0x1e596;
  return;
}


// ===== FUN_0001e5a8 @ 0001e5a8 =====

void FUN_0001e5a8(int *param_1)

{
  *param_1 = DAT_0001e5b4 + 0x1e5e6;
  return;
}


// ===== FUN_0001e5b8 @ 0001e5b8 =====

void FUN_0001e5b8(int *param_1)

{
  *param_1 = DAT_0001e5c4 + 0x1e60e;
  return;
}


// ===== FUN_0001e5c8 @ 0001e5c8 =====

undefined4 FUN_0001e5c8(void)

{
  return *(undefined4 *)(DAT_0001e5d0 + 0x1e5ce);
}


// ===== FUN_0001e5e4 @ 0001e5e4 =====

undefined4 FUN_0001e5e4(void)

{
  return *(undefined4 *)(DAT_0001e5ec + 0x1e5ea);
}


// ===== FUN_0001e600 @ 0001e600 =====

void FUN_0001e600(undefined4 param_1,undefined4 param_2,undefined4 param_3,undefined4 param_4)

{
  undefined4 uVar1;
  code *pcVar2;
  code *UNRECOVERED_JUMPTABLE;
  undefined8 uVar3;
  
  pcVar2 = *(code **)(iRam0001e610 + 0x1e608);
  (*pcVar2)();
  UNRECOVERED_JUMPTABLE = (code *)0x1e60f;
  uVar1 = FUN_0001e504();
  uVar3 = FUN_0001f72c(uVar1);
                    /* WARNING: Could not recover jumptable at 0x0001e620. Too many branches */
                    /* WARNING: Treating indirect jump as call */
  (*UNRECOVERED_JUMPTABLE)
            (*(int *)((int)uVar3 + 4) != 0,(int)((ulonglong)uVar3 >> 0x20),param_3,pcVar2,param_4);
  return;
}


// ===== what @ 0001e630 =====

/* std::__Named_exception::what() const */

undefined4 __thiscall std::__Named_exception::what(__Named_exception *this)

{
  return *(undefined4 *)(this + 0x104);
}


// ===== ~__Named_exception @ 0001e638 =====

/* std::__Named_exception::~__Named_exception() */

__Named_exception * __thiscall std::__Named_exception::~__Named_exception(__Named_exception *this)

{
  *(int *)this = *(int *)(DAT_0001e660 + 0x1e642) + 8;
  if (*(__Named_exception **)(this + 0x104) != this + 4) {
    free(*(__Named_exception **)(this + 0x104));
  }
  FUN_0001e484(this);
  return this;
}


// ===== ~runtime_error @ 0001e664 =====

/* std::runtime_error::~runtime_error() */

runtime_error * __thiscall std::runtime_error::~runtime_error(runtime_error *this)

{
  *(int *)this = *(int *)(DAT_0001e67c + 0x1e66e) + 8;
  __Named_exception::~__Named_exception((__Named_exception *)this);
  return this;
}


// ===== ~underflow_error @ 0001e680 =====

/* std::underflow_error::~underflow_error() */

underflow_error * __thiscall std::underflow_error::~underflow_error(underflow_error *this)

{
  *(int *)this = *(int *)(DAT_0001e698 + 0x1e68a) + 8;
  runtime_error::~runtime_error((runtime_error *)this);
  return this;
}


// ===== ~underflow_error @ 0001e69c =====

/* std::underflow_error::~underflow_error() */

underflow_error * __thiscall std::underflow_error::~underflow_error(underflow_error *this)

{
  ~underflow_error(this);
  operator_delete(this);
  return this;
}


// ===== ~overflow_error @ 0001e6b0 =====

/* std::overflow_error::~overflow_error() */

overflow_error * __thiscall std::overflow_error::~overflow_error(overflow_error *this)

{
  *(int *)this = *(int *)(DAT_0001e6c8 + 0x1e6ba) + 8;
  runtime_error::~runtime_error((runtime_error *)this);
  return this;
}


// ===== ~overflow_error @ 0001e6cc =====

/* std::overflow_error::~overflow_error() */

overflow_error * __thiscall std::overflow_error::~overflow_error(overflow_error *this)

{
  ~overflow_error(this);
  operator_delete(this);
  return this;
}


// ===== ~range_error @ 0001e6e0 =====

/* std::range_error::~range_error() */

range_error * __thiscall std::range_error::~range_error(range_error *this)

{
  *(int *)this = *(int *)(DAT_0001e6f8 + 0x1e6ea) + 8;
  runtime_error::~runtime_error((runtime_error *)this);
  return this;
}


// ===== ~range_error @ 0001e6fc =====

/* std::range_error::~range_error() */

range_error * __thiscall std::range_error::~range_error(range_error *this)

{
  ~range_error(this);
  operator_delete(this);
  return this;
}


// ===== ~runtime_error @ 0001e710 =====

/* std::runtime_error::~runtime_error() */

runtime_error * __thiscall std::runtime_error::~runtime_error(runtime_error *this)

{
  ~runtime_error(this);
  operator_delete(this);
  return this;
}


// ===== ~logic_error @ 0001e724 =====

/* std::logic_error::~logic_error() */

logic_error * __thiscall std::logic_error::~logic_error(logic_error *this)

{
  *(int *)this = *(int *)(DAT_0001e73c + 0x1e72e) + 8;
  __Named_exception::~__Named_exception((__Named_exception *)this);
  return this;
}


// ===== ~out_of_range @ 0001e740 =====

/* std::out_of_range::~out_of_range() */

out_of_range * __thiscall std::out_of_range::~out_of_range(out_of_range *this)

{
  *(int *)this = *(int *)(DAT_0001e758 + 0x1e74a) + 8;
  logic_error::~logic_error((logic_error *)this);
  return this;
}


// ===== ~out_of_range @ 0001e75c =====

/* std::out_of_range::~out_of_range() */

out_of_range * __thiscall std::out_of_range::~out_of_range(out_of_range *this)

{
  ~out_of_range(this);
  operator_delete(this);
  return this;
}


// ===== ~length_error @ 0001e770 =====

/* std::length_error::~length_error() */

length_error * __thiscall std::length_error::~length_error(length_error *this)

{
  *(int *)this = *(int *)(DAT_0001e788 + 0x1e77a) + 8;
  logic_error::~logic_error((logic_error *)this);
  return this;
}


// ===== ~length_error @ 0001e78c =====

/* std::length_error::~length_error() */

length_error * __thiscall std::length_error::~length_error(length_error *this)

{
  ~length_error(this);
  operator_delete(this);
  return this;
}


// ===== ~invalid_argument @ 0001e7a0 =====

/* std::invalid_argument::~invalid_argument() */

invalid_argument * __thiscall std::invalid_argument::~invalid_argument(invalid_argument *this)

{
  *(int *)this = *(int *)(DAT_0001e7b8 + 0x1e7aa) + 8;
  logic_error::~logic_error((logic_error *)this);
  return this;
}


// ===== ~invalid_argument @ 0001e7bc =====

/* std::invalid_argument::~invalid_argument() */

invalid_argument * __thiscall std::invalid_argument::~invalid_argument(invalid_argument *this)

{
  ~invalid_argument(this);
  operator_delete(this);
  return this;
}


// ===== ~domain_error @ 0001e7d0 =====

/* std::domain_error::~domain_error() */

domain_error * __thiscall std::domain_error::~domain_error(domain_error *this)

{
  *(int *)this = *(int *)(DAT_0001e7e8 + 0x1e7da) + 8;
  logic_error::~logic_error((logic_error *)this);
  return this;
}


// ===== ~domain_error @ 0001e7ec =====

/* std::domain_error::~domain_error() */

domain_error * __thiscall std::domain_error::~domain_error(domain_error *this)

{
  ~domain_error(this);
  operator_delete(this);
  return this;
}


// ===== ~logic_error @ 0001e800 =====

/* std::logic_error::~logic_error() */

logic_error * __thiscall std::logic_error::~logic_error(logic_error *this)

{
  ~logic_error(this);
  operator_delete(this);
  return this;
}


// ===== ~__Named_exception @ 0001e814 =====

/* std::__Named_exception::~__Named_exception() */

__Named_exception * __thiscall std::__Named_exception::~__Named_exception(__Named_exception *this)

{
  ~__Named_exception(this);
  operator_delete(this);
  return this;
}


// ===== __Named_exception @ 0001e828 =====

/* std::__Named_exception::__Named_exception(std::string const&) */

__Named_exception * __thiscall
std::__Named_exception::__Named_exception(__Named_exception *this,string *param_1)

{
  size_t __n;
  __Named_exception *__dest;
  size_t __size;
  char *__s;
  
  FUN_0001e588();
  __s = *(char **)(param_1 + 0x14);
  *(int *)this = *(int *)(DAT_0001e8a4 + 0x1e83e) + 8;
  __n = strlen(__s);
  __size = __n + 1;
  if (__size < 0x101) {
    __dest = this + 4;
    *(__Named_exception **)(this + 0x104) = __dest;
  }
  else {
    __dest = (__Named_exception *)malloc(__size);
    *(__Named_exception **)(this + 0x104) = __dest;
    if (__dest == (__Named_exception *)0x0) {
      __dest = this + 4;
      *(__Named_exception **)(this + 0x104) = __dest;
      __n = 0xff;
      __s = *(char **)(param_1 + 0x14);
    }
    else {
      *(size_t *)(this + 4) = __size;
      __s = *(char **)(param_1 + 0x14);
    }
  }
  strncpy((char *)__dest,__s,__n);
  *(undefined1 *)(*(int *)(this + 0x104) + __n) = 0;
  return this;
}


// ===== __Named_exception @ 0001e8a8 =====

/* std::__Named_exception::__Named_exception(std::__Named_exception const&) */

__Named_exception * __thiscall
std::__Named_exception::__Named_exception(__Named_exception *this,__Named_exception *param_1)

{
  size_t __n;
  __Named_exception *__dest;
  size_t __size;
  
  FUN_0001e588();
  *(int *)this = *(int *)(DAT_0001e91c + 0x1e8be) + 8;
  __n = strlen(*(char **)(param_1 + 0x104));
  __size = __n + 1;
  if (__size < 0x101) {
    __dest = this + 4;
    *(__Named_exception **)(this + 0x104) = __dest;
  }
  else {
    __dest = (__Named_exception *)malloc(__size);
    *(__Named_exception **)(this + 0x104) = __dest;
    if (__dest == (__Named_exception *)0x0) {
      __dest = this + 4;
      *(__Named_exception **)(this + 0x104) = __dest;
      __n = 0xff;
    }
    else {
      *(size_t *)(this + 4) = __size;
    }
  }
  strncpy((char *)__dest,*(char **)(param_1 + 0x104),__n);
  *(undefined1 *)(*(int *)(this + 0x104) + __n) = 0;
  return this;
}


// ===== operator= @ 0001e920 =====

/* std::__Named_exception::TEMPNAMEPLACEHOLDERVALUE(std::__Named_exception const&) */

__Named_exception * __thiscall
std::__Named_exception::operator=(__Named_exception *this,__Named_exception *param_1)

{
  size_t __n;
  __Named_exception *__dest;
  uint __size;
  uint uVar1;
  __Named_exception *p_Var2;
  char *__s;
  
  __s = *(char **)(param_1 + 0x104);
  __n = strlen(__s);
  __size = __n + 1;
  __dest = *(__Named_exception **)(this + 0x104);
  p_Var2 = this + 4;
  if (__dest == p_Var2) {
    uVar1 = 0x100;
  }
  else {
    uVar1 = *(uint *)(this + 4);
  }
  if (uVar1 < __size) {
    if (__dest != p_Var2) {
      free(__dest);
    }
    __dest = (__Named_exception *)malloc(__size);
    *(__Named_exception **)(this + 0x104) = __dest;
    if (__dest == (__Named_exception *)0x0) {
      *(__Named_exception **)(this + 0x104) = p_Var2;
      __s = *(char **)(param_1 + 0x104);
      __n = 0xff;
      __dest = p_Var2;
    }
    else {
      *(uint *)(this + 4) = __size;
      __s = *(char **)(param_1 + 0x104);
    }
  }
  strncpy((char *)__dest,__s,__n);
  *(undefined1 *)(*(int *)(this + 0x104) + __n) = 0;
  return this;
}


// ===== FUN_0001e9a8 @ 0001e9a8 =====

int FUN_0001e9a8(int param_1,char *param_2)

{
  size_t sVar1;
  undefined1 *__dest;
  void *pvVar2;
  size_t __n;
  
  *(int *)(param_1 + 0x10) = param_1;
  *(int *)(param_1 + 0x14) = param_1;
  sVar1 = strlen(param_2);
  __n = (int)(param_2 + sVar1) - (int)param_2;
  FUN_00015fd8(param_1,__n + 1);
  __dest = *(undefined1 **)(param_1 + 0x14);
  if (param_2 != param_2 + sVar1) {
    pvVar2 = memcpy(__dest,param_2,__n);
    __dest = (undefined1 *)((int)pvVar2 + __n);
  }
  *(undefined1 **)(param_1 + 0x10) = __dest;
  *__dest = 0;
  return param_1;
}


// ===== __stl_throw_runtime_error @ 0001e9e8 =====

/* WARNING: Unknown calling convention -- yet parameter storage is locked */
/* std::__stl_throw_runtime_error(char const*) */

void std::__stl_throw_runtime_error(char *param_1)

{
  __Named_exception *this;
  string asStack_28 [28];
  
  this = (__Named_exception *)FUN_0001f798(0x108);
  FUN_0001e9a8(asStack_28,param_1);
  __Named_exception::__Named_exception(this,asStack_28);
  *(int *)this = *(int *)(DAT_0001ea3c + 0x1ea10) + 8;
  FUN_0001ec28(asStack_28);
                    /* WARNING: Subroutine does not return */
  FUN_0001f804(this,*(undefined4 *)(DAT_0001ea40 + 0x1ea20),*(undefined4 *)(DAT_0001ea44 + 0x1ea22))
  ;
}


// ===== __stl_throw_range_error @ 0001ea48 =====

/* WARNING: Unknown calling convention -- yet parameter storage is locked */
/* std::__stl_throw_range_error(char const*) */

void std::__stl_throw_range_error(char *param_1)

{
  __Named_exception *this;
  string asStack_28 [28];
  
  this = (__Named_exception *)FUN_0001f798(0x108);
  FUN_0001e9a8(asStack_28,param_1);
  __Named_exception::__Named_exception(this,asStack_28);
  *(int *)this = *(int *)(DAT_0001ea9c + 0x1ea70) + 8;
  FUN_0001ec28(asStack_28);
                    /* WARNING: Subroutine does not return */
  FUN_0001f804(this,*(undefined4 *)(DAT_0001eaa0 + 0x1ea80),*(undefined4 *)(DAT_0001eaa4 + 0x1ea82))
  ;
}


// ===== __stl_throw_out_of_range @ 0001eaa8 =====

/* WARNING: Unknown calling convention -- yet parameter storage is locked */
/* std::__stl_throw_out_of_range(char const*) */

void std::__stl_throw_out_of_range(char *param_1)

{
  __Named_exception *this;
  string asStack_28 [28];
  
  this = (__Named_exception *)FUN_0001f798(0x108);
  FUN_0001e9a8(asStack_28,param_1);
  __Named_exception::__Named_exception(this,asStack_28);
  *(int *)this = *(int *)(DAT_0001eafc + 0x1ead0) + 8;
  FUN_0001ec28(asStack_28);
                    /* WARNING: Subroutine does not return */
  FUN_0001f804(this,*(undefined4 *)(DAT_0001eb00 + 0x1eae0),*(undefined4 *)(DAT_0001eb04 + 0x1eae2))
  ;
}


// ===== __stl_throw_length_error @ 0001eb08 =====

/* WARNING: Unknown calling convention -- yet parameter storage is locked */
/* std::__stl_throw_length_error(char const*) */

void std::__stl_throw_length_error(char *param_1)

{
  __Named_exception *this;
  string asStack_28 [28];
  
  this = (__Named_exception *)FUN_0001f798(0x108);
  FUN_0001e9a8(asStack_28,param_1);
  __Named_exception::__Named_exception(this,asStack_28);
  *(int *)this = *(int *)(DAT_0001eb5c + 0x1eb30) + 8;
  FUN_0001ec28(asStack_28);
                    /* WARNING: Subroutine does not return */
  FUN_0001f804(this,*(undefined4 *)(DAT_0001eb60 + 0x1eb40),*(undefined4 *)(DAT_0001eb64 + 0x1eb42))
  ;
}


// ===== __stl_throw_invalid_argument @ 0001eb68 =====

/* WARNING: Unknown calling convention -- yet parameter storage is locked */
/* std::__stl_throw_invalid_argument(char const*) */

void std::__stl_throw_invalid_argument(char *param_1)

{
  __Named_exception *this;
  string asStack_28 [28];
  
  this = (__Named_exception *)FUN_0001f798(0x108);
  FUN_0001e9a8(asStack_28,param_1);
  __Named_exception::__Named_exception(this,asStack_28);
  *(int *)this = *(int *)(DAT_0001ebbc + 0x1eb90) + 8;
  FUN_0001ec28(asStack_28);
                    /* WARNING: Subroutine does not return */
  FUN_0001f804(this,*(undefined4 *)(DAT_0001ebc0 + 0x1eba0),*(undefined4 *)(DAT_0001ebc4 + 0x1eba2))
  ;
}


// ===== __stl_throw_overflow_error @ 0001ebc8 =====

/* WARNING: Unknown calling convention -- yet parameter storage is locked */
/* std::__stl_throw_overflow_error(char const*) */

void std::__stl_throw_overflow_error(char *param_1)

{
  __Named_exception *this;
  string asStack_28 [28];
  
  this = (__Named_exception *)FUN_0001f798(0x108);
  FUN_0001e9a8(asStack_28,param_1);
  __Named_exception::__Named_exception(this,asStack_28);
  *(int *)this = *(int *)(DAT_0001ec1c + 0x1ebf0) + 8;
  FUN_0001ec28(asStack_28);
                    /* WARNING: Subroutine does not return */
  FUN_0001f804(this,*(undefined4 *)(DAT_0001ec20 + 0x1ec00),*(undefined4 *)(DAT_0001ec24 + 0x1ec02))
  ;
}


// ===== FUN_0001ec28 @ 0001ec28 =====

int * FUN_0001ec28(int *param_1)

{
  int *piVar1;
  
  piVar1 = (int *)param_1[5];
  if ((piVar1 != param_1) && (piVar1 != (int *)0x0)) {
    if ((uint)(*param_1 - (int)piVar1) < 0x81) {
      std::__node_alloc::_M_deallocate(piVar1,*param_1 - (int)piVar1);
    }
    else {
      operator_delete(piVar1);
    }
  }
  return param_1;
}


// ===== FUN_0001ec4c @ 0001ec4c =====

void FUN_0001ec4c(int param_1)

{
  int iVar1;
  pthread_mutex_t *__mutex;
  
  iVar1 = DAT_0001ec68;
  __mutex = (pthread_mutex_t *)(DAT_0001ec68 + 0x1ec56);
  pthread_mutex_lock(__mutex);
  *(undefined4 *)(param_1 + 0x40) = *(undefined4 *)(iVar1 + 0x1ec5a);
  *(int *)(iVar1 + 0x1ec5a) = param_1;
  pthread_mutex_unlock(__mutex);
  return;
}


// ===== allocate @ 0001ec6c =====

/* std::__malloc_alloc::allocate(unsigned int) */

void std::__malloc_alloc::allocate(uint param_1)

{
  int iVar1;
  void *pvVar2;
  undefined4 uVar3;
  code *pcVar4;
  pthread_mutex_t *__mutex;
  
  pvVar2 = malloc(param_1);
  iVar1 = DAT_0001ecc0;
  if (pvVar2 == (void *)0x0) {
    __mutex = (pthread_mutex_t *)(DAT_0001ecc0 + 0x1ec88);
    do {
      pthread_mutex_lock(__mutex);
      pcVar4 = *(code **)(iVar1 + 0x1ec8c);
      pthread_mutex_unlock(__mutex);
      if (pcVar4 == (code *)0x0) {
        uVar3 = FUN_0001f798(4);
        FUN_0001e128();
                    /* WARNING: Subroutine does not return */
        FUN_0001f804(uVar3,*(undefined4 *)(DAT_0001ecc4 + 0x1ecb6),
                     *(undefined4 *)(DAT_0001ecc8 + 0x1ecb8));
      }
      (*pcVar4)();
      pvVar2 = malloc(param_1);
    } while (pvVar2 == (void *)0x0);
  }
  return;
}


// ===== set_malloc_handler @ 0001eccc =====

/* std::__malloc_alloc::set_malloc_handler(void (*)()) */

undefined4 std::__malloc_alloc::set_malloc_handler(_func_void *param_1)

{
  int iVar1;
  pthread_mutex_t *__mutex;
  undefined4 uVar2;
  
  iVar1 = DAT_0001ecec;
  __mutex = (pthread_mutex_t *)(DAT_0001ecec + 0x1ecde);
  pthread_mutex_lock(__mutex);
  uVar2 = *(undefined4 *)(iVar1 + 0x1ece2);
  *(_func_void **)(iVar1 + 0x1ece2) = param_1;
  pthread_mutex_unlock(__mutex);
  return uVar2;
}


// ===== FUN_0001ecf0 @ 0001ecf0 =====

void FUN_0001ecf0(undefined4 *param_1,int param_2)

{
  int iVar1;
  pthread_mutex_t *__mutex;
  
  __mutex = (pthread_mutex_t *)(DAT_0001ed18 + 0x1ecfa);
  pthread_mutex_lock(__mutex);
  iVar1 = DAT_0001ed1c + 0x1ed0a + (param_2 - 1U >> 3) * 4;
  *param_1 = *(undefined4 *)(iVar1 + 0x10);
  *(undefined4 **)(iVar1 + 0x10) = param_1;
  pthread_mutex_unlock(__mutex);
  return;
}


// ===== FUN_0001ed20 @ 0001ed20 =====

undefined4 * FUN_0001ed20(uint param_1,int *param_2)

{
  int iVar1;
  int iVar2;
  uint uVar3;
  undefined4 *puVar4;
  int iVar5;
  int iVar6;
  uint uVar7;
  
  iVar1 = DAT_0001ee5c;
  iVar6 = *(int *)(DAT_0001ee58 + 0x1ed84);
  puVar4 = *(undefined4 **)(DAT_0001ee58 + 0x1ed88);
  iVar5 = DAT_0001ee5c + 0x1ed48;
  do {
    uVar7 = iVar6 - (int)puVar4;
    uVar3 = *param_2 * param_1;
    if (uVar7 != 0) {
      if (uVar3 < uVar7 || uVar3 - uVar7 == 0) {
        *(undefined4 **)(&UNK_0001ee02 + DAT_0001ee6c) = (undefined4 *)((int)puVar4 + uVar3);
        return puVar4;
      }
      if (param_1 <= uVar7) {
        iVar5 = __udivsi3(uVar7,param_1);
        iVar1 = DAT_0001ee70;
        *param_2 = iVar5;
        *(undefined4 **)(&UNK_0001ee1e + iVar1) = (undefined4 *)((int)puVar4 + iVar5 * param_1);
        return puVar4;
      }
      iVar6 = iVar5 + (uVar7 - 1 >> 3) * 4;
      *puVar4 = *(undefined4 *)(iVar6 + 0x10);
      *(undefined4 *)(iVar6 + 0x10) = *(undefined4 *)(iVar1 + 0x1ed9c);
      *(undefined4 *)(iVar1 + 0x1ed98) = 0;
      *(undefined4 *)(iVar1 + 0x1ed9c) = 0;
    }
    uVar3 = uVar3 * 2 + (*(int *)(DAT_0001ee60 + 0x1edc6) + 7U & 0xfffffff8);
    puVar4 = (undefined4 *)operator_new(uVar3);
    *(undefined4 **)(&UNK_0001edd8 + DAT_0001ee64) = puVar4;
    iVar2 = DAT_0001ee68;
    iVar6 = (int)puVar4 + uVar3;
    *(uint *)(&UNK_0001ede4 + DAT_0001ee68) = (uVar3 >> 4) + *(int *)(&UNK_0001ede4 + DAT_0001ee68);
    *(int *)(&UNK_0001eddc + iVar2) = iVar6;
  } while( true );
}


// ===== FUN_0001ee84 @ 0001ee84 =====

void FUN_0001ee84(int param_1)

{
  int iVar1;
  undefined4 *puVar2;
  undefined4 *puVar3;
  int local_14;
  
  local_14 = 0x14;
  iVar1 = FUN_0001ed20(param_1,&local_14);
  if (local_14 != 1) {
    puVar3 = (undefined4 *)(iVar1 + param_1);
    local_14 = local_14 + -2;
    *(undefined4 **)(DAT_0001eed0 + (param_1 - 1U >> 3) * 4 + 0x1eeb4) = puVar3;
    puVar2 = puVar3;
    iVar1 = local_14;
    if (local_14 != 0) {
      do {
        iVar1 = iVar1 + -1;
        *puVar2 = (undefined4 *)((int)puVar2 + param_1);
        puVar2 = (undefined4 *)((int)puVar2 + param_1);
      } while (iVar1 != 0);
      puVar3 = (undefined4 *)((int)puVar3 + local_14 * param_1);
    }
    *puVar3 = 0;
  }
  return;
}


// ===== FUN_0001eed4 @ 0001eed4 =====

undefined4 * FUN_0001eed4(uint *param_1)

{
  int iVar1;
  uint uVar2;
  undefined4 *puVar3;
  
  uVar2 = *param_1 + 7 & 0xfffffff8;
  *param_1 = uVar2;
  pthread_mutex_lock((pthread_mutex_t *)(DAT_0001ef24 + 0x1eeea));
  iVar1 = DAT_0001ef28 + 0x1eef6 + (uVar2 - 1 >> 3) * 4;
  puVar3 = *(undefined4 **)(iVar1 + 0x10);
  if (puVar3 == (undefined4 *)0x0) {
    puVar3 = (undefined4 *)FUN_0001ee84(*param_1);
  }
  else {
    *(undefined4 *)(iVar1 + 0x10) = *puVar3;
  }
  pthread_mutex_unlock((pthread_mutex_t *)(DAT_0001ef2c + 0x1ef06));
  return puVar3;
}


// ===== _M_allocate @ 0001ef34 =====

/* std::__node_alloc::_M_allocate(unsigned int&) */

void std::__node_alloc::_M_allocate(uint *param_1)

{
  FUN_0001eed4();
  return;
}


// ===== _M_deallocate @ 0001ef3c =====

/* std::__node_alloc::_M_deallocate(void*, unsigned int) */

void std::__node_alloc::_M_deallocate(void *param_1,uint param_2)

{
  FUN_0001ecf0();
  return;
}


// ===== FUN_0001ef44 @ 0001ef44 =====

void * FUN_0001ef44(void)

{
  void *__s;
  
  __s = *(void **)(DAT_0001ef84 + 0x1ef50);
  if (__s == (void *)0x0) {
    __s = operator_new(0x48);
    *(undefined4 *)((int)__s + 0x40) = 0;
    pthread_mutex_init((pthread_mutex_t *)((int)__s + 0x44),(pthread_mutexattr_t *)0x0);
    memset(__s,0,0x40);
  }
  else {
    *(undefined4 *)(DAT_0001ef84 + 0x1ef50) = *(undefined4 *)((int)__s + 0x40);
  }
  return __s;
}


// ===== FUN_0001ef88 @ 0001ef88 =====

void * FUN_0001ef88(void)

{
  void *__pointer;
  int iVar1;
  undefined4 uVar2;
  int iVar3;
  
  iVar3 = DAT_0001f044 + 0x1ef98;
  if ((*(char *)(DAT_0001f040 + 0x1efee) == '\0') ||
     (__pointer = pthread_getspecific(*(pthread_key_t *)(DAT_0001f040 + 0x1eff2)),
     __pointer == (void *)0x0)) {
    iVar1 = DAT_0001f048;
    pthread_mutex_lock((pthread_mutex_t *)(DAT_0001f048 + 0x1efa0));
    if (*(char *)(iVar1 + 0x1effc) == '\0') {
      iVar1 = pthread_key_create((pthread_key_t *)(iVar1 + 0x1f000),
                                 (__destr_function *)(DAT_0001f050 + 0x1efe2));
      if (iVar1 != 0) {
        uVar2 = FUN_0001f798(4);
        FUN_0001e128();
                    /* WARNING: Subroutine does not return */
        FUN_0001f804(uVar2,*(undefined4 *)(iVar3 + DAT_0001f058),
                     *(undefined4 *)(iVar3 + DAT_0001f05c));
      }
      *(undefined1 *)((int)&DAT_0001f04c + DAT_0001f054) = 1;
    }
    __pointer = (void *)FUN_0001ef44();
    iVar1 = pthread_setspecific(*(pthread_key_t *)(&UNK_0001f018 + DAT_0001f04c),__pointer);
    if (iVar1 != 0) {
      if (iVar1 != 0xc) {
                    /* WARNING: Subroutine does not return */
        abort();
      }
      uVar2 = FUN_0001f798(4);
      FUN_0001e128();
                    /* WARNING: Subroutine does not return */
      FUN_0001f804(uVar2,*(undefined4 *)(iVar3 + DAT_0001f058),*(undefined4 *)(iVar3 + DAT_0001f05c)
                  );
    }
    pthread_mutex_unlock((pthread_mutex_t *)(DAT_0001f060 + 0x1f014));
  }
  return __pointer;
}


// ===== FUN_0001f068 @ 0001f068 =====

undefined4 * FUN_0001f068(uint param_1,int *param_2,int param_3)

{
  int iVar1;
  int iVar2;
  uint uVar3;
  int iVar4;
  undefined4 *puVar5;
  pthread_mutex_t *__mutex;
  pthread_mutex_t *__mutex_00;
  uint uVar6;
  
  iVar4 = DAT_0001f11c;
  iVar1 = DAT_0001f118;
  __mutex_00 = (pthread_mutex_t *)(DAT_0001f118 + 0x1f080);
  __mutex = (pthread_mutex_t *)(DAT_0001f11c + 0x1f082);
  do {
    pthread_mutex_lock(__mutex_00);
    puVar5 = *(undefined4 **)(iVar1 + 0x1f0e4);
    uVar6 = *param_2 * param_1;
    uVar3 = *(int *)(iVar1 + 0x1f0e8) - (int)puVar5;
    if (uVar6 < uVar3 || uVar6 - uVar3 == 0) {
      *(undefined4 **)(iVar1 + 0x1f0e4) = (undefined4 *)(uVar6 + (int)puVar5);
LAB_0001f0e4:
      pthread_mutex_unlock((pthread_mutex_t *)(DAT_0001f120 + 0x1f0ea));
      return puVar5;
    }
    if (param_1 <= uVar3) {
      iVar4 = __udivsi3(uVar3,param_1);
      *param_2 = iVar4;
      *(undefined4 **)(iVar1 + 0x1f0e4) = (undefined4 *)(iVar4 * param_1 + (int)puVar5);
      goto LAB_0001f0e4;
    }
    uVar6 = uVar6 * 2 + (*(int *)(iVar1 + 0x1f0ec) + 7U & 0xfffffff8);
    if (uVar3 != 0) {
      iVar2 = ((uVar3 + 7 >> 3) - 1) * 4;
      *puVar5 = *(undefined4 *)(iVar2 + param_3);
      *(undefined4 *)(iVar2 + param_3) = *(undefined4 *)(iVar1 + 0x1f0e4);
    }
    iVar2 = std::__malloc_alloc::allocate(uVar6);
    *(int *)(iVar4 + 0x1f0e6) = iVar2;
    *(uint *)(iVar4 + 0x1f0ee) = (uVar6 >> 4) + *(int *)(iVar4 + 0x1f0ee);
    *(uint *)(iVar4 + 0x1f0ea) = iVar2 + uVar6;
    pthread_mutex_unlock(__mutex);
  } while( true );
}


// ===== FUN_0001f128 @ 0001f128 =====

void FUN_0001f128(int param_1,int param_2)

{
  int iVar1;
  undefined4 *puVar2;
  undefined4 *puVar3;
  int local_14 [2];
  
  local_14[0] = 0x80;
  iVar1 = FUN_0001f068(param_2,local_14,param_1);
  if (local_14[0] != 1) {
    puVar2 = (undefined4 *)(iVar1 + param_2);
    *(undefined4 **)(((param_2 + 7U >> 3) - 1) * 4 + param_1) = puVar2;
    if (local_14[0] != 2) {
      iVar1 = 1;
      puVar3 = puVar2;
      do {
        puVar2 = (undefined4 *)((int)puVar3 + param_2);
        *puVar3 = puVar2;
        iVar1 = iVar1 + 1;
        puVar3 = puVar2;
      } while (local_14[0] + -1 != iVar1);
    }
    *puVar2 = 0;
  }
  return;
}


// ===== FUN_0001f178 @ 0001f178 =====

undefined4 * FUN_0001f178(uint *param_1)

{
  uint uVar1;
  int iVar2;
  int iVar3;
  undefined4 *puVar4;
  
  uVar1 = *param_1;
  if (uVar1 < 0x81) {
    *param_1 = uVar1 + 7 & 0xfffffff8;
    iVar2 = FUN_0001ef88();
    iVar3 = ((*param_1 + 7 >> 3) - 1) * 4;
    puVar4 = *(undefined4 **)(iVar3 + iVar2);
    if (puVar4 == (undefined4 *)0x0) {
      puVar4 = (undefined4 *)FUN_0001f128();
    }
    else {
      *(undefined4 *)(iVar3 + iVar2) = *puVar4;
    }
  }
  else {
    puVar4 = (undefined4 *)std::__malloc_alloc::allocate(uVar1);
  }
  return puVar4;
}


// ===== FUN_0001f1b4 @ 0001f1b4 =====

void FUN_0001f1b4(undefined4 *param_1,uint param_2)

{
  int iVar1;
  int iVar2;
  
  if (param_2 < 0x81) {
    iVar1 = FUN_0001ef88();
    iVar2 = ((param_2 + 7 >> 3) - 1) * 4;
    *param_1 = *(undefined4 *)(iVar2 + iVar1);
    *(undefined4 **)(iVar2 + iVar1) = param_1;
  }
  else {
    free(param_1);
  }
  return;
}


// ===== FUN_0001f1d8 @ 0001f1d8 =====

undefined4 * FUN_0001f1d8(uint *param_1,int param_2)

{
  uint uVar1;
  int iVar2;
  undefined4 *puVar3;
  
  uVar1 = *param_1;
  if (uVar1 < 0x81) {
    *param_1 = uVar1 + 7 & 0xfffffff8;
    pthread_mutex_lock((pthread_mutex_t *)(param_2 + 0x44));
    iVar2 = ((*param_1 + 7 >> 3) - 1) * 4;
    puVar3 = *(undefined4 **)(iVar2 + param_2);
    if (puVar3 == (undefined4 *)0x0) {
      puVar3 = (undefined4 *)FUN_0001f128(param_2);
    }
    else {
      *(undefined4 *)(iVar2 + param_2) = *puVar3;
    }
    pthread_mutex_unlock((pthread_mutex_t *)(param_2 + 0x44));
  }
  else {
    puVar3 = (undefined4 *)std::__malloc_alloc::allocate(uVar1);
  }
  return puVar3;
}


// ===== FUN_0001f230 @ 0001f230 =====

void FUN_0001f230(undefined4 *param_1,uint param_2,int param_3)

{
  int iVar1;
  
  if (param_2 < 0x81) {
    iVar1 = ((param_2 + 7 >> 3) - 1) * 4;
    pthread_mutex_lock((pthread_mutex_t *)(param_3 + 0x44));
    *param_1 = *(undefined4 *)(iVar1 + param_3);
    *(undefined4 **)(iVar1 + param_3) = param_1;
    pthread_mutex_unlock((pthread_mutex_t *)(param_3 + 0x44));
  }
  else {
    free(param_1);
  }
  return;
}


// ===== FUN_0001f264 @ 0001f264 =====

void * FUN_0001f264(void *param_1,uint param_2,size_t *param_3)

{
  void *__dest;
  size_t __size;
  uint __n;
  
  __size = *param_3;
  if ((param_2 < 0x81) || (__size < 0x81)) {
    __dest = param_1;
    if ((param_2 + 7 & 0xfffffff8) != (__size + 7 & 0xfffffff8)) {
      __dest = (void *)FUN_0001f178(param_3);
      __n = *param_3;
      if (param_2 < *param_3) {
        __n = param_2;
      }
      memcpy(__dest,param_1,__n);
      FUN_0001f1b4(param_1,param_2);
    }
  }
  else {
    __dest = realloc(param_1,__size);
  }
  return __dest;
}


// ===== allocate @ 0001f2b4 =====

/* std::priv::_Pthread_alloc::allocate(unsigned int&) */

void std::priv::_Pthread_alloc::allocate(uint *param_1)

{
  FUN_0001f178();
  return;
}


// ===== deallocate @ 0001f2bc =====

/* std::priv::_Pthread_alloc::deallocate(void*, unsigned int) */

void std::priv::_Pthread_alloc::deallocate(void *param_1,uint param_2)

{
  FUN_0001f1b4();
  return;
}


// ===== allocate @ 0001f2c4 =====

/* std::priv::_Pthread_alloc::allocate(unsigned int&, std::priv::_Pthread_alloc_per_thread_state*)
    */

void std::priv::_Pthread_alloc::allocate(uint *param_1,_Pthread_alloc_per_thread_state *param_2)

{
  FUN_0001f1d8();
  return;
}


// ===== deallocate @ 0001f2cc =====

/* std::priv::_Pthread_alloc::deallocate(void*, unsigned int,
   std::priv::_Pthread_alloc_per_thread_state*) */

void std::priv::_Pthread_alloc::deallocate
               (void *param_1,uint param_2,_Pthread_alloc_per_thread_state *param_3)

{
  FUN_0001f230();
  return;
}


// ===== reallocate @ 0001f2d4 =====

/* std::priv::_Pthread_alloc::reallocate(void*, unsigned int, unsigned int&) */

void std::priv::_Pthread_alloc::reallocate(void *param_1,uint param_2,uint *param_3)

{
  FUN_0001f264();
  return;
}


// ===== _S_get_per_thread_state @ 0001f2dc =====

/* std::priv::_Pthread_alloc::_S_get_per_thread_state() */

void std::priv::_Pthread_alloc::_S_get_per_thread_state(void)

{
  FUN_0001ef88();
  return;
}


// ===== FUN_0001f2e4 @ 0001f2e4 =====

pthread_mutex_t * FUN_0001f2e4(pthread_mutex_t *param_1)

{
  pthread_mutex_destroy(param_1);
  return param_1;
}


// ===== _INIT_5 @ 0001f2f0 =====

void _INIT_5(void)

{
  pthread_mutex_t *__mutex;
  
  __mutex = (pthread_mutex_t *)(DAT_0001f314 + 0x1f302);
  pthread_mutex_init(__mutex,(pthread_mutexattr_t *)0x0);
  __aeabi_atexit(__mutex,DAT_0001f31c + 0x1f30a,*(undefined4 *)(DAT_0001f318 + 0x1f308));
  return;
}


// ===== __cxa_type_match @ 0001f320 =====

undefined4 __cxa_type_match(int param_1,int *param_2,undefined4 param_3,int *param_4)

{
  int iVar1;
  int iVar2;
  undefined4 uVar3;
  int local_1c;
  
  local_1c = param_1 + 0x58;
  iVar2 = *(int *)(param_1 + -0x34);
  uVar3 = 1;
  if ((iVar2 != 0) &&
     (iVar1 = FUN_0001fbec(iVar2,*(undefined4 *)(DAT_0001f388 + 0x1f346),
                           *(undefined4 *)(DAT_0001f38c + 0x1f348),0), iVar1 != 0)) {
    local_1c = *(int *)(param_1 + 0x58);
    uVar3 = 2;
  }
  if (((param_2 == (int *)0x0) || (iVar2 == 0)) ||
     (iVar2 = (**(code **)(*param_2 + 8))(param_2,iVar2,&local_1c), iVar2 == 0)) {
    uVar3 = 0;
  }
  else {
    *param_4 = local_1c;
  }
  return uVar3;
}


// ===== __cxa_begin_cleanup @ 0001f390 =====

undefined4 __cxa_begin_cleanup(int *param_1)

{
  int iVar1;
  int iVar2;
  
  iVar1 = FUN_0001f72c();
  if ((*param_1 == DAT_0001f3c4) && (param_1[1] == DAT_0001f3c8)) {
    iVar2 = param_1[-6];
    param_1[-6] = iVar2 + 1;
    if (iVar2 + 1 == 1) {
      param_1[-7] = *(int *)(iVar1 + 8);
      *(int **)(iVar1 + 8) = param_1 + -0xe;
    }
  }
  else {
    *(int **)(iVar1 + 8) = param_1 + -0xe;
  }
  return 1;
}


// ===== FUN_0001f3cc @ 0001f3cc =====

int FUN_0001f3cc(void)

{
  int iVar1;
  int iVar2;
  int iVar3;
  
  iVar1 = FUN_0001f72c();
  iVar3 = *(int *)(iVar1 + 8);
  if (iVar3 == 0) {
    FUN_0001e504();
  }
  if ((*(int *)(iVar3 + 0x38) == DAT_0001f40c) && (*(int *)(iVar3 + 0x3c) == DAT_0001f410)) {
    iVar2 = *(int *)(iVar3 + 0x20) + -1;
    *(int *)(iVar3 + 0x20) = iVar2;
    if (iVar2 == 0) {
      *(undefined4 *)(iVar1 + 8) = *(undefined4 *)(iVar3 + 0x1c);
      *(undefined4 *)(iVar3 + 0x1c) = 0;
    }
  }
  else {
    *(undefined4 *)(iVar1 + 8) = 0;
  }
  return iVar3 + 0x38;
}


// ===== __cxa_call_unexpected @ 0001f414 =====

void __cxa_call_unexpected(int *param_1)

{
  if ((*param_1 == DAT_0001f524) && (param_1[1] == DAT_0001f528)) {
    FUN_0001f874();
    (*(code *)param_1[-0xb])();
    FUN_0001e504();
    return;
  }
  FUN_0001f874(param_1);
  FUN_0001e600();
  return;
}


// ===== __cxa_end_cleanup @ 0001f534 =====

void __cxa_end_cleanup(undefined4 param_1,undefined4 param_2,undefined4 param_3,undefined4 param_4)

{
  undefined4 uVar1;
  
  uVar1 = FUN_0001f3cc();
                    /* WARNING: Subroutine does not return */
  ___Unwind_Resume(uVar1,param_2,param_3,param_4);
}


// ===== FUN_0001f544 @ 0001f544 =====

int * FUN_0001f544(int *param_1)

{
  *param_1 = DAT_0001f558 + 0x1f556;
  FUN_0001f668();
  return param_1;
}


// ===== FUN_0001f55c @ 0001f55c =====

void * FUN_0001f55c(void *param_1)

{
  FUN_0001f544();
  operator_delete(param_1);
  return param_1;
}


// ===== FUN_0001f570 @ 0001f570 =====

bool FUN_0001f570(undefined4 param_1,undefined4 param_2,undefined4 *param_3,undefined4 *param_4)

{
  int iVar1;
  undefined4 uVar2;
  
  iVar1 = FUN_00020264();
  if (iVar1 != 0) {
    param_4[1] = param_2;
    uVar2 = *param_3;
    *param_4 = 1;
    param_4[2] = uVar2;
    *(undefined1 *)(param_4 + 4) = 1;
  }
  return iVar1 != 0;
}


// ===== FUN_0001f59c @ 0001f59c =====

undefined4 * FUN_0001f59c(undefined4 *param_1,int param_2)

{
  int iVar1;
  
  *param_1 = 0;
  param_1[1] = 0;
  param_1[2] = 0;
  param_1[3] = 0;
  *(undefined1 *)(param_1 + 4) = 1;
  if ((param_2 != 0) &&
     (iVar1 = FUN_0001fbec(param_2,DAT_0001f5d4 + 0x1f5d6,*(undefined4 *)(DAT_0001f5d8 + 0x1f5be),0)
     , iVar1 != 0)) {
    param_1[3] = *(undefined4 *)(iVar1 + 8);
  }
  return param_1;
}


// ===== FUN_0001f5dc @ 0001f5dc =====

undefined4 FUN_0001f5dc(undefined4 param_1,int param_2,undefined4 *param_3)

{
  int iVar1;
  int *piVar2;
  undefined4 uVar3;
  int local_2c [2];
  undefined4 local_24;
  
  iVar1 = FUN_00020264();
  uVar3 = 1;
  if (((iVar1 == 0) && (uVar3 = 0, param_2 != 0)) &&
     (piVar2 = (int *)FUN_0001fbec(param_2,*(undefined4 *)(DAT_0001f63c + 0x1f5fe),
                                   DAT_0001f640 + 0x1f61c,0), piVar2 != (int *)0x0)) {
    FUN_0001f59c(local_2c,param_1);
    (**(code **)(*piVar2 + 0x10))(piVar2,param_1,param_3,local_2c);
    if (local_2c[0] == 1) {
      *param_3 = local_24;
      uVar3 = 1;
    }
  }
  return uVar3;
}


// ===== FUN_0001f650 @ 0001f650 =====

undefined4 FUN_0001f650(undefined4 param_1)

{
  pthread_key_delete(*(pthread_key_t *)(DAT_0001f664 + 0x1f65a));
  return param_1;
}


// ===== FUN_0001f668 @ 0001f668 =====

int * FUN_0001f668(int *param_1)

{
  *param_1 = DAT_0001f67c + 0x1f67a;
  FUN_0002023c();
  return param_1;
}


// ===== FUN_0001f680 @ 0001f680 =====

void * FUN_0001f680(void *param_1)

{
  FUN_0001f668();
  operator_delete(param_1);
  return param_1;
}


// ===== FUN_0001f694 @ 0001f694 =====

void FUN_0001f694(int param_1)

{
  int *__pointer;
  undefined4 uVar1;
  int iVar2;
  
  __pointer = (int *)pthread_getspecific(*(pthread_key_t *)(DAT_0001f710 + 0x1f69e));
  if (__pointer == (int *)0x0) {
    __pointer = (int *)malloc(0x18);
    if (__pointer == (int *)0x0) {
      FUN_0002015c(DAT_0001f718 + 0x1f70c);
    }
    *__pointer = 0;
    __pointer[1] = 0;
    __pointer[2] = 0;
    __pointer[3] = 0;
    __pointer[4] = 0;
    __pointer[5] = 0;
    pthread_setspecific(*(pthread_key_t *)(DAT_0001f714 + 0x1f6f8),__pointer);
  }
  iVar2 = *__pointer;
  *(int *)(param_1 + 0xc) = iVar2;
  if (iVar2 == 0) {
    uVar1 = FUN_0001e5e4();
    *(undefined4 *)(param_1 + 0xc) = uVar1;
  }
  iVar2 = __pointer[1];
  *(int *)(param_1 + 0x10) = iVar2;
  if (iVar2 == 0) {
    uVar1 = FUN_0001e5c8();
    *(undefined4 *)(param_1 + 0x10) = uVar1;
  }
  __pointer[4] = __pointer[4] + 1;
  ___Unwind_RaiseException(param_1 + 0x38);
  FUN_0001fc98(param_1 + 0x38);
  return;
}


// ===== FUN_0001f72c @ 0001f72c =====

undefined4 * FUN_0001f72c(void)

{
  undefined4 *__pointer;
  
  __pointer = (undefined4 *)pthread_getspecific(*(pthread_key_t *)(DAT_0001f778 + 0x1f734));
  if (__pointer == (undefined4 *)0x0) {
    __pointer = (undefined4 *)malloc(0x18);
    if (__pointer == (undefined4 *)0x0) {
      FUN_0002015c(DAT_0001f780 + 0x1f772);
    }
    *__pointer = 0;
    __pointer[1] = 0;
    __pointer[2] = 0;
    __pointer[3] = 0;
    __pointer[4] = 0;
    __pointer[5] = 0;
    pthread_setspecific(*(pthread_key_t *)(DAT_0001f77c + 0x1f766),__pointer);
  }
  return __pointer + 3;
}


// ===== FUN_0001f798 @ 0001f798 =====

int FUN_0001f798(int param_1)

{
  void *__s;
  
  __s = malloc(param_1 + 0x90);
  if (__s == (void *)0x0) {
    FUN_0002015c(DAT_0001f7c0 + 0x1f7ba);
  }
  memset(__s,0,0x90);
  return (int)__s + 0x90;
}


// ===== FUN_0001f7c4 @ 0001f7c4 =====

void FUN_0001f7c4(int param_1)

{
  if (*(code **)(param_1 + -0x88) != (code *)0x0) {
    (**(code **)(param_1 + -0x88))();
  }
  free((void *)(param_1 + -0x90));
  return;
}


// ===== FUN_0001f804 @ 0001f804 =====

void FUN_0001f804(int param_1,undefined4 param_2,undefined4 param_3)

{
  undefined4 uVar1;
  undefined4 uVar2;
  
  *(undefined4 *)(param_1 + -0x88) = param_3;
  uVar2 = DAT_0001f824;
  uVar1 = DAT_0001f820;
  *(undefined4 *)(param_1 + -0x8c) = param_2;
  *(undefined4 *)(param_1 + -0x58) = uVar1;
  *(undefined4 *)(param_1 + -0x54) = uVar2;
  *(int *)(param_1 + -0x50) = DAT_0001f828 + 0x1f81a;
  FUN_0001f694();
  return;
}


// ===== FUN_0001f874 @ 0001f874 =====

int FUN_0001f874(int *param_1)

{
  int *piVar1;
  int iVar2;
  int *piVar3;
  
  piVar1 = (int *)FUN_0001f72c();
  if ((*param_1 != DAT_0001f8c8) || (param_1[1] != DAT_0001f8d0)) {
    piVar3 = (int *)0x0;
    if (*piVar1 == 0) goto LAB_0001f89c;
    FUN_0002015c(DAT_0001f8cc + 0x1f898);
  }
  piVar3 = (int *)*piVar1;
LAB_0001f89c:
  iVar2 = param_1[-8];
  if (iVar2 < 0) {
    iVar2 = -iVar2;
  }
  param_1[-8] = iVar2 + 1;
  if (param_1 + -0xe != piVar3) {
    param_1[-9] = (int)piVar3;
    *piVar1 = (int)(param_1 + -0xe);
  }
  iVar2 = param_1[-1];
  piVar1[1] = piVar1[1] + -1;
  return iVar2;
}


// ===== _INIT_6 @ 0001f9b8 =====

void _INIT_6(void)

{
  int iVar1;
  
  iVar1 = pthread_key_create((pthread_key_t *)(DAT_0001f9e8 + 0x1f9c2),
                             (__destr_function *)(DAT_0001f9ec + 0x1f9c4));
  if (iVar1 != 0) {
    FUN_0002015c(DAT_0001f9f0 + 0x1f9d0);
  }
  __aeabi_atexit(DAT_0001f9f4 + 0x1f9e0,DAT_0001f9fc + 0x1f9e2,
                 *(undefined4 *)(DAT_0001f9f8 + 0x1f9de));
  return;
}


// ===== FUN_0001fa00 @ 0001fa00 =====

int * FUN_0001fa00(int *param_1,int *param_2,int *param_3,undefined4 param_4)

{
  int iVar1;
  int iVar2;
  int *piVar3;
  uint uVar4;
  uint uVar5;
  uint uVar6;
  int *piVar7;
  int *piVar8;
  int *piVar9;
  
  while( true ) {
    iVar1 = FUN_00020264(param_2,param_4);
    if (iVar1 != 0) {
      if (param_3 == param_1) {
        return param_1;
      }
      return (int *)((uint)param_1 & -(uint)(param_3 == (int *)0x0));
    }
    iVar1 = (**(code **)(*param_2 + 0xc))(param_2);
    if (iVar1 != 1) break;
    param_2 = (int *)param_2[2];
  }
  if (iVar1 != 2) {
    if (iVar1 == 0) {
      return (int *)0x0;
    }
    __assert2(DAT_0001fadc + 0x1fa52,0xad,DAT_0001fae0 + 0x1fa54,DAT_0001fae4 + 0x1fa56);
    return (int *)0x0;
  }
  iVar1 = *param_1;
  uVar4 = param_2[3];
  if (uVar4 != 0) {
    uVar6 = 0;
    piVar7 = param_2;
    piVar8 = (int *)0x0;
    do {
      uVar5 = param_2[(uVar6 + 2) * 2 + 1];
      piVar9 = piVar8;
      if ((uVar5 & 2) != 0) {
        iVar2 = (int)uVar5 >> 8;
        if ((uVar5 & 1) != 0) {
          iVar2 = *(int *)(iVar1 + iVar2);
        }
        piVar3 = (int *)FUN_0001fa00(iVar2 + (int)param_1,piVar7[4],param_3,param_4);
        if (piVar3 == (int *)0xffffffff) {
          return (int *)0xffffffff;
        }
        if (((piVar3 != (int *)0x0) && (piVar9 = piVar3, piVar8 != (int *)0x0)) &&
           (piVar9 = piVar8, piVar8 != piVar3)) {
          return (int *)0xffffffff;
        }
        uVar4 = param_2[3];
      }
      uVar6 = uVar6 + 1;
      piVar7 = piVar7 + 2;
      piVar8 = piVar9;
      if (uVar4 <= uVar6) {
        return piVar9;
      }
    } while( true );
  }
  return (int *)0x0;
}


// ===== FUN_0001fae8 @ 0001fae8 =====

void FUN_0001fae8(int *param_1,int *param_2,undefined4 *param_3)

{
  int iVar1;
  int iVar2;
  undefined4 uVar3;
  uint uVar4;
  uint uVar5;
  int *piVar6;
  uint uVar7;
  
  uVar3 = param_3[4];
  iVar1 = FUN_00020264(param_2,param_3[2]);
  if (iVar1 != 0) {
    param_3[4] = param_1;
  }
  if (((param_1 == (int *)*param_3) && (param_3[4] != 0)) &&
     (iVar1 = FUN_00020264(param_2,param_3[1]), iVar1 != 0)) {
    if (param_3[5] == 0) {
      param_3[5] = param_3[4];
    }
    else if (param_3[5] != param_3[4]) {
      param_3[5] = 0xffffffff;
    }
    param_3[4] = uVar3;
  }
  else {
    iVar1 = (**(code **)(*param_2 + 0xc))(param_2);
    if (iVar1 == 1) {
      FUN_0001fae8(param_1,param_2[2],param_3);
    }
    else if (iVar1 == 2) {
      uVar4 = param_2[3];
      iVar1 = *param_1;
      if (uVar4 != 0) {
        uVar7 = 0;
        piVar6 = param_2;
        do {
          uVar5 = param_2[(uVar7 + 2) * 2 + 1];
          if ((uVar5 & 2) != 0) {
            iVar2 = (int)uVar5 >> 8;
            if ((uVar5 & 1) != 0) {
              iVar2 = *(int *)(iVar1 + iVar2);
            }
            FUN_0001fae8(iVar2 + (int)param_1,piVar6[4],param_3);
            if (param_3[5] == -1) break;
            uVar4 = param_2[3];
          }
          uVar7 = uVar7 + 1;
          piVar6 = piVar6 + 2;
        } while (uVar7 < uVar4);
      }
    }
    else if (iVar1 != 0) {
      __assert2(DAT_0001fbe0 + 0x1fb36,DAT_0001fbe8,DAT_0001fbdc + 0x1fb4c,DAT_0001fbe4 + 0x1fb3a);
    }
    param_3[4] = uVar3;
  }
  return;
}


// ===== FUN_0001fbec @ 0001fbec =====

uint FUN_0001fbec(int *param_1,undefined4 param_2,undefined4 param_3,int param_4)

{
  uint uVar1;
  uint uVar2;
  undefined4 uVar3;
  int *piVar4;
  int *local_38;
  undefined4 local_34;
  undefined4 local_30;
  int local_2c;
  undefined4 local_28;
  uint local_24;
  
  piVar4 = (int *)((int)param_1 + *(int *)(*param_1 + -8));
  uVar3 = *(undefined4 *)(*piVar4 + -4);
  uVar1 = FUN_0001fa00(piVar4,uVar3,0,param_3);
  if (uVar1 == 0) {
    return 0;
  }
  if (param_4 != -2) {
    if ((uVar1 != 0xffffffff) && (-1 < param_4)) {
      return (int)param_1 - param_4;
    }
    local_28 = 0;
    local_24 = 0;
    local_38 = param_1;
    local_34 = param_2;
    local_30 = param_3;
    local_2c = param_4;
    if (uVar1 != 0xffffffff) {
      FUN_0001fae8(uVar1,param_3,&local_38);
    }
    else {
      FUN_0001fae8(piVar4,uVar3,&local_38);
    }
    if (local_24 - 1 < 0xfffffffe) {
      return local_24;
    }
  }
  uVar2 = 0;
  if (uVar1 != 0xffffffff) {
    piVar4 = (int *)FUN_0001fa00(piVar4,uVar3,param_1,param_2);
    uVar2 = -(uint)(param_1 == piVar4) & uVar1;
  }
  return uVar2;
}


// ===== FUN_0001fc98 @ 0001fc98 =====

void FUN_0001fc98(void)

{
  FUN_0001f874();
  FUN_0001e504();
  return;
}


// ===== FUN_0001fcb0 @ 0001fcb0 =====

undefined4
FUN_0001fcb0(int param_1,undefined4 param_2,int param_3,undefined4 param_4,undefined4 param_5)

{
  undefined4 uVar1;
  int iVar2;
  int *piVar3;
  
  if (param_3 == 0) {
    FUN_0001fc98(param_5);
  }
  piVar3 = (int *)(param_3 + param_1 * -4);
  iVar2 = *piVar3;
  uVar1 = 0;
  if (iVar2 != 0) {
    uVar1 = *(undefined4 *)((int)piVar3 + iVar2);
  }
  return uVar1;
}


// ===== FUN_0001fcd0 @ 0001fcd0 =====

undefined4
FUN_0001fcd0(uint param_1,undefined4 param_2,int param_3,undefined4 param_4,undefined4 param_5,
            undefined4 param_6,undefined4 param_7)

{
  int *piVar1;
  int iVar2;
  int *piVar3;
  undefined4 local_1c [2];
  
  if (param_3 == 0) {
    FUN_0001fc98(param_7);
  }
  piVar3 = (int *)(param_3 + ~param_1 * 4);
  do {
    if (*piVar3 == 0) {
      return 1;
    }
    piVar1 = *(int **)((int)piVar3 + *piVar3);
    local_1c[0] = param_6;
    piVar3 = piVar3 + 1;
    iVar2 = (**(code **)(*piVar1 + 8))(piVar1,param_5,local_1c);
  } while (iVar2 == 0);
  return 0;
}


// ===== FUN_0001fd18 @ 0001fd18 =====

void FUN_0001fd18(int *param_1,uint param_2,int param_3,int param_4,undefined4 param_5)

{
  char cVar1;
  char cVar2;
  int iVar3;
  char *pcVar4;
  uint uVar5;
  int iVar6;
  int iVar7;
  int *piVar8;
  int iVar9;
  uint uVar10;
  int *piVar11;
  uint uVar12;
  int local_58;
  char *local_54;
  char *local_40;
  char *local_3c;
  char *local_38;
  int *local_34;
  char *local_30;
  uint local_2c [2];
  
  *param_1 = 0;
  param_1[1] = 0;
  param_1[2] = 0;
  param_1[3] = 0;
  param_1[4] = 0;
  param_1[5] = 0;
  param_1[6] = 3;
  uVar10 = param_2 & 1;
  if (uVar10 == 0) {
    if ((param_2 & 2) == 0) {
      return;
    }
    if ((param_2 & 0xc) == 0xc) {
      param_1[6] = 2;
      return;
    }
  }
  else if ((param_2 & 0xe) != 0) {
    return;
  }
  local_40 = (char *)_Unwind_GetLanguageSpecificData(param_5);
  if (local_40 == (char *)0x0) {
    param_1[6] = 8;
  }
  else {
    param_1[3] = (int)local_40;
    _Unwind_VRS_Get(param_5,0,0xf,0,local_2c);
    iVar3 = _Unwind_GetRegionStart(param_5);
    cVar1 = *local_40;
    local_40 = local_40 + 1;
    uVar12 = ((local_2c[0] & 0xfffffffe) - 1) - iVar3;
    local_58 = FUN_000204cc(&local_40,cVar1);
    if (local_58 == 0) {
      local_58 = iVar3;
    }
    cVar1 = *local_40;
    local_40 = local_40 + 1;
    local_54 = (char *)0x0;
    if (cVar1 != -1) {
      iVar3 = FUN_00020474(&local_40);
      local_54 = local_40 + iVar3;
    }
    cVar2 = *local_40;
    local_40 = local_40 + 1;
    iVar3 = FUN_00020474(&local_40);
    pcVar4 = local_40 + iVar3;
    local_3c = local_40;
    do {
      while( true ) {
        if (pcVar4 <= local_3c) {
          FUN_0001fc98(param_4);
          return;
        }
        uVar5 = FUN_000204cc(&local_3c,cVar2);
        iVar3 = FUN_000204cc(&local_3c,cVar2);
        iVar6 = FUN_000204cc(&local_3c,cVar2);
        iVar7 = FUN_00020474(&local_3c);
        if (uVar5 <= uVar12) break;
        FUN_0001fc98(param_4);
      }
    } while (iVar3 + uVar5 <= uVar12);
    if (iVar6 != 0) {
      local_58 = local_58 + iVar6;
      if (iVar7 != 0) {
        piVar11 = (int *)(param_4 + 0x58);
        pcVar4 = pcVar4 + iVar7 + -1;
        do {
          local_38 = pcVar4;
          iVar3 = FUN_00020498(&local_38);
          iVar6 = iVar3 >> 0x1f;
          if ((iVar3 < 0) || (iVar3 == 0)) {
            if (iVar3 == 0) {
              if ((param_2 & 6) == 2) {
                *param_1 = 0;
                param_1[1] = 0;
                param_1[2] = (int)pcVar4;
                param_1[4] = local_58;
                param_1[5] = param_4 + 0x58;
                param_1[6] = 6;
                return;
              }
            }
            else {
              if (param_3 == 0) {
                if ((param_2 & 5) != 0) {
                  param_1[4] = local_58;
                  *param_1 = iVar3;
                  param_1[5] = param_4 + 0x58;
                  param_1[1] = iVar6;
                  param_1[2] = (int)pcVar4;
                  param_1[6] = 6;
                  return;
                }
              }
              else {
                iVar7 = *(int *)(param_4 + -0x34);
                if ((piVar11 == (int *)0x0) || (iVar7 == 0)) {
                  FUN_0001fc98(param_4);
                }
                iVar7 = FUN_0001fcd0(iVar3,iVar6,local_54,cVar1,iVar7,piVar11,param_4);
                if (iVar7 == 0) goto LAB_0001feee;
                if (uVar10 != 0) {
                  param_1[4] = local_58;
                  *param_1 = iVar3;
                  param_1[1] = iVar6;
                  param_1[2] = (int)pcVar4;
                  param_1[5] = (int)piVar11;
                  param_1[6] = 6;
                  return;
                }
              }
joined_r0x0001ffac:
              if (-1 < (int)(param_2 << 0x1c)) {
                FUN_0001fc98(param_4);
              }
            }
          }
          else {
            piVar8 = (int *)FUN_0001fcb0(iVar3,0,local_54,cVar1,param_4);
            if (piVar8 == (int *)0x0) {
              if ((param_2 & 5) != 0) {
                param_1[5] = param_4 + 0x58;
                *param_1 = iVar3;
                param_1[1] = 0;
                param_1[2] = (int)pcVar4;
                param_1[4] = local_58;
                param_1[6] = 6;
                return;
              }
              goto joined_r0x0001ffac;
            }
            if (param_3 != 0) {
              iVar7 = *(int *)(param_4 + -0x34);
              local_34 = piVar11;
              if ((piVar11 == (int *)0x0) || (iVar7 == 0)) {
                FUN_0001fc98(param_4);
              }
              if ((iVar7 != 0) &&
                 (iVar9 = FUN_0001fbec(iVar7,*(undefined4 *)(DAT_0002003c + 0x1feba),
                                       *(undefined4 *)(DAT_00020040 + 0x1febc),0), iVar9 != 0)) {
                local_34 = (int *)*local_34;
              }
              iVar7 = (**(code **)(*piVar8 + 8))(piVar8,iVar7,&local_34);
              if (iVar7 != 0) {
                if (uVar10 != 0) {
                  param_1[5] = (int)local_34;
                  *param_1 = iVar3;
                  param_1[1] = iVar6;
                  param_1[2] = (int)pcVar4;
                  param_1[4] = local_58;
                  param_1[6] = 6;
                  return;
                }
                goto joined_r0x0001ffac;
              }
            }
          }
LAB_0001feee:
          local_30 = local_38;
          iVar3 = FUN_00020498(&local_30);
          if (iVar3 == 0) {
            param_1[6] = 8;
            return;
          }
          pcVar4 = local_38 + iVar3;
        } while( true );
      }
      if ((param_2 & 6) == 2) {
        *param_1 = 0;
        param_1[1] = 0;
        param_1[4] = local_58;
        param_1[6] = 6;
        return;
      }
    }
    param_1[6] = 8;
  }
  return;
}


// ===== FUN_00020044 @ 00020044 =====

void FUN_00020044(uint param_1,undefined4 param_2,uint *param_3)

{
  uint uVar1;
  uint local_14;
  
  local_14 = param_1;
  _Unwind_VRS_Set(param_2,0,0,0,&local_14);
  local_14 = *param_3;
  _Unwind_VRS_Set(param_2,0,1,0,&local_14);
  uVar1 = param_3[4];
  _Unwind_VRS_Get(param_2,0,0xf,0,&local_14);
  local_14 = uVar1 | local_14 & 1;
  _Unwind_VRS_Set(param_2,0,0xf,0,&local_14);
  return;
}


// ===== FUN_0002009c @ 0002009c =====

int FUN_0002009c(void)

{
  int iVar1;
  
  iVar1 = __gnu_unwind_frame();
  return 9 - (uint)(iVar1 == 0);
}


// ===== FUN_000200ac @ 000200ac =====

void FUN_000200ac(int param_1,undefined4 param_2,undefined4 *param_3)

{
  undefined4 local_14 [2];
  
  _Unwind_VRS_Get(param_2,0,0xd,0,local_14);
  *(undefined4 *)(param_1 + 0x20) = local_14[0];
  *(undefined4 *)(param_1 + 0x24) = param_3[5];
  *(undefined4 *)(param_1 + 0x28) = *param_3;
  *(undefined4 *)(param_1 + 0x30) = param_3[4];
  return;
}


// ===== FUN_000200d8 @ 000200d8 =====

void FUN_000200d8(int param_1,undefined4 *param_2)

{
  param_2[5] = *(undefined4 *)(param_1 + 0x24);
  *param_2 = *(undefined4 *)(param_1 + 0x28);
  param_2[1] = 0;
  param_2[4] = *(undefined4 *)(param_1 + 0x30);
  return;
}


// ===== FUN_000200ec @ 000200ec =====

void FUN_000200ec(void)

{
  __cxa_begin_cleanup();
  return;
}


// ===== FUN_000200f4 @ 000200f4 =====

void FUN_000200f4(int param_1,undefined4 param_2,uint *param_3)

{
  char cVar1;
  undefined1 *puVar2;
  int iVar3;
  int *piVar4;
  int iVar5;
  int *piVar6;
  char *pcVar7;
  char *local_14;
  
  FUN_000200ec();
  puVar2 = (undefined1 *)_Unwind_GetLanguageSpecificData(param_2);
  local_14 = puVar2 + 1;
  FUN_000204cc(&local_14,*puVar2);
  _Unwind_GetRegionStart(param_2);
  cVar1 = *local_14;
  local_14 = local_14 + 1;
  pcVar7 = (char *)0x0;
  if (cVar1 != -1) {
    iVar3 = FUN_00020474(&local_14);
    pcVar7 = local_14 + iVar3;
  }
  piVar4 = (int *)(pcVar7 + ~*param_3 * 4);
  iVar3 = 0;
  iVar5 = *piVar4;
  piVar6 = piVar4;
  while (iVar5 != 0) {
    piVar6 = piVar6 + 1;
    iVar3 = iVar3 + 1;
    iVar5 = *piVar6;
  }
  *(int *)(param_1 + 0x28) = iVar3;
  *(undefined4 *)(param_1 + 0x30) = 4;
  *(int **)(param_1 + 0x34) = piVar4;
  return;
}


// ===== FUN_0002015c @ 0002015c =====

void FUN_0002015c(undefined4 param_1,undefined4 param_2,undefined4 param_3,undefined4 param_4)

{
  int iVar1;
  code *pcVar2;
  
  fprintf((FILE *)(*(int *)(DAT_000201a4 + 0x20168) + 0xa8),(char *)(DAT_000201a8 + 0x2016c),param_1
          ,param_4,param_4);
  iVar1 = dlopen(DAT_000201ac + 0x2017a,0);
  if (iVar1 != 0) {
    pcVar2 = (code *)dlsym(iVar1,DAT_000201b0 + 0x20188);
    if (pcVar2 != (code *)0x0) {
      (*pcVar2)(7,DAT_000201b4 + 0x20196,param_1);
    }
    dlclose(iVar1);
  }
  FUN_0001e504();
  return;
}


// ===== FUN_000201b8 @ 000201b8 =====

int * FUN_000201b8(int *param_1)

{
  *param_1 = DAT_000201cc + 0x201ca;
  FUN_00020628();
  return param_1;
}


// ===== FUN_000201d0 @ 000201d0 =====

void * FUN_000201d0(void *param_1)

{
  FUN_000201b8();
  operator_delete(param_1);
  return param_1;
}


// ===== FUN_000201e4 @ 000201e4 =====

undefined4 FUN_000201e4(int param_1,int param_2,undefined4 param_3,int param_4,undefined1 *param_5)

{
  int iVar1;
  undefined4 uVar2;
  
  uVar2 = 0;
  if ((param_4 << 0x1f < 0) &&
     (iVar1 = FUN_00020264(*(undefined4 *)(param_1 + 0xc),*(undefined4 *)(DAT_00020230 + 0x201fc)),
     iVar1 != 0)) {
    if ((*(int *)(param_2 + 0xc) == 0) ||
       (iVar1 = FUN_0001fbec(*(int *)(param_2 + 0xc),*(undefined4 *)(DAT_00020234 + 0x20212),
                             *(undefined4 *)(DAT_00020238 + 0x20214),0), iVar1 == 0)) {
      *param_5 = 1;
      uVar2 = 1;
    }
    else {
      *param_5 = 0;
      uVar2 = 1;
    }
  }
  return uVar2;
}


// ===== FUN_0002023c @ 0002023c =====

void FUN_0002023c(int *param_1)

{
  *param_1 = DAT_00020248 + 0x2024a;
  return;
}


// ===== FUN_0002024c @ 0002024c =====

int * FUN_0002024c(int *param_1)

{
  *param_1 = DAT_00020260 + 0x2025e;
  operator_delete(param_1);
  return param_1;
}


// ===== FUN_00020264 @ 00020264 =====

bool FUN_00020264(int param_1,int param_2)

{
  int iVar1;
  
  iVar1 = strcmp(*(char **)(param_1 + 4),*(char **)(param_2 + 4));
  return iVar1 == 0;
}


// ===== FUN_00020274 @ 00020274 =====

byte FUN_00020274(void)

{
  byte bVar1;
  
  bVar1 = FUN_00020264();
  return bVar1 ^ 1;
}


// ===== FUN_00020284 @ 00020284 =====

uint FUN_00020284(int param_1,int param_2)

{
  uint uVar1;
  
  uVar1 = strcmp(*(char **)(param_1 + 4),*(char **)(param_2 + 4));
  return uVar1 >> 0x1f;
}


// ===== FUN_00020294 @ 00020294 =====

int * FUN_00020294(int *param_1)

{
  *param_1 = DAT_000202a8 + 0x202a6;
  FUN_0001f544();
  return param_1;
}


// ===== FUN_000202ac @ 000202ac =====

void * FUN_000202ac(void *param_1)

{
  FUN_00020294();
  operator_delete(param_1);
  return param_1;
}


// ===== FUN_000202c0 @ 000202c0 =====

bool FUN_000202c0(int param_1,undefined4 param_2,undefined4 *param_3,int *param_4)

{
  int iVar1;
  int iVar2;
  uint uVar3;
  int iVar4;
  int iVar5;
  int iVar6;
  bool bVar7;
  int *local_40;
  undefined4 local_3c;
  int local_38;
  int local_34;
  char local_2c;
  
  iVar1 = FUN_0001f570();
  bVar7 = true;
  if (iVar1 == 0) {
    iVar1 = *(int *)(param_1 + 0xc);
    if (iVar1 != 0) {
      iVar2 = DAT_0002044c + 0x202f2;
      iVar6 = 0;
      iVar5 = param_1;
      do {
        FUN_0001f59c(&local_3c,param_1);
        uVar3 = *(uint *)((iVar6 + 2) * 8 + param_1 + 4);
        local_40 = (int *)*param_3;
        if (local_40 != (int *)0x0) {
          iVar4 = (int)uVar3 >> 8;
          if ((uVar3 & 1) != 0) {
            iVar4 = *(int *)(*local_40 + iVar4);
          }
          local_40 = (int *)((int)local_40 + iVar4);
        }
        if ((((int)(uVar3 << 0x1e) < 0) || ((param_4[3] & 1U) != 0)) &&
           (iVar4 = (**(code **)(**(int **)(iVar5 + 0x10) + 0x10))
                              (*(int **)(iVar5 + 0x10),param_2,&local_40,&local_3c), iVar4 != 0)) {
          if (-1 < (int)(uVar3 << 0x1e)) {
            local_3c = 2;
          }
          if ((uVar3 & 1) != 0) {
            local_2c = '\0';
          }
          iVar4 = param_4[1];
          if (iVar4 == 0) {
            if (local_38 != 0) {
              memcpy(param_4,&local_3c,0x11);
              if ((*param_4 == 1) && ((*(uint *)(param_1 + 8) & 1) == 0)) {
                return true;
              }
              goto LAB_000203c2;
            }
LAB_00020412:
            __assert2(DAT_0002045c + 0x2041c,0x6f,DAT_00020460 + 0x20420,DAT_00020464 + 0x20422);
            iVar4 = param_4[1];
          }
          else if (local_38 == 0) goto LAB_00020412;
          iVar4 = FUN_00020274(local_38,iVar4);
          if ((iVar4 != 0) ||
             (((param_4[2] == 0 && (local_34 == 0)) &&
              (((char)param_4[4] != '\0' ||
               ((local_2c != '\0' || (iVar4 = FUN_00020264(param_4[1],local_38), iVar4 != 0))))))))
          {
LAB_00020396:
            *param_4 = 2;
            return true;
          }
          iVar4 = FUN_00020264(param_4[1],local_38);
          if (iVar4 == 0) {
            __assert2(DAT_00020450 + 0x20408,0x8a,DAT_00020454 + 0x2040a,DAT_00020458 + 0x2040c);
          }
          iVar4 = param_4[2];
          if ((iVar4 == 0) || (local_34 == 0)) {
            __assert2(iVar2,0x8f,DAT_00020468 + 0x20432,DAT_0002046c + 0x20434);
            iVar4 = param_4[2];
          }
          if (iVar4 != local_34) goto LAB_00020396;
        }
LAB_000203c2:
        iVar6 = iVar6 + 1;
        iVar5 = iVar5 + 8;
      } while (iVar1 != iVar6);
    }
    bVar7 = *param_4 != 0;
  }
  return bVar7;
}


// ===== FUN_00020474 @ 00020474 =====

uint FUN_00020474(undefined4 *param_1)

{
  byte bVar1;
  uint uVar2;
  uint uVar3;
  byte *pbVar4;
  
  pbVar4 = (byte *)*param_1;
  uVar3 = 0;
  uVar2 = 0;
  do {
    bVar1 = *pbVar4;
    pbVar4 = pbVar4 + 1;
    uVar2 = uVar2 | (bVar1 & 0x7f) << (uVar3 & 0xff);
    uVar3 = uVar3 + 7;
  } while ((int)((uint)bVar1 << 0x18) < 0);
  *param_1 = pbVar4;
  return uVar2;
}


// ===== FUN_00020498 @ 00020498 =====

uint FUN_00020498(undefined4 *param_1)

{
  uint uVar1;
  uint uVar2;
  byte *pbVar3;
  uint uVar4;
  
  pbVar3 = (byte *)*param_1;
  uVar4 = 0;
  uVar1 = 0;
  do {
    uVar2 = (uint)*pbVar3;
    uVar1 = uVar1 | (uVar2 & 0x7f) << (uVar4 & 0xff);
    pbVar3 = pbVar3 + 1;
    uVar4 = uVar4 + 7;
  } while ((int)(uVar2 << 0x18) < 0);
  *param_1 = pbVar3;
  if (((int)(uVar2 << 0x19) < 0) && (uVar4 < 0x20)) {
    uVar1 = uVar1 | -1 << (uVar4 & 0xff);
  }
  return uVar1;
}


// ===== FUN_000204cc @ 000204cc =====

/* WARNING: Function: __gnu_thumb1_case_sqi replaced with injection: switchS8_r0 */
/* WARNING (jumptable): Removing unreachable block (ram,0x000204ea) */
/* WARNING: Removing unreachable block (ram,0x000204ea) */

uint * FUN_000204cc(int *param_1,uint param_2)

{
  ushort *puVar1;
  byte *pbVar2;
  byte *pbVar3;
  ushort uVar4;
  uint *puVar5;
  uint uVar6;
  ushort *local_1c [2];
  
  if (param_2 == 0xff) {
    return (uint *)0x0;
  }
  local_1c[0] = (ushort *)*param_1;
  switch(param_2 & 0xf) {
  case 0:
  case 3:
  case 0xb:
    pbVar2 = (byte *)((int)local_1c[0] + 1);
    puVar1 = local_1c[0] + 1;
    uVar4 = *local_1c[0];
    pbVar3 = (byte *)((int)local_1c[0] + 3);
    local_1c[0] = local_1c[0] + 2;
    puVar5 = (uint *)((uint)*pbVar2 << 8 | (uint)(byte)*puVar1 << 0x10 | (uint)(byte)uVar4 |
                     (uint)*pbVar3 << 0x18);
    break;
  case 1:
    uVar6 = 0;
    puVar5 = (uint *)0x0;
    do {
      uVar4 = *local_1c[0];
      local_1c[0] = (ushort *)((int)local_1c[0] + 1);
      puVar5 = (uint *)((uint)puVar5 | ((byte)uVar4 & 0x7f) << (uVar6 & 0xff));
      uVar6 = uVar6 + 7;
    } while ((int)((uint)(byte)uVar4 << 0x18) < 0);
    break;
  case 2:
    uVar4 = *local_1c[0];
    local_1c[0] = local_1c[0] + 1;
    puVar5 = (uint *)(uint)uVar4;
    break;
  case 4:
    pbVar2 = (byte *)((int)local_1c[0] + 1);
    puVar1 = local_1c[0] + 1;
    uVar4 = *local_1c[0];
    pbVar3 = (byte *)((int)local_1c[0] + 3);
    local_1c[0] = local_1c[0] + 4;
    puVar5 = (uint *)((uint)*pbVar2 << 8 | (uint)(byte)*puVar1 << 0x10 | (uint)(byte)uVar4 |
                     (uint)*pbVar3 << 0x18);
    break;
  default:
    goto switchD_000204ea_caseD_5;
  case 9:
    puVar5 = (uint *)FUN_00020498(local_1c);
    break;
  case 10:
    uVar4 = *local_1c[0];
    local_1c[0] = local_1c[0] + 1;
    puVar5 = (uint *)(int)(short)uVar4;
    break;
  case 0xc:
    pbVar2 = (byte *)((int)local_1c[0] + 1);
    puVar1 = local_1c[0] + 1;
    uVar4 = *local_1c[0];
    pbVar3 = (byte *)((int)local_1c[0] + 3);
    local_1c[0] = local_1c[0] + 4;
    puVar5 = (uint *)((uint)*pbVar2 << 8 | (uint)(byte)*puVar1 << 0x10 | (uint)(byte)uVar4 |
                     (uint)*pbVar3 << 0x18);
  }
  if ((param_2 & 0x70) != 0) {
    if ((param_2 & 0x70) != 0x10) {
switchD_000204ea_caseD_5:
                    /* WARNING: Subroutine does not return */
      abort();
    }
    if (puVar5 == (uint *)0x0) goto LAB_00020522;
    puVar5 = (uint *)(*param_1 + (int)puVar5);
  }
  if ((puVar5 != (uint *)0x0) && (param_2 >> 7 != 0)) {
    puVar5 = (uint *)*puVar5;
  }
LAB_00020522:
  *param_1 = (int)local_1c[0];
  return puVar5;
}


// ===== FUN_000205bc @ 000205bc =====

int * FUN_000205bc(int *param_1)

{
  *param_1 = DAT_000205d0 + 0x205ce;
  FUN_0001f668();
  return param_1;
}


// ===== FUN_000205d4 @ 000205d4 =====

void * FUN_000205d4(void *param_1)

{
  FUN_000205bc();
  operator_delete(param_1);
  return param_1;
}


// ===== FUN_000205f0 @ 000205f0 =====

int * FUN_000205f0(int *param_1)

{
  *param_1 = DAT_00020604 + 0x20602;
  FUN_0001f668();
  return param_1;
}


// ===== FUN_00020608 @ 00020608 =====

void * FUN_00020608(void *param_1)

{
  FUN_000205f0();
  operator_delete(param_1);
  return param_1;
}


// ===== FUN_0002061c @ 0002061c =====

void FUN_0002061c(int *param_1)

{
  (**(code **)(*param_1 + 0xc))();
  return;
}


// ===== FUN_00020628 @ 00020628 =====

int * FUN_00020628(int *param_1)

{
  *param_1 = DAT_0002063c + 0x2063a;
  FUN_0001f668();
  return param_1;
}


// ===== FUN_00020640 @ 00020640 =====

void * FUN_00020640(void *param_1)

{
  FUN_00020628();
  operator_delete(param_1);
  return param_1;
}


// ===== FUN_00020654 @ 00020654 =====

uint FUN_00020654(int *param_1,int param_2,undefined4 param_3,undefined4 param_4)

{
  int iVar1;
  int *piVar2;
  uint uVar3;
  int *piVar4;
  byte local_19 [5];
  
  iVar1 = (**(code **)(*param_1 + 0x10))(param_1,param_2,param_3,param_4,local_19);
  if (iVar1 == 0) {
    piVar4 = (int *)param_1[3];
    if ((piVar4 == (int *)0x0) ||
       (piVar2 = (int *)FUN_0001fbec(piVar4,*(undefined4 *)(DAT_000206b8 + 0x20684),
                                     DAT_000206bc + 0x206a2,0), piVar2 == (int *)0x0)) {
      uVar3 = (**(code **)(*piVar4 + 8))(piVar4,*(undefined4 *)(param_2 + 0xc),param_3);
    }
    else {
      uVar3 = (**(code **)(*piVar2 + 0xc))(piVar2,*(undefined4 *)(param_2 + 0xc),param_3,param_4);
    }
  }
  else {
    uVar3 = (uint)local_19[0];
  }
  return uVar3;
}


// ===== FUN_00020750 @ 00020750 =====

void FUN_00020750(void)

{
  undefined4 uVar1;
  
  uVar1 = FUN_0001f798(4);
  FUN_0001e5b8();
                    /* WARNING: Subroutine does not return */
  FUN_0001f804(uVar1,*(undefined4 *)(DAT_00020770 + 0x20766),*(undefined4 *)(DAT_00020774 + 0x20768)
              );
}


// ===== __gnu_thumb1_case_sqi @ 00020778 =====

/* WARNING: This is an inlined function */

void __gnu_thumb1_case_sqi(void)

{
  return;
}


// ===== __udivsi3 @ 0002078c =====

uint __udivsi3(uint param_1,uint param_2)

{
  uint uVar1;
  uint uVar2;
  uint uVar3;
  bool bVar4;
  
  if (param_2 - 1 == 0) {
    return param_1;
  }
  if (param_2 == 0) {
    if (param_1 != 0) {
      param_1 = 0xffffffff;
    }
    uVar1 = __aeabi_ldiv0(param_1);
    return uVar1;
  }
  if (param_1 <= param_2) {
    return (uint)(param_1 == param_2);
  }
  if ((param_2 & param_2 - 1) == 0) {
    return param_1 >> (0x1fU - LZCOUNT(param_2) & 0xff);
  }
  uVar2 = param_2 << (LZCOUNT(param_2) - LZCOUNT(param_1) & 0xffU);
  uVar1 = 1 << (LZCOUNT(param_2) - LZCOUNT(param_1) & 0xffU);
  uVar3 = 0;
  while( true ) {
    if (uVar2 <= param_1) {
      param_1 = param_1 - uVar2;
      uVar3 = uVar3 | uVar1;
    }
    if (uVar2 >> 1 <= param_1) {
      param_1 = param_1 - (uVar2 >> 1);
      uVar3 = uVar3 | uVar1 >> 1;
    }
    if (uVar2 >> 2 <= param_1) {
      param_1 = param_1 - (uVar2 >> 2);
      uVar3 = uVar3 | uVar1 >> 2;
    }
    if (uVar2 >> 3 <= param_1) {
      param_1 = param_1 - (uVar2 >> 3);
      uVar3 = uVar3 | uVar1 >> 3;
    }
    bVar4 = param_1 == 0;
    if (!bVar4) {
      uVar1 = uVar1 >> 4;
      bVar4 = uVar1 == 0;
    }
    if (bVar4) break;
    uVar2 = uVar2 >> 4;
  }
  return uVar3;
}


// ===== __aeabi_uidivmod @ 00020834 =====

void __aeabi_uidivmod(int param_1,int param_2)

{
  if (param_2 != 0) {
    __udivsi3();
    return;
  }
  if (param_1 != 0) {
    param_1 = -1;
  }
  __aeabi_ldiv0(param_1);
  return;
}


// ===== __divsi3 @ 00020854 =====

uint __divsi3(uint param_1,uint param_2)

{
  uint uVar1;
  uint uVar2;
  uint uVar3;
  uint uVar4;
  uint uVar5;
  bool bVar6;
  
  if (param_2 == 0) {
    bVar6 = (int)param_1 < 0;
    if (0 < (int)param_1) {
      param_1 = 0x7fffffff;
    }
    if (bVar6) {
      param_1 = 0x80000000;
    }
    uVar2 = __aeabi_ldiv0(param_1);
    return uVar2;
  }
  uVar5 = param_1 ^ param_2;
  uVar2 = param_2;
  if ((int)param_2 < 0) {
    uVar2 = -param_2;
  }
  if (uVar2 - 1 == 0) {
    if ((int)param_2 < 0) {
      param_1 = -param_1;
    }
    return param_1;
  }
  uVar4 = param_1;
  if ((int)param_1 < 0) {
    uVar4 = -param_1;
  }
  if (uVar4 <= uVar2) {
    if (uVar4 < uVar2) {
      param_1 = 0;
    }
    if (uVar4 == uVar2) {
      param_1 = (int)uVar5 >> 0x1f | 1;
    }
    return param_1;
  }
  if ((uVar2 & uVar2 - 1) == 0) {
    uVar4 = uVar4 >> (0x1fU - LZCOUNT(uVar2) & 0xff);
    if ((int)uVar5 < 0) {
      uVar4 = -uVar4;
    }
    return uVar4;
  }
  uVar3 = uVar2 << (LZCOUNT(uVar2) - LZCOUNT(uVar4) & 0xffU);
  uVar2 = 1 << (LZCOUNT(uVar2) - LZCOUNT(uVar4) & 0xffU);
  uVar1 = 0;
  while( true ) {
    if (uVar3 <= uVar4) {
      uVar4 = uVar4 - uVar3;
      uVar1 = uVar1 | uVar2;
    }
    if (uVar3 >> 1 <= uVar4) {
      uVar4 = uVar4 - (uVar3 >> 1);
      uVar1 = uVar1 | uVar2 >> 1;
    }
    if (uVar3 >> 2 <= uVar4) {
      uVar4 = uVar4 - (uVar3 >> 2);
      uVar1 = uVar1 | uVar2 >> 2;
    }
    if (uVar3 >> 3 <= uVar4) {
      uVar4 = uVar4 - (uVar3 >> 3);
      uVar1 = uVar1 | uVar2 >> 3;
    }
    bVar6 = uVar4 == 0;
    if (!bVar6) {
      uVar2 = uVar2 >> 4;
      bVar6 = uVar2 == 0;
    }
    if (bVar6) break;
    uVar3 = uVar3 >> 4;
  }
  if ((int)uVar5 < 0) {
    uVar1 = -uVar1;
  }
  return uVar1;
}


// ===== FUN_0002085c @ 0002085c =====

uint FUN_0002085c(uint param_1,uint param_2)

{
  uint uVar1;
  uint uVar2;
  uint uVar3;
  uint uVar4;
  uint uVar5;
  bool in_NG;
  bool bVar6;
  
  uVar5 = param_1 ^ param_2;
  uVar2 = param_2;
  if (in_NG) {
    uVar2 = -param_2;
  }
  if (uVar2 - 1 == 0) {
    if ((int)param_2 < 0) {
      param_1 = -param_1;
    }
    return param_1;
  }
  uVar4 = param_1;
  if ((int)param_1 < 0) {
    uVar4 = -param_1;
  }
  if (uVar4 <= uVar2) {
    if (uVar4 < uVar2) {
      param_1 = 0;
    }
    if (uVar4 == uVar2) {
      param_1 = (int)uVar5 >> 0x1f | 1;
    }
    return param_1;
  }
  if ((uVar2 & uVar2 - 1) == 0) {
    uVar4 = uVar4 >> (0x1fU - LZCOUNT(uVar2) & 0xff);
    if ((int)uVar5 < 0) {
      uVar4 = -uVar4;
    }
    return uVar4;
  }
  uVar3 = uVar2 << (LZCOUNT(uVar2) - LZCOUNT(uVar4) & 0xffU);
  uVar2 = 1 << (LZCOUNT(uVar2) - LZCOUNT(uVar4) & 0xffU);
  uVar1 = 0;
  while( true ) {
    if (uVar3 <= uVar4) {
      uVar4 = uVar4 - uVar3;
      uVar1 = uVar1 | uVar2;
    }
    if (uVar3 >> 1 <= uVar4) {
      uVar4 = uVar4 - (uVar3 >> 1);
      uVar1 = uVar1 | uVar2 >> 1;
    }
    if (uVar3 >> 2 <= uVar4) {
      uVar4 = uVar4 - (uVar3 >> 2);
      uVar1 = uVar1 | uVar2 >> 2;
    }
    if (uVar3 >> 3 <= uVar4) {
      uVar4 = uVar4 - (uVar3 >> 3);
      uVar1 = uVar1 | uVar2 >> 3;
    }
    bVar6 = uVar4 == 0;
    if (!bVar6) {
      uVar2 = uVar2 >> 4;
      bVar6 = uVar2 == 0;
    }
    if (bVar6) break;
    uVar3 = uVar3 >> 4;
  }
  if ((int)uVar5 < 0) {
    uVar1 = -uVar1;
  }
  return uVar1;
}


// ===== __aeabi_idivmod @ 00020930 =====

void __aeabi_idivmod(int param_1,int param_2)

{
  bool bVar1;
  
  if (param_2 != 0) {
    FUN_0002085c();
    return;
  }
  bVar1 = param_1 < 0;
  if (0 < param_1) {
    param_1 = 0x7fffffff;
  }
  if (bVar1) {
    param_1 = -0x80000000;
  }
  __aeabi_ldiv0(param_1);
  return;
}


// ===== __aeabi_ldiv0 @ 00020950 =====

void __aeabi_ldiv0(void)

{
  raise(8);
  return;
}


// ===== FUN_00020960 @ 00020960 =====

int FUN_00020960(int *param_1,int param_2)

{
  code *pcVar1;
  int iVar2;
  int iVar3;
  
  pcVar1 = DAT_00020994;
  do {
    iVar3 = *param_1;
    iVar2 = (*pcVar1)(iVar3,iVar3 + param_2,param_1);
  } while (iVar2 != 0);
  return iVar3;
}


// ===== FUN_00020998 @ 00020998 =====

int FUN_00020998(int *param_1,int param_2)

{
  code *pcVar1;
  int iVar2;
  int iVar3;
  
  pcVar1 = DAT_000209cc;
  do {
    iVar3 = *param_1;
    iVar2 = (*pcVar1)(iVar3,iVar3 - param_2,param_1);
  } while (iVar2 != 0);
  return iVar3;
}


// ===== FUN_000209d0 @ 000209d0 =====

uint FUN_000209d0(uint *param_1,uint param_2)

{
  code *pcVar1;
  int iVar2;
  uint uVar3;
  
  pcVar1 = DAT_00020a04;
  do {
    uVar3 = *param_1;
    iVar2 = (*pcVar1)(uVar3,param_2 | uVar3,param_1);
  } while (iVar2 != 0);
  return uVar3;
}


// ===== FUN_00020a08 @ 00020a08 =====

uint FUN_00020a08(uint *param_1,uint param_2)

{
  code *pcVar1;
  int iVar2;
  uint uVar3;
  
  pcVar1 = DAT_00020a3c;
  do {
    uVar3 = *param_1;
    iVar2 = (*pcVar1)(uVar3,param_2 & uVar3,param_1);
  } while (iVar2 != 0);
  return uVar3;
}


// ===== FUN_00020a40 @ 00020a40 =====

uint FUN_00020a40(uint *param_1,uint param_2)

{
  code *pcVar1;
  int iVar2;
  uint uVar3;
  
  pcVar1 = DAT_00020a74;
  do {
    uVar3 = *param_1;
    iVar2 = (*pcVar1)(uVar3,param_2 ^ uVar3,param_1);
  } while (iVar2 != 0);
  return uVar3;
}


// ===== FUN_00020a78 @ 00020a78 =====

uint FUN_00020a78(uint *param_1,uint param_2)

{
  code *pcVar1;
  int iVar2;
  uint uVar3;
  
  pcVar1 = DAT_00020ab0;
  do {
    uVar3 = *param_1;
    iVar2 = (*pcVar1)(uVar3,~(param_2 & uVar3),param_1);
  } while (iVar2 != 0);
  return uVar3;
}


// ===== FUN_00020ab4 @ 00020ab4 =====

uint FUN_00020ab4(uint param_1,int param_2)

{
  int iVar1;
  uint uVar2;
  uint uVar3;
  uint uVar4;
  code *pcVar5;
  uint uVar6;
  int iVar7;
  
  pcVar5 = DAT_00020b14;
  uVar4 = DAT_00020b10;
  iVar1 = (param_1 & 3) << 3;
  uVar2 = DAT_00020b10 << iVar1;
  do {
    uVar6 = *(uint *)(param_1 & 0xfffffffc);
    uVar3 = (uVar6 & uVar2) >> iVar1;
    iVar7 = (*pcVar5)(uVar6,(uVar4 & uVar3 + param_2) << iVar1 | ~uVar2 & uVar6,
                      (uint *)(param_1 & 0xfffffffc));
  } while (iVar7 != 0);
  return uVar3 & 0xffff;
}


// ===== FUN_00020b18 @ 00020b18 =====

uint FUN_00020b18(uint param_1,int param_2)

{
  int iVar1;
  uint uVar2;
  uint uVar3;
  uint uVar4;
  code *pcVar5;
  uint uVar6;
  int iVar7;
  
  pcVar5 = DAT_00020b78;
  uVar4 = DAT_00020b74;
  iVar1 = (param_1 & 3) << 3;
  uVar2 = DAT_00020b74 << iVar1;
  do {
    uVar6 = *(uint *)(param_1 & 0xfffffffc);
    uVar3 = (uVar6 & uVar2) >> iVar1;
    iVar7 = (*pcVar5)(uVar6,(uVar4 & uVar3 - param_2) << iVar1 | ~uVar2 & uVar6,
                      (uint *)(param_1 & 0xfffffffc));
  } while (iVar7 != 0);
  return uVar3 & 0xffff;
}


// ===== FUN_00020b7c @ 00020b7c =====

uint FUN_00020b7c(uint param_1,uint param_2)

{
  int iVar1;
  uint uVar2;
  uint uVar3;
  uint uVar4;
  code *pcVar5;
  uint uVar6;
  int iVar7;
  
  pcVar5 = DAT_00020bdc;
  uVar4 = DAT_00020bd8;
  iVar1 = (param_1 & 3) << 3;
  uVar2 = DAT_00020bd8 << iVar1;
  do {
    uVar6 = *(uint *)(param_1 & 0xfffffffc);
    uVar3 = (uVar6 & uVar2) >> iVar1;
    iVar7 = (*pcVar5)(uVar6,(uVar4 & (uVar3 | param_2)) << iVar1 | ~uVar2 & uVar6,
                      (uint *)(param_1 & 0xfffffffc));
  } while (iVar7 != 0);
  return uVar3 & 0xffff;
}


// ===== FUN_00020be0 @ 00020be0 =====

uint FUN_00020be0(uint param_1,uint param_2)

{
  int iVar1;
  uint uVar2;
  uint uVar3;
  uint uVar4;
  code *pcVar5;
  uint uVar6;
  int iVar7;
  
  pcVar5 = DAT_00020c40;
  uVar4 = DAT_00020c3c;
  iVar1 = (param_1 & 3) << 3;
  uVar2 = DAT_00020c3c << iVar1;
  do {
    uVar6 = *(uint *)(param_1 & 0xfffffffc);
    uVar3 = (uVar6 & uVar2) >> iVar1;
    iVar7 = (*pcVar5)(uVar6,(uVar4 & uVar3 & param_2) << iVar1 | ~uVar2 & uVar6,
                      (uint *)(param_1 & 0xfffffffc));
  } while (iVar7 != 0);
  return uVar3 & 0xffff;
}


// ===== FUN_00020c44 @ 00020c44 =====

uint FUN_00020c44(uint param_1,uint param_2)

{
  int iVar1;
  uint uVar2;
  uint uVar3;
  uint uVar4;
  code *pcVar5;
  uint uVar6;
  int iVar7;
  
  pcVar5 = DAT_00020ca4;
  uVar4 = DAT_00020ca0;
  iVar1 = (param_1 & 3) << 3;
  uVar2 = DAT_00020ca0 << iVar1;
  do {
    uVar6 = *(uint *)(param_1 & 0xfffffffc);
    uVar3 = (uVar6 & uVar2) >> iVar1;
    iVar7 = (*pcVar5)(uVar6,(uVar4 & (uVar3 ^ param_2)) << iVar1 | ~uVar2 & uVar6,
                      (uint *)(param_1 & 0xfffffffc));
  } while (iVar7 != 0);
  return uVar3 & 0xffff;
}


// ===== FUN_00020ca8 @ 00020ca8 =====

uint FUN_00020ca8(uint param_1,uint param_2)

{
  int iVar1;
  uint uVar2;
  uint uVar3;
  uint uVar4;
  code *pcVar5;
  uint uVar6;
  int iVar7;
  
  pcVar5 = DAT_00020d0c;
  uVar4 = DAT_00020d08;
  iVar1 = (param_1 & 3) << 3;
  uVar2 = DAT_00020d08 << iVar1;
  do {
    uVar6 = *(uint *)(param_1 & 0xfffffffc);
    uVar3 = (uVar6 & uVar2) >> iVar1;
    iVar7 = (*pcVar5)(uVar6,(uVar4 & ~(uVar3 & param_2)) << iVar1 | ~uVar2 & uVar6,
                      (uint *)(param_1 & 0xfffffffc));
  } while (iVar7 != 0);
  return uVar3 & 0xffff;
}


// ===== FUN_00020d10 @ 00020d10 =====

uint FUN_00020d10(uint param_1,int param_2)

{
  int iVar1;
  uint uVar2;
  uint uVar3;
  code *pcVar4;
  uint uVar5;
  int iVar6;
  
  pcVar4 = DAT_00020d68;
  iVar1 = (param_1 & 3) << 3;
  uVar2 = 0xff << iVar1;
  do {
    uVar5 = *(uint *)(param_1 & 0xfffffffc);
    uVar3 = (uVar5 & uVar2) >> iVar1;
    iVar6 = (*pcVar4)(uVar5,uVar2 & uVar3 + param_2 << iVar1 | ~uVar2 & uVar5,
                      (uint *)(param_1 & 0xfffffffc));
  } while (iVar6 != 0);
  return uVar3 & 0xff;
}


// ===== FUN_00020d6c @ 00020d6c =====

uint FUN_00020d6c(uint param_1,int param_2)

{
  int iVar1;
  uint uVar2;
  uint uVar3;
  code *pcVar4;
  uint uVar5;
  int iVar6;
  
  pcVar4 = DAT_00020dc4;
  iVar1 = (param_1 & 3) << 3;
  uVar2 = 0xff << iVar1;
  do {
    uVar5 = *(uint *)(param_1 & 0xfffffffc);
    uVar3 = (uVar5 & uVar2) >> iVar1;
    iVar6 = (*pcVar4)(uVar5,uVar2 & uVar3 - param_2 << iVar1 | ~uVar2 & uVar5,
                      (uint *)(param_1 & 0xfffffffc));
  } while (iVar6 != 0);
  return uVar3 & 0xff;
}


// ===== FUN_00020dc8 @ 00020dc8 =====

uint FUN_00020dc8(uint param_1,uint param_2)

{
  int iVar1;
  uint uVar2;
  uint uVar3;
  code *pcVar4;
  uint uVar5;
  int iVar6;
  
  pcVar4 = DAT_00020e20;
  iVar1 = (param_1 & 3) << 3;
  uVar2 = 0xff << iVar1;
  do {
    uVar5 = *(uint *)(param_1 & 0xfffffffc);
    uVar3 = (uVar5 & uVar2) >> iVar1;
    iVar6 = (*pcVar4)(uVar5,uVar2 & (uVar3 | param_2) << iVar1 | ~uVar2 & uVar5,
                      (uint *)(param_1 & 0xfffffffc));
  } while (iVar6 != 0);
  return uVar3 & 0xff;
}


// ===== FUN_00020e24 @ 00020e24 =====

uint FUN_00020e24(uint param_1,uint param_2)

{
  int iVar1;
  uint uVar2;
  uint uVar3;
  code *pcVar4;
  uint uVar5;
  int iVar6;
  
  pcVar4 = DAT_00020e7c;
  iVar1 = (param_1 & 3) << 3;
  uVar2 = 0xff << iVar1;
  do {
    uVar5 = *(uint *)(param_1 & 0xfffffffc);
    uVar3 = (uVar5 & uVar2) >> iVar1;
    iVar6 = (*pcVar4)(uVar5,uVar2 & (uVar3 & param_2) << iVar1 | ~uVar2 & uVar5,
                      (uint *)(param_1 & 0xfffffffc));
  } while (iVar6 != 0);
  return uVar3 & 0xff;
}


// ===== FUN_00020e80 @ 00020e80 =====

uint FUN_00020e80(uint param_1,uint param_2)

{
  int iVar1;
  uint uVar2;
  uint uVar3;
  code *pcVar4;
  uint uVar5;
  int iVar6;
  
  pcVar4 = DAT_00020ed8;
  iVar1 = (param_1 & 3) << 3;
  uVar2 = 0xff << iVar1;
  do {
    uVar5 = *(uint *)(param_1 & 0xfffffffc);
    uVar3 = (uVar5 & uVar2) >> iVar1;
    iVar6 = (*pcVar4)(uVar5,uVar2 & (uVar3 ^ param_2) << iVar1 | ~uVar2 & uVar5,
                      (uint *)(param_1 & 0xfffffffc));
  } while (iVar6 != 0);
  return uVar3 & 0xff;
}


// ===== FUN_00020edc @ 00020edc =====

uint FUN_00020edc(uint param_1,uint param_2)

{
  int iVar1;
  uint uVar2;
  uint uVar3;
  code *pcVar4;
  uint uVar5;
  int iVar6;
  
  pcVar4 = DAT_00020f38;
  iVar1 = (param_1 & 3) << 3;
  uVar2 = 0xff << iVar1;
  do {
    uVar5 = *(uint *)(param_1 & 0xfffffffc);
    uVar3 = (uVar5 & uVar2) >> iVar1;
    iVar6 = (*pcVar4)(uVar5,uVar2 & ~(uVar3 & param_2) << iVar1 | ~uVar2 & uVar5,
                      (uint *)(param_1 & 0xfffffffc));
  } while (iVar6 != 0);
  return uVar3 & 0xff;
}


// ===== FUN_00020f3c @ 00020f3c =====

int FUN_00020f3c(int *param_1,int param_2)

{
  code *pcVar1;
  int iVar2;
  int iVar3;
  
  pcVar1 = DAT_00020f70;
  do {
    iVar3 = *param_1 + param_2;
    iVar2 = (*pcVar1)(*param_1,iVar3,param_1);
  } while (iVar2 != 0);
  return iVar3;
}


// ===== FUN_00020f74 @ 00020f74 =====

int FUN_00020f74(int *param_1,int param_2)

{
  code *pcVar1;
  int iVar2;
  int iVar3;
  
  pcVar1 = DAT_00020fa8;
  do {
    iVar3 = *param_1 - param_2;
    iVar2 = (*pcVar1)(*param_1,iVar3,param_1);
  } while (iVar2 != 0);
  return iVar3;
}


// ===== FUN_00020fac @ 00020fac =====

uint FUN_00020fac(uint *param_1,uint param_2)

{
  code *pcVar1;
  int iVar2;
  uint uVar3;
  
  pcVar1 = DAT_00020fe0;
  do {
    uVar3 = param_2 | *param_1;
    iVar2 = (*pcVar1)(*param_1,uVar3,param_1);
  } while (iVar2 != 0);
  return uVar3;
}


// ===== FUN_00020fe4 @ 00020fe4 =====

uint FUN_00020fe4(uint *param_1,uint param_2)

{
  code *pcVar1;
  int iVar2;
  uint uVar3;
  
  pcVar1 = DAT_00021018;
  do {
    uVar3 = param_2 & *param_1;
    iVar2 = (*pcVar1)(*param_1,uVar3,param_1);
  } while (iVar2 != 0);
  return uVar3;
}


// ===== FUN_0002101c @ 0002101c =====

uint FUN_0002101c(uint *param_1,uint param_2)

{
  code *pcVar1;
  int iVar2;
  uint uVar3;
  
  pcVar1 = DAT_00021050;
  do {
    uVar3 = param_2 ^ *param_1;
    iVar2 = (*pcVar1)(*param_1,uVar3,param_1);
  } while (iVar2 != 0);
  return uVar3;
}


// ===== FUN_00021054 @ 00021054 =====

uint FUN_00021054(uint *param_1,uint param_2)

{
  code *pcVar1;
  int iVar2;
  uint uVar3;
  
  pcVar1 = DAT_0002108c;
  do {
    uVar3 = ~(param_2 & *param_1);
    iVar2 = (*pcVar1)(*param_1,uVar3,param_1);
  } while (iVar2 != 0);
  return uVar3;
}


// ===== FUN_00021090 @ 00021090 =====

uint FUN_00021090(uint param_1,int param_2)

{
  int iVar1;
  uint uVar2;
  uint uVar3;
  code *pcVar4;
  uint uVar5;
  int iVar6;
  uint uVar7;
  
  pcVar4 = DAT_000210f8;
  uVar3 = DAT_000210f4;
  iVar1 = (param_1 & 3) << 3;
  uVar2 = DAT_000210f4 << iVar1;
  do {
    uVar5 = *(uint *)(param_1 & 0xfffffffc);
    uVar7 = (uVar3 & param_2 + ((uVar5 & uVar2) >> iVar1)) << iVar1 | ~uVar2 & uVar5;
    iVar6 = (*pcVar4)(uVar5,uVar7,(uint *)(param_1 & 0xfffffffc));
  } while (iVar6 != 0);
  return (uVar7 & uVar2) >> iVar1 & 0xffff;
}


// ===== FUN_000210fc @ 000210fc =====

uint FUN_000210fc(uint param_1,int param_2)

{
  int iVar1;
  uint uVar2;
  uint uVar3;
  code *pcVar4;
  uint uVar5;
  int iVar6;
  uint uVar7;
  
  pcVar4 = DAT_00021164;
  uVar3 = DAT_00021160;
  iVar1 = (param_1 & 3) << 3;
  uVar2 = DAT_00021160 << iVar1;
  do {
    uVar5 = *(uint *)(param_1 & 0xfffffffc);
    uVar7 = (uVar3 & ((uVar5 & uVar2) >> iVar1) - param_2) << iVar1 | ~uVar2 & uVar5;
    iVar6 = (*pcVar4)(uVar5,uVar7,(uint *)(param_1 & 0xfffffffc));
  } while (iVar6 != 0);
  return (uVar7 & uVar2) >> iVar1 & 0xffff;
}


// ===== FUN_00021168 @ 00021168 =====

uint FUN_00021168(uint param_1,uint param_2)

{
  int iVar1;
  uint uVar2;
  uint uVar3;
  code *pcVar4;
  uint uVar5;
  int iVar6;
  uint uVar7;
  
  pcVar4 = DAT_000211d0;
  uVar3 = DAT_000211cc;
  iVar1 = (param_1 & 3) << 3;
  uVar2 = DAT_000211cc << iVar1;
  do {
    uVar5 = *(uint *)(param_1 & 0xfffffffc);
    uVar7 = (uVar3 & (param_2 | (uVar5 & uVar2) >> iVar1)) << iVar1 | ~uVar2 & uVar5;
    iVar6 = (*pcVar4)(uVar5,uVar7,(uint *)(param_1 & 0xfffffffc));
  } while (iVar6 != 0);
  return (uVar7 & uVar2) >> iVar1 & 0xffff;
}


// ===== FUN_000211d4 @ 000211d4 =====

uint FUN_000211d4(uint param_1,uint param_2)

{
  int iVar1;
  uint uVar2;
  uint uVar3;
  code *pcVar4;
  uint uVar5;
  int iVar6;
  uint uVar7;
  
  pcVar4 = DAT_0002123c;
  uVar3 = DAT_00021238;
  iVar1 = (param_1 & 3) << 3;
  uVar2 = DAT_00021238 << iVar1;
  do {
    uVar5 = *(uint *)(param_1 & 0xfffffffc);
    uVar7 = (uVar3 & param_2 & (uVar5 & uVar2) >> iVar1) << iVar1 | ~uVar2 & uVar5;
    iVar6 = (*pcVar4)(uVar5,uVar7,(uint *)(param_1 & 0xfffffffc));
  } while (iVar6 != 0);
  return (uVar7 & uVar2) >> iVar1 & 0xffff;
}


// ===== FUN_00021240 @ 00021240 =====

uint FUN_00021240(uint param_1,uint param_2)

{
  int iVar1;
  uint uVar2;
  uint uVar3;
  code *pcVar4;
  uint uVar5;
  int iVar6;
  uint uVar7;
  
  pcVar4 = DAT_000212a8;
  uVar3 = DAT_000212a4;
  iVar1 = (param_1 & 3) << 3;
  uVar2 = DAT_000212a4 << iVar1;
  do {
    uVar5 = *(uint *)(param_1 & 0xfffffffc);
    uVar7 = (uVar3 & (param_2 ^ (uVar5 & uVar2) >> iVar1)) << iVar1 | ~uVar2 & uVar5;
    iVar6 = (*pcVar4)(uVar5,uVar7,(uint *)(param_1 & 0xfffffffc));
  } while (iVar6 != 0);
  return (uVar7 & uVar2) >> iVar1 & 0xffff;
}


// ===== FUN_000212ac @ 000212ac =====

uint FUN_000212ac(uint param_1,uint param_2)

{
  int iVar1;
  uint uVar2;
  uint uVar3;
  code *pcVar4;
  uint uVar5;
  int iVar6;
  uint uVar7;
  
  pcVar4 = DAT_00021318;
  uVar3 = DAT_00021314;
  iVar1 = (param_1 & 3) << 3;
  uVar2 = DAT_00021314 << iVar1;
  do {
    uVar5 = *(uint *)(param_1 & 0xfffffffc);
    uVar7 = (uVar3 & ~(param_2 & (uVar5 & uVar2) >> iVar1)) << iVar1 | ~uVar2 & uVar5;
    iVar6 = (*pcVar4)(uVar5,uVar7,(uint *)(param_1 & 0xfffffffc));
  } while (iVar6 != 0);
  return (uVar7 & uVar2) >> iVar1 & 0xffff;
}


// ===== FUN_0002131c @ 0002131c =====

uint FUN_0002131c(uint param_1,int param_2)

{
  int iVar1;
  uint uVar2;
  code *pcVar3;
  uint uVar4;
  int iVar5;
  uint uVar6;
  
  pcVar3 = DAT_0002137c;
  iVar1 = (param_1 & 3) << 3;
  uVar2 = 0xff << iVar1;
  do {
    uVar4 = *(uint *)(param_1 & 0xfffffffc);
    uVar6 = uVar2 & param_2 + ((uVar4 & uVar2) >> iVar1) << iVar1 | ~uVar2 & uVar4;
    iVar5 = (*pcVar3)(uVar4,uVar6,(uint *)(param_1 & 0xfffffffc));
  } while (iVar5 != 0);
  return (uVar6 & uVar2) >> iVar1 & 0xff;
}


// ===== FUN_00021380 @ 00021380 =====

uint FUN_00021380(uint param_1,int param_2)

{
  int iVar1;
  uint uVar2;
  code *pcVar3;
  uint uVar4;
  int iVar5;
  uint uVar6;
  
  pcVar3 = DAT_000213e0;
  iVar1 = (param_1 & 3) << 3;
  uVar2 = 0xff << iVar1;
  do {
    uVar4 = *(uint *)(param_1 & 0xfffffffc);
    uVar6 = uVar2 & ((uVar4 & uVar2) >> iVar1) - param_2 << iVar1 | ~uVar2 & uVar4;
    iVar5 = (*pcVar3)(uVar4,uVar6,(uint *)(param_1 & 0xfffffffc));
  } while (iVar5 != 0);
  return (uVar6 & uVar2) >> iVar1 & 0xff;
}


// ===== FUN_000213e4 @ 000213e4 =====

uint FUN_000213e4(uint param_1,uint param_2)

{
  int iVar1;
  uint uVar2;
  code *pcVar3;
  uint uVar4;
  int iVar5;
  uint uVar6;
  
  pcVar3 = DAT_00021444;
  iVar1 = (param_1 & 3) << 3;
  uVar2 = 0xff << iVar1;
  do {
    uVar4 = *(uint *)(param_1 & 0xfffffffc);
    uVar6 = uVar2 & (param_2 | (uVar4 & uVar2) >> iVar1) << iVar1 | ~uVar2 & uVar4;
    iVar5 = (*pcVar3)(uVar4,uVar6,(uint *)(param_1 & 0xfffffffc));
  } while (iVar5 != 0);
  return (uVar6 & uVar2) >> iVar1 & 0xff;
}


// ===== FUN_00021448 @ 00021448 =====

uint FUN_00021448(uint param_1,uint param_2)

{
  int iVar1;
  uint uVar2;
  code *pcVar3;
  uint uVar4;
  int iVar5;
  uint uVar6;
  
  pcVar3 = DAT_000214a8;
  iVar1 = (param_1 & 3) << 3;
  uVar2 = 0xff << iVar1;
  do {
    uVar4 = *(uint *)(param_1 & 0xfffffffc);
    uVar6 = uVar2 & (param_2 & (uVar4 & uVar2) >> iVar1) << iVar1 | ~uVar2 & uVar4;
    iVar5 = (*pcVar3)(uVar4,uVar6,(uint *)(param_1 & 0xfffffffc));
  } while (iVar5 != 0);
  return (uVar6 & uVar2) >> iVar1 & 0xff;
}


// ===== FUN_000214ac @ 000214ac =====

uint FUN_000214ac(uint param_1,uint param_2)

{
  int iVar1;
  uint uVar2;
  code *pcVar3;
  uint uVar4;
  int iVar5;
  uint uVar6;
  
  pcVar3 = DAT_0002150c;
  iVar1 = (param_1 & 3) << 3;
  uVar2 = 0xff << iVar1;
  do {
    uVar4 = *(uint *)(param_1 & 0xfffffffc);
    uVar6 = uVar2 & (param_2 ^ (uVar4 & uVar2) >> iVar1) << iVar1 | ~uVar2 & uVar4;
    iVar5 = (*pcVar3)(uVar4,uVar6,(uint *)(param_1 & 0xfffffffc));
  } while (iVar5 != 0);
  return (uVar6 & uVar2) >> iVar1 & 0xff;
}


// ===== FUN_00021510 @ 00021510 =====

uint FUN_00021510(uint param_1,uint param_2)

{
  int iVar1;
  uint uVar2;
  code *pcVar3;
  uint uVar4;
  int iVar5;
  uint uVar6;
  
  pcVar3 = DAT_00021574;
  iVar1 = (param_1 & 3) << 3;
  uVar2 = 0xff << iVar1;
  do {
    uVar4 = *(uint *)(param_1 & 0xfffffffc);
    uVar6 = uVar2 & ~(param_2 & (uVar4 & uVar2) >> iVar1) << iVar1 | ~uVar2 & uVar4;
    iVar5 = (*pcVar3)(uVar4,uVar6,(uint *)(param_1 & 0xfffffffc));
  } while (iVar5 != 0);
  return (uVar6 & uVar2) >> iVar1 & 0xff;
}


// ===== FUN_00021578 @ 00021578 =====

int FUN_00021578(int *param_1,int param_2,undefined4 param_3)

{
  code *pcVar1;
  int iVar2;
  int iVar3;
  
  pcVar1 = DAT_000215b8;
  do {
    iVar3 = *param_1;
    if (param_2 != iVar3) {
      return iVar3;
    }
    iVar2 = (*pcVar1)(param_2,param_3,param_1);
  } while (iVar2 != 0);
  return iVar3;
}


// ===== FUN_000215bc @ 000215bc =====

uint FUN_000215bc(uint param_1,uint param_2,uint param_3)

{
  int iVar1;
  uint uVar2;
  uint uVar3;
  code *pcVar4;
  uint uVar5;
  int iVar6;
  
  pcVar4 = DAT_00021624;
  iVar1 = (param_1 & 3) << 3;
  uVar2 = DAT_00021620 << iVar1;
  param_3 = DAT_00021620 & param_3;
  do {
    uVar5 = *(uint *)(param_1 & 0xfffffffc);
    uVar3 = (uVar5 & uVar2) >> iVar1;
    if (uVar3 != param_2) {
      return uVar3 & 0xffff;
    }
    iVar6 = (*pcVar4)(uVar5,~uVar2 & uVar5 | param_3 << iVar1,(uint *)(param_1 & 0xfffffffc));
  } while (iVar6 != 0);
  return param_2;
}


// ===== FUN_00021628 @ 00021628 =====

uint FUN_00021628(uint param_1,uint param_2,int param_3)

{
  int iVar1;
  uint uVar2;
  uint uVar3;
  code *pcVar4;
  uint uVar5;
  int iVar6;
  
  pcVar4 = DAT_00021688;
  iVar1 = (param_1 & 3) << 3;
  uVar2 = 0xff << iVar1;
  do {
    uVar5 = *(uint *)(param_1 & 0xfffffffc);
    uVar3 = (uVar5 & uVar2) >> iVar1;
    if (uVar3 != param_2) {
      return uVar3 & 0xff;
    }
    iVar6 = (*pcVar4)(uVar5,~uVar2 & uVar5 | uVar2 & param_3 << iVar1,(uint *)(param_1 & 0xfffffffc)
                     );
  } while (iVar6 != 0);
  return param_2;
}


// ===== FUN_0002168c @ 0002168c =====

int FUN_0002168c(undefined4 param_1,undefined4 param_2,undefined4 param_3,undefined4 param_4)

{
  uint uVar1;
  int iVar2;
  
  uVar1 = (*DAT_000216b4)(param_2,param_3,param_1,DAT_000216b4,param_4);
  iVar2 = 1 - uVar1;
  if (1 < uVar1) {
    iVar2 = 0;
  }
  return iVar2;
}


// ===== FUN_000216d4 @ 000216d4 =====

bool FUN_000216d4(undefined4 param_1,int param_2)

{
  int iVar1;
  
  iVar1 = FUN_00021628();
  return param_2 == iVar1;
}


// ===== FUN_000216f0 @ 000216f0 =====

void FUN_000216f0(void)

{
  (*DAT_00021700)();
  return;
}


// ===== FUN_00021704 @ 00021704 =====

undefined4 FUN_00021704(undefined4 *param_1,undefined4 param_2)

{
  code *pcVar1;
  int iVar2;
  undefined4 uVar3;
  
  pcVar1 = DAT_00021738;
  do {
    uVar3 = *param_1;
    iVar2 = (*pcVar1)(uVar3,param_2,param_1);
  } while (iVar2 != 0);
  return uVar3;
}


// ===== FUN_0002173c @ 0002173c =====

uint FUN_0002173c(uint param_1,uint param_2)

{
  int iVar1;
  uint uVar2;
  code *pcVar3;
  int iVar4;
  uint uVar5;
  
  pcVar3 = DAT_00021798;
  iVar1 = (param_1 & 3) << 3;
  uVar2 = DAT_00021794 << iVar1;
  param_2 = DAT_00021794 & param_2;
  do {
    uVar5 = *(uint *)(param_1 & 0xfffffffc);
    iVar4 = (*pcVar3)(uVar5,~uVar2 & uVar5 | param_2 << iVar1,(uint *)(param_1 & 0xfffffffc));
  } while (iVar4 != 0);
  return (uVar5 & uVar2) >> iVar1 & 0xffff;
}


// ===== FUN_0002179c @ 0002179c =====

uint FUN_0002179c(uint param_1,int param_2)

{
  int iVar1;
  uint uVar2;
  code *pcVar3;
  int iVar4;
  uint uVar5;
  
  pcVar3 = DAT_000217f0;
  iVar1 = (param_1 & 3) << 3;
  uVar2 = 0xff << iVar1;
  do {
    uVar5 = *(uint *)(param_1 & 0xfffffffc);
    iVar4 = (*pcVar3)(uVar5,~uVar2 & uVar5 | uVar2 & param_2 << iVar1,(uint *)(param_1 & 0xfffffffc)
                     );
  } while (iVar4 != 0);
  return (uVar5 & uVar2) >> iVar1 & 0xff;
}


// ===== FUN_00021878 @ 00021878 =====

int FUN_00021878(uint *param_1)

{
  uint uVar1;
  
  uVar1 = *param_1;
  if ((uVar1 & 0x40000000) == 0) {
    uVar1 = uVar1 & 0x7fffffff;
  }
  else {
    uVar1 = uVar1 | 0x80000000;
  }
  return (int)param_1 + uVar1;
}


// ===== FUN_00021890 @ 00021890 =====

undefined4 FUN_00021890(int param_1,int param_2)

{
  int iVar1;
  int iVar2;
  uint uVar3;
  uint uVar4;
  int iVar5;
  undefined4 uVar6;
  int iVar7;
  int iVar8;
  uint uVar9;
  int iVar10;
  int iVar11;
  int iVar12;
  bool bVar13;
  int local_2c [2];
  
  iVar8 = DAT_00021a48 + 0x218a4;
  uVar9 = param_2 - 2;
  if (*(int *)(iVar8 + DAT_00021a4c) == 0) {
    iVar2 = *(int *)(iVar8 + DAT_00021a54);
    local_2c[0] = *(int *)(iVar8 + DAT_00021a50) - iVar2 >> 3;
LAB_000218ec:
    if (local_2c[0] != 0) {
      iVar7 = local_2c[0] + -1;
      iVar11 = 0;
      iVar12 = iVar7;
      while( true ) {
        while( true ) {
          iVar1 = (iVar11 + iVar12) / 2;
          iVar10 = iVar2 + iVar1 * 8;
          uVar3 = FUN_00021878(iVar10);
          if (iVar1 == iVar7) {
            uVar4 = 0xffffffff;
          }
          else {
            iVar5 = FUN_00021878(iVar2 + (iVar1 + 1) * 8);
            uVar4 = iVar5 - 1;
          }
          if (uVar3 <= uVar9) break;
          if (iVar1 == iVar11) goto LAB_00021980;
          iVar12 = iVar1 + -1;
        }
        if (uVar9 <= uVar4) break;
        iVar11 = iVar1 + 1;
      }
      if (iVar10 != 0) {
        uVar6 = FUN_00021878(iVar10);
        iVar2 = *(int *)(iVar10 + 4);
        bVar13 = iVar2 == 1;
        if (bVar13) {
          iVar2 = 0;
          *(undefined4 *)(param_1 + 0x10) = 0;
        }
        *(undefined4 *)(param_1 + 0x48) = uVar6;
        if (bVar13) {
          return 5;
        }
        if (iVar2 < 0) {
          *(int *)(param_1 + 0x4c) = iVar10 + 4;
        }
        else {
          uVar6 = FUN_00021878();
          *(undefined4 *)(param_1 + 0x4c) = uVar6;
        }
        *(uint *)(param_1 + 0x50) = (uint)(iVar2 < 0);
        if (-1 < (int)**(uint **)(param_1 + 0x4c)) {
          uVar6 = FUN_00021878();
          *(undefined4 *)(param_1 + 0x10) = uVar6;
          return 0;
        }
        uVar9 = **(uint **)(param_1 + 0x4c) >> 0x18 & 0xf;
        if (uVar9 == 0) {
          *(undefined4 *)(param_1 + 0x10) = *(undefined4 *)(iVar8 + DAT_00021a58);
          return 0;
        }
        iVar2 = DAT_00021a5c;
        if ((uVar9 == 1) || (iVar2 = DAT_00021a60, uVar9 == 2)) {
          *(undefined4 *)(param_1 + 0x10) = *(undefined4 *)(iVar8 + iVar2);
          return 0;
        }
        goto LAB_00021a2c;
      }
    }
LAB_00021980:
    *(undefined4 *)(param_1 + 0x10) = 0;
  }
  else {
    iVar2 = __gnu_Unwind_Find_exidx(uVar9,local_2c);
    if (iVar2 != 0) goto LAB_000218ec;
LAB_00021a2c:
    *(undefined4 *)(param_1 + 0x10) = 0;
  }
  return 9;
}


// ===== FUN_00021a64 @ 00021a64 =====

void FUN_00021a64(uint *param_1)

{
  if ((*param_1 & 1) == 0) {
    if ((*param_1 & 2) == 0) {
      __gnu_Unwind_Restore_VFP(param_1 + 0x12);
    }
    else {
      __gnu_Unwind_Restore_VFP_D();
    }
  }
  if ((*param_1 & 4) == 0) {
    __gnu_Unwind_Restore_VFP_D_16_to_31(param_1 + 0x34);
  }
  if ((*param_1 & 8) == 0) {
    __gnu_Unwind_Restore_WMMXD(param_1 + 0x6c);
  }
  if ((*param_1 & 0x10) != 0) {
    return;
  }
  __gnu_Unwind_Restore_WMMXC(param_1 + 0x8c);
  return;
}


// ===== FUN_00021ad0 @ 00021ad0 =====

int FUN_00021ad0(int param_1,int param_2,int param_3)

{
  int iVar1;
  int iVar2;
  int iVar3;
  code *pcVar4;
  undefined4 uVar5;
  uint uVar6;
  undefined4 local_4a0;
  undefined4 local_49c;
  undefined4 uStack_498;
  undefined4 uStack_494;
  undefined4 uStack_490;
  undefined4 local_48c;
  undefined4 uStack_488;
  undefined4 uStack_484;
  undefined4 uStack_480;
  undefined4 local_47c;
  undefined4 uStack_478;
  undefined4 uStack_474;
  undefined4 uStack_470;
  undefined4 local_46c;
  undefined4 uStack_468;
  undefined4 uStack_464;
  undefined4 local_460;
  undefined4 local_45c;
  undefined1 auStack_260 [56];
  undefined4 local_228;
  
  pcVar4 = *(code **)(param_1 + 0xc);
  uVar5 = *(undefined4 *)(param_1 + 0x18);
  local_49c = *(undefined4 *)(param_2 + 4);
  uStack_498 = *(undefined4 *)(param_2 + 8);
  uStack_494 = *(undefined4 *)(param_2 + 0xc);
  uStack_490 = *(undefined4 *)(param_2 + 0x10);
  local_48c = *(undefined4 *)(param_2 + 0x14);
  uStack_488 = *(undefined4 *)(param_2 + 0x18);
  uStack_484 = *(undefined4 *)(param_2 + 0x1c);
  uStack_480 = *(undefined4 *)(param_2 + 0x20);
  local_47c = *(undefined4 *)(param_2 + 0x24);
  uStack_478 = *(undefined4 *)(param_2 + 0x28);
  uStack_474 = *(undefined4 *)(param_2 + 0x2c);
  uStack_470 = *(undefined4 *)(param_2 + 0x30);
  local_46c = *(undefined4 *)(param_2 + 0x34);
  uStack_468 = *(undefined4 *)(param_2 + 0x38);
  uStack_464 = *(undefined4 *)(param_2 + 0x3c);
  local_460 = *(undefined4 *)(param_2 + 0x40);
  iVar3 = 0;
  local_4a0 = 0;
  do {
    iVar1 = FUN_00021890(param_1,local_460);
    if (param_3 == 0) {
      uVar6 = 9;
    }
    else {
      uVar6 = 10;
    }
    if (iVar1 == 0) {
      *(undefined4 *)(param_1 + 0x14) = local_460;
      memcpy(auStack_260,&local_4a0,0x240);
      iVar3 = (**(code **)(param_1 + 0x10))(uVar6,param_1,auStack_260);
      local_45c = local_228;
    }
    else {
      uVar6 = uVar6 | 0x10;
      local_45c = uStack_468;
    }
    iVar2 = (*pcVar4)(1,uVar6,param_1,param_1,&local_4a0,uVar5);
    if (iVar2 != 0) {
      return 9;
    }
    if (iVar1 != 0) {
      return iVar1;
    }
    memcpy(&local_4a0,auStack_260,0x240);
    param_3 = 0;
  } while (iVar3 == 8);
  if (iVar3 == 7) {
    restore_core_regs(&local_49c);
  }
  return 9;
}


// ===== FUN_00021be4 @ 00021be4 =====

undefined4 FUN_00021be4(int param_1,uint param_2,undefined4 param_3,undefined4 *param_4)

{
  int iVar1;
  undefined4 uVar2;
  uint uVar3;
  code *pcVar4;
  bool bVar5;
  ulonglong uVar6;
  
  do {
    iVar1 = FUN_00021890(param_1,*(undefined4 *)(param_2 + 0x40));
    if (iVar1 != 0) goto LAB_00021c30;
    *(undefined4 *)(param_1 + 0x14) = *(undefined4 *)(param_2 + 0x40);
    pcVar4 = *(code **)(param_1 + 0x10);
    uVar3 = param_2;
    iVar1 = (*pcVar4)(1,param_1);
  } while (iVar1 == 8);
  if (iVar1 == 7) {
    uVar6 = restore_core_regs(param_2 + 4);
    if ((int)(uVar6 >> 0x20) == 0) {
      bVar5 = uVar3 == 0xf;
      if (uVar3 < 0x10) {
        bVar5 = pcVar4 == (code *)0x0;
      }
      if (bVar5) {
        uVar2 = 0;
        *param_4 = *(undefined4 *)((int)uVar6 + uVar3 * 4 + 4);
      }
      else {
        uVar2 = 2;
      }
      return uVar2;
    }
    if (uVar6 < 0x500000000) {
      uVar2 = 1;
    }
    else {
      uVar2 = 2;
    }
    return uVar2;
  }
LAB_00021c30:
                    /* WARNING: Subroutine does not return */
  abort();
}


// ===== _Unwind_VRS_Get @ 00021c3c =====

undefined4 _Unwind_VRS_Get(int param_1,uint param_2,uint param_3,int param_4,undefined4 *param_5)

{
  undefined4 uVar1;
  bool bVar2;
  
  if (param_2 == 0) {
    bVar2 = param_3 == 0xf;
    if (param_3 < 0x10) {
      bVar2 = param_4 == 0;
    }
    if (bVar2) {
      uVar1 = 0;
      *param_5 = *(undefined4 *)(param_1 + param_3 * 4 + 4);
    }
    else {
      uVar1 = 2;
    }
    return uVar1;
  }
  if (param_2 < 5) {
    uVar1 = 1;
  }
  else {
    uVar1 = 2;
  }
  return uVar1;
}


// ===== FUN_00021c80 @ 00021c80 =====

undefined4 FUN_00021c80(undefined4 param_1,undefined4 param_2,undefined4 param_3,undefined4 param_4)

{
  undefined4 local_c;
  
  local_c = param_4;
  _Unwind_VRS_Get(param_1,0,param_2,0,&local_c,param_2,param_3);
  return local_c;
}


// ===== _Unwind_VRS_Set @ 00021ca8 =====

undefined4 _Unwind_VRS_Set(int param_1,uint param_2,uint param_3,int param_4,undefined4 *param_5)

{
  undefined4 uVar1;
  bool bVar2;
  
  if (param_2 == 0) {
    bVar2 = param_3 == 0xf;
    if (param_3 < 0x10) {
      bVar2 = param_4 == 0;
    }
    if (bVar2) {
      uVar1 = 0;
      *(undefined4 *)(param_1 + param_3 * 4 + 4) = *param_5;
    }
    else {
      uVar1 = 2;
    }
    return uVar1;
  }
  if (param_2 < 5) {
    uVar1 = 1;
  }
  else {
    uVar1 = 2;
  }
  return uVar1;
}


// ===== FUN_00021cec @ 00021cec =====

void FUN_00021cec(undefined4 param_1,undefined4 param_2,undefined4 param_3)

{
  undefined4 local_c;
  
  local_c = param_3;
  _Unwind_VRS_Set(param_1,0,param_2,0,&local_c,param_2,param_3);
  return;
}


// ===== __aeabi_unwind_cpp_pr2 @ 000220ac =====

/* WARNING: Removing unreachable block (ram,0x00021d4c) */
/* WARNING: Removing unreachable block (ram,0x00021db0) */

undefined4 __aeabi_unwind_cpp_pr2(uint param_1,int param_2,undefined4 param_3)

{
  bool bVar1;
  uint uVar2;
  int iVar3;
  uint *puVar4;
  int iVar5;
  undefined4 uVar6;
  uint uVar7;
  uint *puVar8;
  uint uVar9;
  uint uVar10;
  bool bVar11;
  int iVar12;
  uint uVar13;
  uint *puVar14;
  int iStack_38;
  int iStack_34;
  uint *puStack_30;
  undefined1 uStack_2c;
  undefined1 uStack_2b;
  
  puStack_30 = *(uint **)(param_2 + 0x4c) + 1;
  uVar7 = **(uint **)(param_2 + 0x4c);
  uVar10 = param_1 & 3;
  iStack_34 = uVar7 << 0x10;
  puVar8 = puStack_30 + (uVar7 >> 0x10 & 0xff);
  uStack_2b = (undefined1)(uVar7 >> 0x10);
  uStack_2c = 2;
  if (uVar10 == 2) {
    puVar8 = *(uint **)(param_2 + 0x38);
  }
  if ((*(uint *)(param_2 + 0x50) & 1) == 0) {
    iVar5 = param_2 + 0x58;
    bVar11 = false;
LAB_00022038:
    do {
      while( true ) {
        uVar7 = *puVar8;
        if (uVar7 == 0) goto LAB_00022044;
        uVar13 = puVar8[1];
        puVar4 = puVar8 + 2;
        uVar9 = (uVar13 & 0xfffffffe) + *(int *)(param_2 + 0x48);
        uVar2 = FUN_00021c80(param_3,0xf);
        if (uVar2 < uVar9) {
          bVar1 = false;
        }
        else if (uVar2 < uVar9 + (uVar7 & 0xfffffffe)) {
          bVar1 = true;
        }
        else {
          bVar1 = false;
        }
        uVar7 = uVar7 & 1 | (uVar13 & 1) << 1;
        if (uVar7 != 1) break;
        if (uVar10 == 0) {
          if (bVar1) {
            uVar7 = puVar8[3];
            if (uVar7 == 0xfffffffe) {
              return 9;
            }
            iStack_38 = iVar5;
            if (uVar7 != 0xffffffff) {
              if (uVar7 == 0) {
                uVar6 = 0;
              }
              else {
                uVar6 = *(undefined4 *)((int)puVar4 + uVar7 + 4);
              }
              iVar3 = __cxa_type_match(param_2,uVar6,*puVar4 >> 0x1f,&iStack_38);
              if (iVar3 == 0) {
                iStack_38 = 0;
              }
            }
            if (iStack_38 != 0) {
LAB_00021f78:
              uVar6 = FUN_00021c80(param_3,0xd);
              *(int *)(param_2 + 0x24) = iStack_38;
              *(uint **)(param_2 + 0x28) = puVar4;
              *(undefined4 *)(param_2 + 0x20) = uVar6;
              return 6;
            }
          }
        }
        else {
          iVar12 = *(int *)(param_2 + 0x20);
          iVar3 = FUN_00021c80(param_3,0xd);
          if ((iVar12 == iVar3) && (puVar4 == *(uint **)(param_2 + 0x28))) {
LAB_00021ff0:
            uVar6 = FUN_00021878(puVar4);
            FUN_00021cec(param_3,0xf,uVar6);
            uVar6 = 0;
            goto LAB_00022090;
          }
        }
        puVar8 = puVar8 + 4;
      }
      if (uVar7 != 0) {
        if (uVar7 != 2) {
          return 9;
        }
        uVar7 = *puVar4 & 0x7fffffff;
        if (uVar10 == 0) {
          if ((bVar1) && ((param_1 & 8) == 0 || uVar7 == 0)) {
            uVar2 = 0;
            puVar14 = puVar4;
            do {
              uVar9 = uVar2;
              if (uVar9 == uVar7) goto LAB_00021f78;
              puVar14 = puVar14 + 1;
              uVar2 = *puVar14;
              if (uVar2 != 0) {
                uVar2 = *(uint *)(uVar2 + (int)puVar14);
              }
              iStack_38 = iVar5;
              iVar3 = __cxa_type_match(param_2,uVar2,0,&iStack_38);
              uVar2 = uVar9 + 1;
            } while (iVar3 == 0);
            if (uVar9 == uVar7) goto LAB_00021f78;
          }
        }
        else {
          iVar12 = *(int *)(param_2 + 0x20);
          iVar3 = FUN_00021c80(param_3,0xd);
          if ((iVar12 == iVar3) && (puVar4 == *(uint **)(param_2 + 0x28))) {
            *(undefined4 *)(param_2 + 0x30) = 4;
            *(uint *)(param_2 + 0x28) = uVar7;
            *(undefined4 *)(param_2 + 0x2c) = 0;
            *(uint **)(param_2 + 0x34) = puVar8 + 3;
            if (-1 < (int)*puVar4) {
              puVar4 = puVar4 + uVar7 + 1;
              goto LAB_00021ff0;
            }
            bVar11 = true;
          }
        }
        if ((int)*puVar4 < 0) {
          puVar4 = puVar8 + 3;
        }
        puVar8 = puVar4 + uVar7 + 1;
        goto LAB_00022038;
      }
      if (uVar10 == 0) {
        bVar1 = false;
      }
      puVar8 = puVar8 + 3;
    } while (!bVar1);
    FUN_00021878(puVar4);
    *(uint **)(param_2 + 0x38) = puVar8;
    iVar5 = __cxa_begin_cleanup(param_2);
    if (iVar5 == 0) {
      return 9;
    }
    uVar6 = 0xf;
  }
  else {
    bVar11 = false;
LAB_00022044:
    iVar5 = __gnu_unwind_execute(param_3,&iStack_34);
    if (iVar5 != 0) {
      return 9;
    }
    if (!bVar11) {
      return 8;
    }
    uVar6 = FUN_00021c80(param_3,0xf);
    FUN_00021cec(param_3,0xe,uVar6);
    uVar6 = 0xf;
  }
LAB_00022090:
  FUN_00021cec(param_3,uVar6);
  return 7;
}


// ===== __aeabi_unwind_cpp_pr1 @ 000220b4 =====

/* WARNING: Removing unreachable block (ram,0x00021d4c) */
/* WARNING: Removing unreachable block (ram,0x00021dac) */

undefined4 __aeabi_unwind_cpp_pr1(uint param_1,int param_2,undefined4 param_3)

{
  ushort uVar1;
  bool bVar2;
  uint uVar3;
  int iVar4;
  uint *puVar5;
  int iVar6;
  undefined4 uVar7;
  uint uVar8;
  uint *puVar9;
  uint uVar10;
  uint uVar11;
  bool bVar12;
  int iVar13;
  uint *puVar14;
  int iStack_38;
  int iStack_34;
  uint *puStack_30;
  undefined1 uStack_2c;
  undefined1 uStack_2b;
  
  puStack_30 = *(uint **)(param_2 + 0x4c) + 1;
  uVar8 = **(uint **)(param_2 + 0x4c);
  uVar11 = param_1 & 3;
  iStack_34 = uVar8 << 0x10;
  puVar9 = puStack_30 + (uVar8 >> 0x10 & 0xff);
  uStack_2b = (undefined1)(uVar8 >> 0x10);
  uStack_2c = 2;
  if (uVar11 == 2) {
    puVar9 = *(uint **)(param_2 + 0x38);
  }
  if ((*(uint *)(param_2 + 0x50) & 1) == 0) {
    iVar6 = param_2 + 0x58;
    bVar12 = false;
LAB_00022038:
    do {
      while( true ) {
        if (*puVar9 == 0) goto LAB_00022044;
        uVar1 = *(ushort *)((int)puVar9 + 2);
        uVar8 = *puVar9;
        puVar5 = puVar9 + 1;
        uVar10 = (uVar1 & 0xfffffffe) + *(int *)(param_2 + 0x48);
        uVar3 = FUN_00021c80(param_3,0xf);
        if (uVar3 < uVar10) {
          bVar2 = false;
        }
        else if (uVar3 < uVar10 + ((ushort)uVar8 & 0xfffffffe)) {
          bVar2 = true;
        }
        else {
          bVar2 = false;
        }
        uVar8 = (ushort)uVar8 & 1 | (uVar1 & 1) << 1;
        if (uVar8 != 1) break;
        if (uVar11 == 0) {
          if (bVar2) {
            uVar8 = puVar9[2];
            if (uVar8 == 0xfffffffe) {
              return 9;
            }
            iStack_38 = iVar6;
            if (uVar8 != 0xffffffff) {
              if (uVar8 == 0) {
                uVar7 = 0;
              }
              else {
                uVar7 = *(undefined4 *)((int)puVar5 + uVar8 + 4);
              }
              iVar4 = __cxa_type_match(param_2,uVar7,*puVar5 >> 0x1f,&iStack_38);
              if (iVar4 == 0) {
                iStack_38 = 0;
              }
            }
            if (iStack_38 != 0) {
LAB_00021f78:
              uVar7 = FUN_00021c80(param_3,0xd);
              *(int *)(param_2 + 0x24) = iStack_38;
              *(uint **)(param_2 + 0x28) = puVar5;
              *(undefined4 *)(param_2 + 0x20) = uVar7;
              return 6;
            }
          }
        }
        else {
          iVar13 = *(int *)(param_2 + 0x20);
          iVar4 = FUN_00021c80(param_3,0xd);
          if ((iVar13 == iVar4) && (puVar5 == *(uint **)(param_2 + 0x28))) {
LAB_00021ff0:
            uVar7 = FUN_00021878(puVar5);
            FUN_00021cec(param_3,0xf,uVar7);
            uVar7 = 0;
            goto LAB_00022090;
          }
        }
        puVar9 = puVar9 + 3;
      }
      if (uVar8 != 0) {
        if (uVar8 != 2) {
          return 9;
        }
        uVar8 = *puVar5 & 0x7fffffff;
        if (uVar11 == 0) {
          if ((bVar2) && ((param_1 & 8) == 0 || uVar8 == 0)) {
            uVar3 = 0;
            puVar14 = puVar5;
            do {
              uVar10 = uVar3;
              if (uVar10 == uVar8) goto LAB_00021f78;
              puVar14 = puVar14 + 1;
              uVar3 = *puVar14;
              if (uVar3 != 0) {
                uVar3 = *(uint *)(uVar3 + (int)puVar14);
              }
              iStack_38 = iVar6;
              iVar4 = __cxa_type_match(param_2,uVar3,0,&iStack_38);
              uVar3 = uVar10 + 1;
            } while (iVar4 == 0);
            if (uVar10 == uVar8) goto LAB_00021f78;
          }
        }
        else {
          iVar13 = *(int *)(param_2 + 0x20);
          iVar4 = FUN_00021c80(param_3,0xd);
          if ((iVar13 == iVar4) && (puVar5 == *(uint **)(param_2 + 0x28))) {
            *(undefined4 *)(param_2 + 0x30) = 4;
            *(uint *)(param_2 + 0x28) = uVar8;
            *(undefined4 *)(param_2 + 0x2c) = 0;
            *(uint **)(param_2 + 0x34) = puVar9 + 2;
            if (-1 < (int)*puVar5) {
              puVar5 = puVar5 + uVar8 + 1;
              goto LAB_00021ff0;
            }
            bVar12 = true;
          }
        }
        if ((int)*puVar5 < 0) {
          puVar5 = puVar9 + 2;
        }
        puVar9 = puVar5 + uVar8 + 1;
        goto LAB_00022038;
      }
      if (uVar11 == 0) {
        bVar2 = false;
      }
      puVar9 = puVar9 + 2;
    } while (!bVar2);
    FUN_00021878(puVar5);
    *(uint **)(param_2 + 0x38) = puVar9;
    iVar6 = __cxa_begin_cleanup(param_2);
    if (iVar6 == 0) {
      return 9;
    }
    uVar7 = 0xf;
  }
  else {
    bVar12 = false;
LAB_00022044:
    iVar6 = __gnu_unwind_execute(param_3,&iStack_34);
    if (iVar6 != 0) {
      return 9;
    }
    if (!bVar12) {
      return 8;
    }
    uVar7 = FUN_00021c80(param_3,0xf);
    FUN_00021cec(param_3,0xe,uVar7);
    uVar7 = 0xf;
  }
LAB_00022090:
  FUN_00021cec(param_3,uVar7);
  return 7;
}


// ===== __aeabi_unwind_cpp_pr0 @ 000220bc =====

/* WARNING: Removing unreachable block (ram,0x00021d64) */
/* WARNING: Removing unreachable block (ram,0x00021dac) */

undefined4 __aeabi_unwind_cpp_pr0(uint param_1,int param_2,undefined4 param_3)

{
  ushort uVar1;
  bool bVar2;
  uint uVar3;
  int iVar4;
  uint *puVar5;
  int iVar6;
  undefined4 uVar7;
  uint *puVar8;
  uint uVar9;
  uint uVar10;
  bool bVar11;
  uint uVar12;
  int iVar13;
  uint *puVar14;
  int local_38;
  int local_34;
  uint *local_30;
  undefined1 local_2c;
  undefined1 local_2b;
  
  local_30 = (uint *)(*(int **)(param_2 + 0x4c) + 1);
  uVar10 = param_1 & 3;
  local_34 = **(int **)(param_2 + 0x4c) << 8;
  local_2b = 0;
  local_2c = 3;
  puVar8 = local_30;
  if (uVar10 == 2) {
    puVar8 = *(uint **)(param_2 + 0x38);
  }
  if ((*(uint *)(param_2 + 0x50) & 1) == 0) {
    iVar6 = param_2 + 0x58;
    bVar11 = false;
LAB_00022038:
    do {
      while( true ) {
        if (*puVar8 == 0) goto LAB_00022044;
        uVar1 = *(ushort *)((int)puVar8 + 2);
        uVar12 = *puVar8;
        puVar5 = puVar8 + 1;
        uVar9 = (uVar1 & 0xfffffffe) + *(int *)(param_2 + 0x48);
        uVar3 = FUN_00021c80(param_3,0xf);
        if (uVar3 < uVar9) {
          bVar2 = false;
        }
        else if (uVar3 < uVar9 + ((ushort)uVar12 & 0xfffffffe)) {
          bVar2 = true;
        }
        else {
          bVar2 = false;
        }
        uVar12 = (ushort)uVar12 & 1 | (uVar1 & 1) << 1;
        if (uVar12 != 1) break;
        if (uVar10 == 0) {
          if (bVar2) {
            uVar12 = puVar8[2];
            if (uVar12 == 0xfffffffe) {
              return 9;
            }
            local_38 = iVar6;
            if (uVar12 != 0xffffffff) {
              if (uVar12 == 0) {
                uVar7 = 0;
              }
              else {
                uVar7 = *(undefined4 *)((int)puVar5 + uVar12 + 4);
              }
              iVar4 = __cxa_type_match(param_2,uVar7,*puVar5 >> 0x1f,&local_38);
              if (iVar4 == 0) {
                local_38 = 0;
              }
            }
            if (local_38 != 0) {
LAB_00021f78:
              uVar7 = FUN_00021c80(param_3,0xd);
              *(int *)(param_2 + 0x24) = local_38;
              *(uint **)(param_2 + 0x28) = puVar5;
              *(undefined4 *)(param_2 + 0x20) = uVar7;
              return 6;
            }
          }
        }
        else {
          iVar13 = *(int *)(param_2 + 0x20);
          iVar4 = FUN_00021c80(param_3,0xd);
          if ((iVar13 == iVar4) && (puVar5 == *(uint **)(param_2 + 0x28))) {
LAB_00021ff0:
            uVar7 = FUN_00021878(puVar5);
            FUN_00021cec(param_3,0xf,uVar7);
            uVar7 = 0;
            goto LAB_00022090;
          }
        }
        puVar8 = puVar8 + 3;
      }
      if (uVar12 != 0) {
        if (uVar12 != 2) {
          return 9;
        }
        uVar12 = *puVar5 & 0x7fffffff;
        if (uVar10 == 0) {
          if ((bVar2) && ((param_1 & 8) == 0 || uVar12 == 0)) {
            uVar3 = 0;
            puVar14 = puVar5;
            do {
              uVar9 = uVar3;
              if (uVar9 == uVar12) goto LAB_00021f78;
              puVar14 = puVar14 + 1;
              uVar3 = *puVar14;
              if (uVar3 != 0) {
                uVar3 = *(uint *)(uVar3 + (int)puVar14);
              }
              local_38 = iVar6;
              iVar4 = __cxa_type_match(param_2,uVar3,0,&local_38);
              uVar3 = uVar9 + 1;
            } while (iVar4 == 0);
            if (uVar9 == uVar12) goto LAB_00021f78;
          }
        }
        else {
          iVar13 = *(int *)(param_2 + 0x20);
          iVar4 = FUN_00021c80(param_3,0xd);
          if ((iVar13 == iVar4) && (puVar5 == *(uint **)(param_2 + 0x28))) {
            *(undefined4 *)(param_2 + 0x30) = 4;
            *(uint *)(param_2 + 0x28) = uVar12;
            *(undefined4 *)(param_2 + 0x2c) = 0;
            *(uint **)(param_2 + 0x34) = puVar8 + 2;
            if (-1 < (int)*puVar5) {
              puVar5 = puVar5 + uVar12 + 1;
              goto LAB_00021ff0;
            }
            bVar11 = true;
          }
        }
        if ((int)*puVar5 < 0) {
          puVar5 = puVar8 + 2;
        }
        puVar8 = puVar5 + uVar12 + 1;
        goto LAB_00022038;
      }
      if (uVar10 == 0) {
        bVar2 = false;
      }
      puVar8 = puVar8 + 2;
    } while (!bVar2);
    FUN_00021878(puVar5);
    *(uint **)(param_2 + 0x38) = puVar8;
    iVar6 = __cxa_begin_cleanup(param_2);
    if (iVar6 == 0) {
      return 9;
    }
    uVar7 = 0xf;
  }
  else {
    bVar11 = false;
LAB_00022044:
    iVar6 = __gnu_unwind_execute(param_3,&local_34);
    if (iVar6 != 0) {
      return 9;
    }
    if (!bVar11) {
      return 8;
    }
    uVar7 = FUN_00021c80(param_3,0xf);
    FUN_00021cec(param_3,0xe,uVar7);
    uVar7 = 0xf;
  }
LAB_00022090:
  FUN_00021cec(param_3,uVar7);
  return 7;
}


// ===== _Unwind_VRS_Pop @ 000220c4 =====

undefined4 _Unwind_VRS_Pop(uint *param_1,undefined4 param_2,uint param_3,int param_4)

{
  uint uVar1;
  uint *puVar2;
  uint uVar3;
  undefined4 *puVar4;
  uint *puVar5;
  uint *puVar6;
  uint uVar7;
  undefined4 *puVar8;
  undefined4 *puVar9;
  uint uVar10;
  int iVar11;
  uint in_r12;
  bool bVar12;
  bool bVar13;
  undefined4 auStack_228 [28];
  undefined4 auStack_1b8 [4];
  undefined1 auStack_1a8 [128];
  undefined4 auStack_128 [32];
  undefined4 auStack_a8 [35];
  
  switch(param_2) {
  case 0:
    if (param_4 != 0) {
      return 2;
    }
    uVar10 = 0;
    puVar5 = (uint *)param_1[0xe];
    do {
      puVar2 = (uint *)(param_3 & 0xffff & 1 << (uVar10 & 0xff));
      bVar12 = puVar2 != (uint *)0x0;
      puVar6 = puVar5;
      if (bVar12) {
        puVar2 = param_1 + uVar10;
        puVar6 = puVar5 + 1;
        in_r12 = *puVar5;
      }
      uVar10 = uVar10 + 1;
      if (bVar12) {
        puVar2[1] = in_r12;
      }
      puVar5 = puVar6;
    } while (uVar10 != 0x10);
    if ((param_3 & 0x2000) != 0) {
      return 0;
    }
    param_1[0xe] = (uint)puVar6;
    return 0;
  case 1:
    uVar10 = param_4 - 5;
    if (uVar10 != 0) {
      uVar10 = 1;
    }
    if (param_4 != 1 && param_4 != 5) {
      return 2;
    }
    uVar1 = param_3 >> 0x10;
    param_3 = param_3 & 0xffff;
    uVar7 = param_3 + uVar1;
    if (param_4 == 1) {
      uVar3 = 0x10;
    }
    else {
      uVar3 = 0x20;
    }
    if (uVar3 < uVar7) {
      return 2;
    }
    bVar12 = param_4 == 1;
    if (uVar1 >= 0x10 && bVar12) {
      return 2;
    }
    uVar3 = param_3;
    if ((uVar1 < 0x10) && (uVar3 = 0, 0x10 < uVar7)) {
      uVar3 = uVar7 - 0x10;
    }
    uVar7 = uVar3;
    if (uVar3 != 0) {
      uVar7 = 1;
    }
    if ((uVar7 & uVar10) != 0) {
      return 2;
    }
    if ((uVar1 < 0x10) && (uVar10 = *param_1, (uVar10 & 1) != 0)) {
      *param_1 = uVar10 & 0xfffffffe;
      if (param_4 == 5) {
        *param_1 = uVar10 & 0xfffffffe | 2;
        __gnu_Unwind_Save_VFP_D();
      }
      else {
        *param_1 = uVar10 & 0xfffffffc;
        __gnu_Unwind_Save_VFP(param_1 + 0x12);
      }
    }
    if ((uVar7 != 0) && ((*param_1 & 4) != 0)) {
      *param_1 = *param_1 & 0xfffffffb;
      __gnu_Unwind_Save_VFP_D_16_to_31(param_1 + 0x34);
    }
    if (bVar12) {
      __gnu_Unwind_Save_VFP(auStack_a8);
      if (uVar7 == 0) goto LAB_00022264;
    }
    else {
      if (uVar1 < 0x10) {
        __gnu_Unwind_Save_VFP_D(auStack_a8);
      }
      if (uVar7 == 0) goto LAB_00022264;
      __gnu_Unwind_Save_VFP_D_16_to_31(auStack_1a8);
    }
    param_3 = 0x10 - uVar1;
LAB_00022264:
    puVar8 = (undefined4 *)param_1[0xe];
    if (0 < (int)param_3) {
      iVar11 = param_3 * 2;
      puVar4 = auStack_a8 + uVar1 * 2;
      puVar9 = puVar8;
      while (bVar13 = iVar11 != 0, iVar11 = iVar11 + -1, bVar13) {
        *puVar4 = *puVar9;
        puVar4 = puVar4 + 1;
        puVar9 = puVar9 + 1;
      }
      puVar8 = puVar8 + param_3 * 2;
    }
    if (uVar7 != 0) {
      uVar10 = uVar1;
      if (uVar1 < 0x10) {
        uVar10 = 0x10;
      }
      iVar11 = uVar3 * 2;
      puVar4 = auStack_228 + uVar10 * 2;
      puVar9 = puVar8;
      while (bVar13 = iVar11 != 0, iVar11 = iVar11 + -1, bVar13) {
        *puVar4 = *puVar9;
        puVar4 = puVar4 + 1;
        puVar9 = puVar9 + 1;
      }
      puVar8 = puVar8 + uVar3 * 2;
    }
    if (bVar12) {
      puVar8 = puVar8 + 1;
    }
    param_1[0xe] = (uint)puVar8;
    if (bVar12) {
      __gnu_Unwind_Restore_VFP(auStack_a8);
    }
    else {
      if (uVar1 < 0x10) {
        __gnu_Unwind_Restore_VFP_D(auStack_a8);
      }
      if (uVar7 == 0) {
        return 0;
      }
      __gnu_Unwind_Restore_VFP_D_16_to_31(auStack_1a8);
    }
    return 0;
  case 2:
    return 1;
  case 3:
    if (param_4 == 3) {
      uVar10 = param_3 & 0xffff;
      if (uVar10 + (param_3 >> 0x10) < 0x11) {
        if ((*param_1 & 8) != 0) {
          *param_1 = *param_1 & 0xfffffff7;
          __gnu_Unwind_Save_WMMXD(param_1 + 0x6c);
        }
        __gnu_Unwind_Save_WMMXD(auStack_128);
        puVar9 = (undefined4 *)param_1[0xe];
        puVar8 = puVar9;
        puVar4 = auStack_128 + (param_3 >> 0x10) * 2;
        for (iVar11 = uVar10 * 2; iVar11 != 0; iVar11 = iVar11 + -1) {
          *puVar4 = *puVar8;
          puVar8 = puVar8 + 1;
          puVar4 = puVar4 + 1;
        }
        param_1[0xe] = (uint)(puVar9 + uVar10 * 2);
        __gnu_Unwind_Restore_WMMXD(auStack_128);
        return 0;
      }
    }
    break;
  case 4:
    bVar12 = param_3 == 0x10;
    if (param_3 < 0x11) {
      bVar12 = param_4 == 0;
    }
    if (bVar12) {
      if ((*param_1 & 0x10) != 0) {
        *param_1 = *param_1 & 0xffffffef;
        __gnu_Unwind_Save_WMMXC(param_1 + 0x8c);
      }
      __gnu_Unwind_Save_WMMXC(auStack_1b8);
      puVar8 = (undefined4 *)param_1[0xe];
      uVar10 = 0;
      do {
        if ((param_3 & 1 << (uVar10 & 0xff)) != 0) {
          auStack_1b8[uVar10] = *puVar8;
          puVar8 = puVar8 + 1;
        }
        uVar10 = uVar10 + 1;
      } while (uVar10 != 4);
      param_1[0xe] = (uint)puVar8;
      __gnu_Unwind_Restore_WMMXC(auStack_1b8);
      return 0;
    }
  }
  return 2;
}


// ===== _Unwind_GetCFA @ 0002241c =====

undefined4 _Unwind_GetCFA(int param_1)

{
  return *(undefined4 *)(param_1 + 0x44);
}


// ===== __gnu_Unwind_RaiseException @ 00022424 =====

undefined4 __gnu_Unwind_RaiseException(int param_1,int param_2)

{
  int iVar1;
  undefined4 local_258;
  undefined4 local_254;
  undefined4 uStack_250;
  undefined4 uStack_24c;
  undefined4 uStack_248;
  undefined4 local_244;
  undefined4 uStack_240;
  undefined4 uStack_23c;
  undefined4 uStack_238;
  undefined4 local_234;
  undefined4 uStack_230;
  undefined4 uStack_22c;
  undefined4 uStack_228;
  undefined4 local_224;
  undefined4 uStack_220;
  undefined4 uStack_21c;
  undefined4 local_218;
  
  *(undefined4 *)(param_2 + 0x40) = *(undefined4 *)(param_2 + 0x3c);
  local_254 = *(undefined4 *)(param_2 + 4);
  uStack_250 = *(undefined4 *)(param_2 + 8);
  uStack_24c = *(undefined4 *)(param_2 + 0xc);
  uStack_248 = *(undefined4 *)(param_2 + 0x10);
  local_244 = *(undefined4 *)(param_2 + 0x14);
  uStack_240 = *(undefined4 *)(param_2 + 0x18);
  uStack_23c = *(undefined4 *)(param_2 + 0x1c);
  uStack_238 = *(undefined4 *)(param_2 + 0x20);
  local_234 = *(undefined4 *)(param_2 + 0x24);
  uStack_230 = *(undefined4 *)(param_2 + 0x28);
  uStack_22c = *(undefined4 *)(param_2 + 0x2c);
  uStack_228 = *(undefined4 *)(param_2 + 0x30);
  local_224 = *(undefined4 *)(param_2 + 0x34);
  uStack_220 = *(undefined4 *)(param_2 + 0x38);
  uStack_21c = *(undefined4 *)(param_2 + 0x3c);
  local_218 = *(undefined4 *)(param_2 + 0x40);
  local_258 = 0xffffffff;
  do {
    iVar1 = FUN_00021890(param_1,local_218);
    if (iVar1 != 0) {
      return 9;
    }
    iVar1 = (**(code **)(param_1 + 0x10))(0,param_1,&local_258);
  } while (iVar1 == 8);
  FUN_00021a64(&local_258);
  if (iVar1 == 6) {
    FUN_00021be4(param_1,param_2);
  }
  return 9;
}


// ===== __gnu_Unwind_ForcedUnwind @ 000224c8 =====

void __gnu_Unwind_ForcedUnwind(int param_1,undefined4 param_2,undefined4 param_3,int param_4)

{
  undefined4 uVar1;
  
  *(undefined4 *)(param_1 + 0x18) = param_3;
  uVar1 = *(undefined4 *)(param_4 + 0x3c);
  *(undefined4 *)(param_1 + 0xc) = param_2;
  *(undefined4 *)(param_4 + 0x40) = uVar1;
  FUN_00021ad0(param_1,param_4,0);
  return;
}


// ===== __gnu_Unwind_Resume @ 000224e4 =====

void __gnu_Unwind_Resume(int param_1,int param_2,undefined4 param_3,undefined4 param_4)

{
  int iVar1;
  
  *(undefined4 *)(param_2 + 0x40) = *(undefined4 *)(param_1 + 0x14);
  if (*(int *)(param_1 + 0xc) == 0) {
    iVar1 = (**(code **)(param_1 + 0x10))(2,param_1,param_2,*(code **)(param_1 + 0x10),param_4);
    if (iVar1 == 7) {
      restore_core_regs(param_2 + 4);
    }
    else if (iVar1 != 8) goto LAB_0002254c;
    FUN_00021be4(param_1,param_2);
  }
  else {
    FUN_00021ad0(param_1,param_2,1);
  }
LAB_0002254c:
                    /* WARNING: Subroutine does not return */
  abort();
}


// ===== __gnu_Unwind_Resume_or_Rethrow @ 00022550 =====

void __gnu_Unwind_Resume_or_Rethrow(int param_1,int param_2)

{
  if (*(int *)(param_1 + 0xc) == 0) {
    __gnu_Unwind_RaiseException();
    return;
  }
  *(undefined4 *)(param_2 + 0x40) = *(undefined4 *)(param_2 + 0x3c);
  FUN_00021ad0(param_1,param_2,0);
  return;
}


// ===== _Unwind_Complete @ 00022570 =====

void _Unwind_Complete(void)

{
  return;
}


// ===== _Unwind_DeleteException @ 00022574 =====

void _Unwind_DeleteException(int param_1,undefined4 param_2,undefined4 param_3,undefined4 param_4)

{
  code *pcVar1;
  
  pcVar1 = *(code **)(param_1 + 8);
  if (pcVar1 == (code *)0x0) {
    return;
  }
  (*pcVar1)(1,param_1,param_3,pcVar1,param_4);
  return;
}


// ===== __gnu_Unwind_Backtrace @ 00022594 =====

int __gnu_Unwind_Backtrace(code *param_1,undefined4 param_2,int param_3)

{
  int iVar1;
  undefined1 auStack_2a8 [16];
  code *local_298;
  undefined4 local_250;
  undefined4 local_24c;
  undefined4 uStack_248;
  undefined4 uStack_244;
  undefined4 uStack_240;
  undefined4 local_23c;
  undefined4 uStack_238;
  undefined4 uStack_234;
  undefined4 uStack_230;
  undefined4 local_22c;
  undefined4 uStack_228;
  undefined4 uStack_224;
  undefined4 uStack_220;
  undefined4 local_21c;
  undefined4 uStack_218;
  undefined4 uStack_214;
  undefined4 local_210;
  
  *(undefined4 *)(param_3 + 0x40) = *(undefined4 *)(param_3 + 0x3c);
  local_24c = *(undefined4 *)(param_3 + 4);
  uStack_248 = *(undefined4 *)(param_3 + 8);
  uStack_244 = *(undefined4 *)(param_3 + 0xc);
  uStack_240 = *(undefined4 *)(param_3 + 0x10);
  local_23c = *(undefined4 *)(param_3 + 0x14);
  uStack_238 = *(undefined4 *)(param_3 + 0x18);
  uStack_234 = *(undefined4 *)(param_3 + 0x1c);
  uStack_230 = *(undefined4 *)(param_3 + 0x20);
  local_22c = *(undefined4 *)(param_3 + 0x24);
  uStack_228 = *(undefined4 *)(param_3 + 0x28);
  uStack_224 = *(undefined4 *)(param_3 + 0x2c);
  uStack_220 = *(undefined4 *)(param_3 + 0x30);
  local_21c = *(undefined4 *)(param_3 + 0x34);
  uStack_218 = *(undefined4 *)(param_3 + 0x38);
  uStack_214 = *(undefined4 *)(param_3 + 0x3c);
  local_210 = *(undefined4 *)(param_3 + 0x40);
  local_250 = 0xffffffff;
  do {
    iVar1 = FUN_00021890(auStack_2a8,local_210);
    if (iVar1 != 0) {
LAB_0002263c:
      iVar1 = 9;
      break;
    }
    FUN_00021cec(&local_250,0xc,auStack_2a8);
    iVar1 = (*param_1)(&local_250,param_2);
    if (iVar1 != 0) goto LAB_0002263c;
    iVar1 = (*local_298)(8,auStack_2a8,&local_250);
  } while (iVar1 != 9 && iVar1 != 5);
  FUN_00021a64(&local_250);
  return iVar1;
}


// ===== restore_core_regs @ 00022654 =====

undefined8 restore_core_regs(undefined8 *param_1)

{
  return *param_1;
}


// ===== __gnu_Unwind_Restore_VFP @ 00022668 =====

undefined8 __gnu_Unwind_Restore_VFP(undefined8 *param_1)

{
  return *param_1;
}


// ===== __gnu_Unwind_Save_VFP @ 00022670 =====

void __gnu_Unwind_Save_VFP(undefined8 *param_1)

{
  undefined8 in_d0;
  undefined8 in_d1;
  undefined8 in_d2;
  undefined8 in_d3;
  undefined8 in_d4;
  undefined8 in_d5;
  undefined8 in_d6;
  undefined8 in_d7;
  undefined8 unaff_d8;
  undefined8 unaff_d9;
  undefined8 unaff_d10;
  undefined8 unaff_d11;
  undefined8 unaff_d12;
  undefined8 unaff_d13;
  undefined8 unaff_d14;
  undefined8 unaff_d15;
  
  *param_1 = in_d0;
  param_1[1] = in_d1;
  param_1[2] = in_d2;
  param_1[3] = in_d3;
  param_1[4] = in_d4;
  param_1[5] = in_d5;
  param_1[6] = in_d6;
  param_1[7] = in_d7;
  param_1[8] = unaff_d8;
  param_1[9] = unaff_d9;
  param_1[10] = unaff_d10;
  param_1[0xb] = unaff_d11;
  param_1[0xc] = unaff_d12;
  param_1[0xd] = unaff_d13;
  param_1[0xe] = unaff_d14;
  param_1[0xf] = unaff_d15;
  return;
}


// ===== __gnu_Unwind_Restore_VFP_D @ 00022678 =====

undefined8 __gnu_Unwind_Restore_VFP_D(undefined8 *param_1)

{
  return *param_1;
}


// ===== __gnu_Unwind_Save_VFP_D @ 00022680 =====

void __gnu_Unwind_Save_VFP_D(undefined8 *param_1)

{
  undefined8 in_d0;
  undefined8 in_d1;
  undefined8 in_d2;
  undefined8 in_d3;
  undefined8 in_d4;
  undefined8 in_d5;
  undefined8 in_d6;
  undefined8 in_d7;
  undefined8 unaff_d8;
  undefined8 unaff_d9;
  undefined8 unaff_d10;
  undefined8 unaff_d11;
  undefined8 unaff_d12;
  undefined8 unaff_d13;
  undefined8 unaff_d14;
  undefined8 unaff_d15;
  
  *param_1 = in_d0;
  param_1[1] = in_d1;
  param_1[2] = in_d2;
  param_1[3] = in_d3;
  param_1[4] = in_d4;
  param_1[5] = in_d5;
  param_1[6] = in_d6;
  param_1[7] = in_d7;
  param_1[8] = unaff_d8;
  param_1[9] = unaff_d9;
  param_1[10] = unaff_d10;
  param_1[0xb] = unaff_d11;
  param_1[0xc] = unaff_d12;
  param_1[0xd] = unaff_d13;
  param_1[0xe] = unaff_d14;
  param_1[0xf] = unaff_d15;
  return;
}


// ===== __gnu_Unwind_Restore_VFP_D_16_to_31 @ 00022688 =====

void __gnu_Unwind_Restore_VFP_D_16_to_31(void)

{
  return;
}


// ===== __gnu_Unwind_Save_VFP_D_16_to_31 @ 00022690 =====

void __gnu_Unwind_Save_VFP_D_16_to_31(undefined8 *param_1)

{
  undefined8 in_d16;
  undefined8 in_d17;
  undefined8 in_d18;
  undefined8 in_d19;
  undefined8 in_d20;
  undefined8 in_d21;
  undefined8 in_d22;
  undefined8 in_d23;
  undefined8 in_d24;
  undefined8 in_d25;
  undefined8 in_d26;
  undefined8 in_d27;
  undefined8 in_d28;
  undefined8 in_d29;
  undefined8 in_d30;
  undefined8 in_d31;
  
  *param_1 = in_d16;
  param_1[1] = in_d17;
  param_1[2] = in_d18;
  param_1[3] = in_d19;
  param_1[4] = in_d20;
  param_1[5] = in_d21;
  param_1[6] = in_d22;
  param_1[7] = in_d23;
  param_1[8] = in_d24;
  param_1[9] = in_d25;
  param_1[10] = in_d26;
  param_1[0xb] = in_d27;
  param_1[0xc] = in_d28;
  param_1[0xd] = in_d29;
  param_1[0xe] = in_d30;
  param_1[0xf] = in_d31;
  return;
}


// ===== __gnu_Unwind_Restore_WMMXD @ 00022698 =====

int __gnu_Unwind_Restore_WMMXD(int param_1)

{
  undefined4 in_cr0;
  undefined4 in_cr1;
  undefined4 in_cr2;
  undefined4 in_cr3;
  undefined4 in_cr4;
  undefined4 in_cr5;
  undefined4 in_cr6;
  undefined4 in_cr7;
  undefined4 in_cr8;
  undefined4 in_cr9;
  undefined4 in_cr10;
  undefined4 in_cr11;
  undefined4 in_cr12;
  undefined4 in_cr13;
  undefined4 in_cr14;
  undefined4 in_cr15;
  
  coprocessor_loadlong(1,in_cr0,param_1);
  coprocessor_loadlong(1,in_cr1,param_1 + 8);
  coprocessor_loadlong(1,in_cr2,param_1 + 0x10);
  coprocessor_loadlong(1,in_cr3,param_1 + 0x18);
  coprocessor_loadlong(1,in_cr4,param_1 + 0x20);
  coprocessor_loadlong(1,in_cr5,param_1 + 0x28);
  coprocessor_loadlong(1,in_cr6,param_1 + 0x30);
  coprocessor_loadlong(1,in_cr7,param_1 + 0x38);
  coprocessor_loadlong(1,in_cr8,param_1 + 0x40);
  coprocessor_loadlong(1,in_cr9,param_1 + 0x48);
  coprocessor_loadlong(1,in_cr10,param_1 + 0x50);
  coprocessor_loadlong(1,in_cr11,param_1 + 0x58);
  coprocessor_loadlong(1,in_cr12,param_1 + 0x60);
  coprocessor_loadlong(1,in_cr13,param_1 + 0x68);
  coprocessor_loadlong(1,in_cr14,param_1 + 0x70);
  coprocessor_loadlong(1,in_cr15,param_1 + 0x78);
  return param_1 + 0x80;
}


// ===== __gnu_Unwind_Save_WMMXD @ 000226dc =====

int __gnu_Unwind_Save_WMMXD(int param_1)

{
  undefined4 in_cr0;
  undefined4 in_cr1;
  undefined4 in_cr2;
  undefined4 in_cr3;
  undefined4 in_cr4;
  undefined4 in_cr5;
  undefined4 in_cr6;
  undefined4 in_cr7;
  undefined4 in_cr8;
  undefined4 in_cr9;
  undefined4 in_cr10;
  undefined4 in_cr11;
  undefined4 in_cr12;
  undefined4 in_cr13;
  undefined4 in_cr14;
  undefined4 in_cr15;
  
  coprocessor_storelong(1,in_cr0,param_1);
  coprocessor_storelong(1,in_cr1,param_1 + 8);
  coprocessor_storelong(1,in_cr2,param_1 + 0x10);
  coprocessor_storelong(1,in_cr3,param_1 + 0x18);
  coprocessor_storelong(1,in_cr4,param_1 + 0x20);
  coprocessor_storelong(1,in_cr5,param_1 + 0x28);
  coprocessor_storelong(1,in_cr6,param_1 + 0x30);
  coprocessor_storelong(1,in_cr7,param_1 + 0x38);
  coprocessor_storelong(1,in_cr8,param_1 + 0x40);
  coprocessor_storelong(1,in_cr9,param_1 + 0x48);
  coprocessor_storelong(1,in_cr10,param_1 + 0x50);
  coprocessor_storelong(1,in_cr11,param_1 + 0x58);
  coprocessor_storelong(1,in_cr12,param_1 + 0x60);
  coprocessor_storelong(1,in_cr13,param_1 + 0x68);
  coprocessor_storelong(1,in_cr14,param_1 + 0x70);
  coprocessor_storelong(1,in_cr15,param_1 + 0x78);
  return param_1 + 0x80;
}


// ===== __gnu_Unwind_Restore_WMMXC @ 00022720 =====

int __gnu_Unwind_Restore_WMMXC(int param_1)

{
  undefined4 in_cr8;
  undefined4 in_cr9;
  undefined4 in_cr10;
  undefined4 in_cr11;
  
  coprocessor_load2(1,in_cr8,param_1);
  coprocessor_load2(1,in_cr9,param_1 + 4);
  coprocessor_load2(1,in_cr10,param_1 + 8);
  coprocessor_load2(1,in_cr11,param_1 + 0xc);
  return param_1 + 0x10;
}


// ===== __gnu_Unwind_Save_WMMXC @ 00022734 =====

int __gnu_Unwind_Save_WMMXC(int param_1)

{
  undefined4 in_cr8;
  undefined4 in_cr9;
  undefined4 in_cr10;
  undefined4 in_cr11;
  
  coprocessor_store2(1,in_cr8,param_1);
  coprocessor_store2(1,in_cr9,param_1 + 4);
  coprocessor_store2(1,in_cr10,param_1 + 8);
  coprocessor_store2(1,in_cr11,param_1 + 0xc);
  return param_1 + 0x10;
}


// ===== ___Unwind_RaiseException @ 00022748 =====

void ___Unwind_RaiseException
               (undefined4 param_1,undefined4 param_2,undefined4 param_3,undefined4 param_4)

{
  undefined4 uStack_44;
  undefined4 uStack_40;
  undefined4 uStack_3c;
  undefined4 uStack_38;
  undefined4 uStack_34;
  
  uStack_44 = 0;
  uStack_40 = param_1;
  uStack_3c = param_2;
  uStack_38 = param_3;
  uStack_34 = param_4;
  __gnu_Unwind_RaiseException(param_1,&uStack_44,param_3,0,param_3);
  return;
}


// ===== ___Unwind_Resume @ 0002276c =====

void ___Unwind_Resume(undefined4 param_1,undefined4 param_2,undefined4 param_3,undefined4 param_4)

{
  undefined4 uStack_44;
  undefined4 uStack_40;
  undefined4 uStack_3c;
  undefined4 uStack_38;
  undefined4 uStack_34;
  
  uStack_44 = 0;
  uStack_40 = param_1;
  uStack_3c = param_2;
  uStack_38 = param_3;
  uStack_34 = param_4;
  __gnu_Unwind_Resume(param_1,&uStack_44,param_3,0,param_3);
  return;
}


// ===== _Unwind_Resume_or_Rethrow @ 00022790 =====

void _Unwind_Resume_or_Rethrow
               (undefined4 param_1,undefined4 param_2,undefined4 param_3,undefined4 param_4)

{
  undefined4 uStack_44;
  undefined4 uStack_40;
  undefined4 uStack_3c;
  undefined4 uStack_38;
  undefined4 uStack_34;
  
  uStack_44 = 0;
  uStack_40 = param_1;
  uStack_3c = param_2;
  uStack_38 = param_3;
  uStack_34 = param_4;
  __gnu_Unwind_Resume_or_Rethrow(param_1,&uStack_44,param_3,0,param_3);
  return;
}


// ===== _Unwind_ForcedUnwind @ 000227b4 =====

void _Unwind_ForcedUnwind(void)

{
  __gnu_Unwind_ForcedUnwind();
  return;
}


// ===== _Unwind_Backtrace @ 000227d8 =====

void _Unwind_Backtrace(undefined4 param_1,undefined4 param_2,undefined4 param_3,undefined4 param_4)

{
  undefined4 uStack_44;
  undefined4 uStack_40;
  undefined4 uStack_3c;
  undefined4 uStack_38;
  undefined4 uStack_34;
  
  uStack_44 = 0;
  uStack_40 = param_1;
  uStack_3c = param_2;
  uStack_38 = param_3;
  uStack_34 = param_4;
  __gnu_Unwind_Backtrace(param_1,param_2,&uStack_44,0,param_3);
  return;
}


// ===== FUN_000227fc @ 000227fc =====

uint FUN_000227fc(uint *param_1)

{
  char cVar1;
  uint uVar2;
  
  if ((char)param_1[2] == '\0') {
    if (*(char *)((int)param_1 + 9) == '\0') {
      return 0xb0;
    }
    *(char *)((int)param_1 + 9) = *(char *)((int)param_1 + 9) + -1;
    *param_1 = *(uint *)param_1[1];
    param_1[1] = (uint)((uint *)param_1[1] + 1);
    cVar1 = '\x03';
  }
  else {
    cVar1 = (char)param_1[2] + -1;
  }
  *(char *)(param_1 + 2) = cVar1;
  uVar2 = *param_1;
  *param_1 = uVar2 << 8;
  return uVar2 >> 0x18;
}


// ===== __gnu_unwind_execute @ 00022854 =====

undefined4 __gnu_unwind_execute(int *param_1,undefined4 param_2,undefined4 param_3,int param_4)

{
  uint uVar1;
  undefined4 uVar2;
  uint uVar3;
  bool bVar4;
  int iVar5;
  int *piVar6;
  undefined4 uVar7;
  int local_24;
  
  bVar4 = false;
  piVar6 = param_1;
  uVar7 = param_2;
  local_24 = param_4;
LAB_0002286c:
  do {
    while( true ) {
      uVar1 = FUN_000227fc(param_2);
      if (uVar1 == 0xb0) {
        if (bVar4) {
          return 0;
        }
        _Unwind_VRS_Get(param_1,0,0xe,0,&local_24,uVar7,param_3);
        _Unwind_VRS_Set(param_1,0,0xf,0,&local_24);
        return 0;
      }
      if ((uVar1 & 0x80) != 0) break;
      _Unwind_VRS_Get(param_1,0,0xd,0,&local_24,uVar7,param_3);
      iVar5 = (uVar1 & 0x3f) * 4 + 4;
      if ((uVar1 & 0x40) != 0) {
        iVar5 = -iVar5;
      }
      local_24 = local_24 + iVar5;
LAB_000229a8:
      piVar6 = &local_24;
      _Unwind_VRS_Set(param_1,0,0xd,0);
    }
    uVar3 = uVar1 & 0xf0;
    if (uVar3 == 0x80) {
      uVar3 = FUN_000227fc(param_2);
      uVar3 = uVar3 | uVar1 << 8;
      if (uVar3 == 0x8000) {
        return 9;
      }
      iVar5 = _Unwind_VRS_Pop(param_1,0,(uVar3 << 0x14) >> 0x10,0,piVar6);
      if (iVar5 != 0) {
        return 9;
      }
      if ((uVar3 & 0x800) != 0) {
        bVar4 = true;
      }
      goto LAB_0002286c;
    }
    if (uVar3 == 0x90) {
      uVar1 = uVar1 & 0xf;
      if (uVar1 == 0xd || uVar1 == 0xf) {
        return 9;
      }
      _Unwind_VRS_Get(param_1,0,uVar1,0,&local_24,uVar7,param_3);
      goto LAB_000229a8;
    }
    if (uVar3 == 0xa0) {
      uVar2 = 0;
    }
    else if (uVar3 == 0xb0) {
      if (uVar1 == 0xb1) {
        uVar1 = FUN_000227fc(param_2);
        if (uVar1 == 0) {
          return 9;
        }
        if ((uVar1 & 0xf0) != 0) {
          return 9;
        }
        uVar2 = 0;
      }
      else {
        if (uVar1 == 0xb2) {
          _Unwind_VRS_Get(param_1,0,0xd,0,&local_24,uVar7,param_3);
          uVar1 = FUN_000227fc(param_2);
          uVar3 = 2;
          while ((uVar1 & 0x80) != 0) {
            local_24 = local_24 + ((uVar1 & 0x7f) << (uVar3 & 0xff));
            uVar3 = uVar3 + 7;
            uVar1 = FUN_000227fc(param_2);
          }
          local_24 = local_24 + 0x204 + ((uVar1 & 0x7f) << (uVar3 & 0xff));
          goto LAB_000229a8;
        }
        if (uVar1 == 0xb3) {
          FUN_000227fc(param_2);
          uVar2 = 1;
        }
        else if ((uVar1 & 0xfc) == 0xb4) {
          uVar2 = 2;
        }
        else {
          uVar2 = 1;
        }
      }
    }
    else if (uVar3 == 0xc0) {
      if (uVar1 == 0xc6) {
        FUN_000227fc(param_2);
        uVar2 = 3;
      }
      else if (uVar1 == 199) {
        uVar1 = FUN_000227fc(param_2);
        if (uVar1 == 0) {
          return 9;
        }
        if ((uVar1 & 0xf0) != 0) {
          return 9;
        }
        uVar2 = 4;
      }
      else {
        if ((uVar1 & 0xf8) != 0xc0) {
          if (uVar1 == 200) {
            FUN_000227fc(param_2);
          }
          else {
            if (uVar1 != 0xc9) {
              return 9;
            }
            FUN_000227fc(param_2);
          }
          goto LAB_00022bcc;
        }
        uVar2 = 3;
      }
    }
    else {
      if ((uVar1 & 0xf8) != 0xd0) {
        return 9;
      }
LAB_00022bcc:
      uVar2 = 1;
    }
    iVar5 = _Unwind_VRS_Pop(param_1,uVar2);
    if (iVar5 != 0) {
      return 9;
    }
  } while( true );
}


// ===== __gnu_unwind_frame @ 00022be8 =====

void __gnu_unwind_frame(int param_1,undefined4 param_2,undefined4 param_3,undefined4 param_4)

{
  int iVar1;
  int local_14;
  int local_10;
  undefined1 local_c;
  undefined1 local_b;
  undefined2 uStack_a;
  
  iVar1 = *(int *)(param_1 + 0x4c);
  local_14 = *(int *)(iVar1 + 4) << 8;
  local_10 = iVar1 + 8;
  uStack_a = (undefined2)((uint)param_4 >> 0x10);
  _local_c = CONCAT11(*(undefined1 *)(iVar1 + 7),3);
  __gnu_unwind_execute(param_2,&local_14,3,*(undefined1 *)(iVar1 + 7),param_1);
  return;
}


// ===== _Unwind_GetRegionStart @ 00022c28 =====

undefined4
_Unwind_GetRegionStart(undefined4 param_1,undefined4 param_2,undefined4 param_3,int param_4)

{
  int local_c;
  
  local_c = param_4;
  _Unwind_VRS_Get(param_1,0,0xc,0,&local_c,param_2,param_3);
  return *(undefined4 *)(local_c + 0x48);
}


// ===== _Unwind_GetLanguageSpecificData @ 00022c54 =====

int _Unwind_GetLanguageSpecificData
              (undefined4 param_1,undefined4 param_2,undefined4 param_3,int param_4)

{
  int local_c;
  
  local_c = param_4;
  _Unwind_VRS_Get(param_1,0,0xc,0,&local_c,param_2,param_3);
  return *(int *)(local_c + 0x4c) + (uint)*(byte *)(*(int *)(local_c + 0x4c) + 7) * 4 + 8;
}


// ===== _Unwind_GetDataRelBase @ 00022c8c =====

void _Unwind_GetDataRelBase(void)

{
                    /* WARNING: Subroutine does not return */
  abort();
}


// ===== _Unwind_GetTextRelBase @ 00022c94 =====

void _Unwind_GetTextRelBase(void)

{
                    /* WARNING: Subroutine does not return */
  abort();
}


// ===== __cxa_begin_cleanup @ 00022cec =====

void __cxa_begin_cleanup(void)

{
  (*(code *)((int)&DAT_00022cf8 + DAT_00022cf8))();
  return;
}


// ===== __cxa_type_match @ 00022cfc =====

void __cxa_type_match(void)

{
  (*(code *)((int)&DAT_00022d08 + DAT_00022d08))();
  return;
}


// ===== __cxa_finalize @ 0022a000 =====

/* WARNING: Control flow encountered bad instruction data */

void __cxa_finalize(void)

{
                    /* WARNING: Bad instruction - Truncating control flow here */
  halt_baddata();
}


// ===== __cxa_atexit @ 0022a004 =====

/* WARNING: Control flow encountered bad instruction data */

void __cxa_atexit(void)

{
                    /* WARNING: Bad instruction - Truncating control flow here */
  halt_baddata();
}


// ===== puts @ 0022a008 =====

/* WARNING: Control flow encountered bad instruction data */
/* WARNING: Unknown calling convention -- yet parameter storage is locked */

int puts(char *__s)

{
                    /* WARNING: Bad instruction - Truncating control flow here */
  halt_baddata();
}


// ===== abort @ 0022a00c =====

/* WARNING: Control flow encountered bad instruction data */
/* WARNING: Unknown calling convention -- yet parameter storage is locked */

void abort(void)

{
                    /* WARNING: Bad instruction - Truncating control flow here */
  halt_baddata();
}


// ===== strcmp @ 0022a010 =====

/* WARNING: Control flow encountered bad instruction data */
/* WARNING: Unknown calling convention -- yet parameter storage is locked */

int strcmp(char *__s1,char *__s2)

{
                    /* WARNING: Bad instruction - Truncating control flow here */
  halt_baddata();
}


// ===== memcpy @ 0022a014 =====

/* WARNING: Control flow encountered bad instruction data */
/* WARNING: Unknown calling convention -- yet parameter storage is locked */

void * memcpy(void *__dest,void *__src,size_t __n)

{
                    /* WARNING: Bad instruction - Truncating control flow here */
  halt_baddata();
}


// ===== strlen @ 0022a018 =====

/* WARNING: Control flow encountered bad instruction data */
/* WARNING: Unknown calling convention -- yet parameter storage is locked */

size_t strlen(char *__s)

{
                    /* WARNING: Bad instruction - Truncating control flow here */
  halt_baddata();
}


// ===== memcmp @ 0022a01c =====

/* WARNING: Control flow encountered bad instruction data */
/* WARNING: Unknown calling convention -- yet parameter storage is locked */

int memcmp(void *__s1,void *__s2,size_t __n)

{
                    /* WARNING: Bad instruction - Truncating control flow here */
  halt_baddata();
}


// ===== memmove @ 0022a020 =====

/* WARNING: Control flow encountered bad instruction data */
/* WARNING: Unknown calling convention -- yet parameter storage is locked */

void * memmove(void *__dest,void *__src,size_t __n)

{
                    /* WARNING: Bad instruction - Truncating control flow here */
  halt_baddata();
}


// ===== getenv @ 0022a024 =====

/* WARNING: Control flow encountered bad instruction data */
/* WARNING: Unknown calling convention -- yet parameter storage is locked */

char * getenv(char *__name)

{
                    /* WARNING: Bad instruction - Truncating control flow here */
  halt_baddata();
}


// ===== sprintf @ 0022a028 =====

/* WARNING: Control flow encountered bad instruction data */
/* WARNING: Unknown calling convention -- yet parameter storage is locked */

int sprintf(char *__s,char *__format,...)

{
                    /* WARNING: Bad instruction - Truncating control flow here */
  halt_baddata();
}


// ===== fopen @ 0022a02c =====

/* WARNING: Control flow encountered bad instruction data */
/* WARNING: Unknown calling convention -- yet parameter storage is locked */

FILE * fopen(char *__filename,char *__modes)

{
                    /* WARNING: Bad instruction - Truncating control flow here */
  halt_baddata();
}


// ===== malloc @ 0022a030 =====

/* WARNING: Control flow encountered bad instruction data */
/* WARNING: Unknown calling convention -- yet parameter storage is locked */

void * malloc(size_t __size)

{
                    /* WARNING: Bad instruction - Truncating control flow here */
  halt_baddata();
}


// ===== memset @ 0022a034 =====

/* WARNING: Control flow encountered bad instruction data */
/* WARNING: Unknown calling convention -- yet parameter storage is locked */

void * memset(void *__s,int __c,size_t __n)

{
                    /* WARNING: Bad instruction - Truncating control flow here */
  halt_baddata();
}


// ===== free @ 0022a038 =====

/* WARNING: Control flow encountered bad instruction data */
/* WARNING: Unknown calling convention -- yet parameter storage is locked */

void free(void *__ptr)

{
                    /* WARNING: Bad instruction - Truncating control flow here */
  halt_baddata();
}


// ===== exit @ 0022a03c =====

/* WARNING: Control flow encountered bad instruction data */
/* WARNING: Unknown calling convention -- yet parameter storage is locked */

void exit(int __status)

{
                    /* WARNING: Bad instruction - Truncating control flow here */
  halt_baddata();
}


// ===== strstr @ 0022a040 =====

/* WARNING: Control flow encountered bad instruction data */
/* WARNING: Unknown calling convention -- yet parameter storage is locked */

char * strstr(char *__haystack,char *__needle)

{
                    /* WARNING: Bad instruction - Truncating control flow here */
  halt_baddata();
}


// ===== __aeabi_atexit @ 0022a044 =====

/* WARNING: Control flow encountered bad instruction data */

void __aeabi_atexit(void)

{
                    /* WARNING: Bad instruction - Truncating control flow here */
  halt_baddata();
}


// ===== mmap @ 0022a048 =====

/* WARNING: Control flow encountered bad instruction data */
/* WARNING: Unknown calling convention -- yet parameter storage is locked */

void * mmap(void *__addr,size_t __len,int __prot,int __flags,int __fd,__off_t __offset)

{
                    /* WARNING: Bad instruction - Truncating control flow here */
  halt_baddata();
}


// ===== gettimeofday @ 0022a050 =====

/* WARNING: Control flow encountered bad instruction data */
/* WARNING: Unknown calling convention -- yet parameter storage is locked */

int gettimeofday(timeval *__tv,__timezone_ptr_t __tz)

{
                    /* WARNING: Bad instruction - Truncating control flow here */
  halt_baddata();
}


// ===== __android_log_vprint @ 0022a054 =====

/* WARNING: Control flow encountered bad instruction data */

void __android_log_vprint(void)

{
                    /* WARNING: Bad instruction - Truncating control flow here */
  halt_baddata();
}


// ===== remove @ 0022a058 =====

/* WARNING: Control flow encountered bad instruction data */
/* WARNING: Unknown calling convention -- yet parameter storage is locked */

int remove(char *__filename)

{
                    /* WARNING: Bad instruction - Truncating control flow here */
  halt_baddata();
}


// ===== fprintf @ 0022a05c =====

/* WARNING: Control flow encountered bad instruction data */
/* WARNING: Unknown calling convention -- yet parameter storage is locked */

int fprintf(FILE *__stream,char *__format,...)

{
                    /* WARNING: Bad instruction - Truncating control flow here */
  halt_baddata();
}


// ===== vfprintf @ 0022a060 =====

/* WARNING: Control flow encountered bad instruction data */
/* WARNING: Unknown calling convention -- yet parameter storage is locked */

int vfprintf(FILE *__s,char *__format,__gnuc_va_list __arg)

{
                    /* WARNING: Bad instruction - Truncating control flow here */
  halt_baddata();
}


// ===== fputc @ 0022a064 =====

/* WARNING: Control flow encountered bad instruction data */
/* WARNING: Unknown calling convention -- yet parameter storage is locked */

int fputc(int __c,FILE *__stream)

{
                    /* WARNING: Bad instruction - Truncating control flow here */
  halt_baddata();
}


// ===== fflush @ 0022a068 =====

/* WARNING: Control flow encountered bad instruction data */
/* WARNING: Unknown calling convention -- yet parameter storage is locked */

int fflush(FILE *__stream)

{
                    /* WARNING: Bad instruction - Truncating control flow here */
  halt_baddata();
}


// ===== fseek @ 0022a06c =====

/* WARNING: Control flow encountered bad instruction data */
/* WARNING: Unknown calling convention -- yet parameter storage is locked */

int fseek(FILE *__stream,long __off,int __whence)

{
                    /* WARNING: Bad instruction - Truncating control flow here */
  halt_baddata();
}


// ===== ftell @ 0022a070 =====

/* WARNING: Control flow encountered bad instruction data */
/* WARNING: Unknown calling convention -- yet parameter storage is locked */

long ftell(FILE *__stream)

{
                    /* WARNING: Bad instruction - Truncating control flow here */
  halt_baddata();
}


// ===== fread @ 0022a074 =====

/* WARNING: Control flow encountered bad instruction data */
/* WARNING: Unknown calling convention -- yet parameter storage is locked */

size_t fread(void *__ptr,size_t __size,size_t __n,FILE *__stream)

{
                    /* WARNING: Bad instruction - Truncating control flow here */
  halt_baddata();
}


// ===== fclose @ 0022a078 =====

/* WARNING: Control flow encountered bad instruction data */
/* WARNING: Unknown calling convention -- yet parameter storage is locked */

int fclose(FILE *__stream)

{
                    /* WARNING: Bad instruction - Truncating control flow here */
  halt_baddata();
}


// ===== opendir @ 0022a07c =====

/* WARNING: Control flow encountered bad instruction data */
/* WARNING: Unknown calling convention -- yet parameter storage is locked */

DIR * opendir(char *__name)

{
                    /* WARNING: Bad instruction - Truncating control flow here */
  halt_baddata();
}


// ===== readdir @ 0022a080 =====

/* WARNING: Control flow encountered bad instruction data */
/* WARNING: Unknown calling convention -- yet parameter storage is locked */

dirent * readdir(DIR *__dirp)

{
                    /* WARNING: Bad instruction - Truncating control flow here */
  halt_baddata();
}


// ===== closedir @ 0022a084 =====

/* WARNING: Control flow encountered bad instruction data */
/* WARNING: Unknown calling convention -- yet parameter storage is locked */

int closedir(DIR *__dirp)

{
                    /* WARNING: Bad instruction - Truncating control flow here */
  halt_baddata();
}


// ===== strchr @ 0022a088 =====

/* WARNING: Control flow encountered bad instruction data */
/* WARNING: Unknown calling convention -- yet parameter storage is locked */

char * strchr(char *__s,int __c)

{
                    /* WARNING: Bad instruction - Truncating control flow here */
  halt_baddata();
}


// ===== fgets @ 0022a08c =====

/* WARNING: Control flow encountered bad instruction data */
/* WARNING: Unknown calling convention -- yet parameter storage is locked */

char * fgets(char *__s,int __n,FILE *__stream)

{
                    /* WARNING: Bad instruction - Truncating control flow here */
  halt_baddata();
}


// ===== sscanf @ 0022a090 =====

/* WARNING: Control flow encountered bad instruction data */
/* WARNING: Unknown calling convention -- yet parameter storage is locked */

int sscanf(char *__s,char *__format,...)

{
                    /* WARNING: Bad instruction - Truncating control flow here */
  halt_baddata();
}


// ===== sqrtf @ 0022a094 =====

/* WARNING: Control flow encountered bad instruction data */
/* WARNING: Unknown calling convention -- yet parameter storage is locked */

float sqrtf(float __x)

{
                    /* WARNING: Bad instruction - Truncating control flow here */
  halt_baddata();
}


// ===== dlopen @ 0022a098 =====

/* WARNING: Control flow encountered bad instruction data */

void dlopen(void)

{
                    /* WARNING: Bad instruction - Truncating control flow here */
  halt_baddata();
}


// ===== dlsym @ 0022a09c =====

/* WARNING: Control flow encountered bad instruction data */

void dlsym(void)

{
                    /* WARNING: Bad instruction - Truncating control flow here */
  halt_baddata();
}


// ===== fwrite @ 0022a0a0 =====

/* WARNING: Control flow encountered bad instruction data */
/* WARNING: Unknown calling convention -- yet parameter storage is locked */

size_t fwrite(void *__ptr,size_t __size,size_t __n,FILE *__s)

{
                    /* WARNING: Bad instruction - Truncating control flow here */
  halt_baddata();
}


// ===== pthread_mutexattr_init @ 0022a0a4 =====

/* WARNING: Control flow encountered bad instruction data */
/* WARNING: Unknown calling convention -- yet parameter storage is locked */

int pthread_mutexattr_init(pthread_mutexattr_t *__attr)

{
                    /* WARNING: Bad instruction - Truncating control flow here */
  halt_baddata();
}


// ===== pthread_mutexattr_settype @ 0022a0a8 =====

/* WARNING: Control flow encountered bad instruction data */
/* WARNING: Unknown calling convention -- yet parameter storage is locked */

int pthread_mutexattr_settype(pthread_mutexattr_t *__attr,int __kind)

{
                    /* WARNING: Bad instruction - Truncating control flow here */
  halt_baddata();
}


// ===== pthread_mutex_init @ 0022a0ac =====

/* WARNING: Control flow encountered bad instruction data */
/* WARNING: Unknown calling convention -- yet parameter storage is locked */

int pthread_mutex_init(pthread_mutex_t *__mutex,pthread_mutexattr_t *__mutexattr)

{
                    /* WARNING: Bad instruction - Truncating control flow here */
  halt_baddata();
}


// ===== pthread_mutexattr_destroy @ 0022a0b0 =====

/* WARNING: Control flow encountered bad instruction data */
/* WARNING: Unknown calling convention -- yet parameter storage is locked */

int pthread_mutexattr_destroy(pthread_mutexattr_t *__attr)

{
                    /* WARNING: Bad instruction - Truncating control flow here */
  halt_baddata();
}


// ===== pthread_mutex_lock @ 0022a0b4 =====

/* WARNING: Control flow encountered bad instruction data */
/* WARNING: Unknown calling convention -- yet parameter storage is locked */

int pthread_mutex_lock(pthread_mutex_t *__mutex)

{
                    /* WARNING: Bad instruction - Truncating control flow here */
  halt_baddata();
}


// ===== pthread_mutex_unlock @ 0022a0b8 =====

/* WARNING: Control flow encountered bad instruction data */
/* WARNING: Unknown calling convention -- yet parameter storage is locked */

int pthread_mutex_unlock(pthread_mutex_t *__mutex)

{
                    /* WARNING: Bad instruction - Truncating control flow here */
  halt_baddata();
}


// ===== mprotect @ 0022a0bc =====

/* WARNING: Control flow encountered bad instruction data */
/* WARNING: Unknown calling convention -- yet parameter storage is locked */

int mprotect(void *__addr,size_t __len,int __prot)

{
                    /* WARNING: Bad instruction - Truncating control flow here */
  halt_baddata();
}


// ===== pthread_cond_wait @ 0022a0c0 =====

/* WARNING: Control flow encountered bad instruction data */
/* WARNING: Unknown calling convention -- yet parameter storage is locked */

int pthread_cond_wait(pthread_cond_t *__cond,pthread_mutex_t *__mutex)

{
                    /* WARNING: Bad instruction - Truncating control flow here */
  halt_baddata();
}


// ===== pthread_cond_broadcast @ 0022a0c4 =====

/* WARNING: Control flow encountered bad instruction data */
/* WARNING: Unknown calling convention -- yet parameter storage is locked */

int pthread_cond_broadcast(pthread_cond_t *__cond)

{
                    /* WARNING: Bad instruction - Truncating control flow here */
  halt_baddata();
}


// ===== strncpy @ 0022a0c8 =====

/* WARNING: Control flow encountered bad instruction data */
/* WARNING: Unknown calling convention -- yet parameter storage is locked */

char * strncpy(char *__dest,char *__src,size_t __n)

{
                    /* WARNING: Bad instruction - Truncating control flow here */
  halt_baddata();
}


// ===== pthread_mutex_destroy @ 0022a0cc =====

/* WARNING: Control flow encountered bad instruction data */
/* WARNING: Unknown calling convention -- yet parameter storage is locked */

int pthread_mutex_destroy(pthread_mutex_t *__mutex)

{
                    /* WARNING: Bad instruction - Truncating control flow here */
  halt_baddata();
}


// ===== pthread_setspecific @ 0022a0d0 =====

/* WARNING: Control flow encountered bad instruction data */
/* WARNING: Unknown calling convention -- yet parameter storage is locked */

int pthread_setspecific(pthread_key_t __key,void *__pointer)

{
                    /* WARNING: Bad instruction - Truncating control flow here */
  halt_baddata();
}


// ===== pthread_getspecific @ 0022a0d4 =====

/* WARNING: Control flow encountered bad instruction data */
/* WARNING: Unknown calling convention -- yet parameter storage is locked */

void * pthread_getspecific(pthread_key_t __key)

{
                    /* WARNING: Bad instruction - Truncating control flow here */
  halt_baddata();
}


// ===== pthread_key_create @ 0022a0d8 =====

/* WARNING: Control flow encountered bad instruction data */
/* WARNING: Unknown calling convention -- yet parameter storage is locked */

int pthread_key_create(pthread_key_t *__key,__destr_function *__destr_function)

{
                    /* WARNING: Bad instruction - Truncating control flow here */
  halt_baddata();
}


// ===== realloc @ 0022a0dc =====

/* WARNING: Control flow encountered bad instruction data */
/* WARNING: Unknown calling convention -- yet parameter storage is locked */

void * realloc(void *__ptr,size_t __size)

{
                    /* WARNING: Bad instruction - Truncating control flow here */
  halt_baddata();
}


// ===== pthread_key_delete @ 0022a0e0 =====

/* WARNING: Control flow encountered bad instruction data */
/* WARNING: Unknown calling convention -- yet parameter storage is locked */

int pthread_key_delete(pthread_key_t __key)

{
                    /* WARNING: Bad instruction - Truncating control flow here */
  halt_baddata();
}


// ===== __assert2 @ 0022a0e4 =====

/* WARNING: Control flow encountered bad instruction data */

void __assert2(void)

{
                    /* WARNING: Bad instruction - Truncating control flow here */
  halt_baddata();
}


// ===== dlclose @ 0022a0e8 =====

/* WARNING: Control flow encountered bad instruction data */

void dlclose(void)

{
                    /* WARNING: Bad instruction - Truncating control flow here */
  halt_baddata();
}


// ===== raise @ 0022a0f0 =====

/* WARNING: Control flow encountered bad instruction data */
/* WARNING: Unknown calling convention -- yet parameter storage is locked */

int raise(int __sig)

{
                    /* WARNING: Bad instruction - Truncating control flow here */
  halt_baddata();
}


// ===== __gnu_Unwind_Find_exidx @ 0022a0f4 =====

/* WARNING: Control flow encountered bad instruction data */

void __gnu_Unwind_Find_exidx(void)

{
                    /* WARNING: Bad instruction - Truncating control flow here */
  halt_baddata();
}



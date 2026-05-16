 #include <stdio.h>
void new_date(int date, int month, int year)
{
    printf("%d", date);
    switch (date)
    {
    case 1:case 21:case 31: printf("st ");
        break;
    case 2:case 22:printf("nd ");
        break;
    case 3:case 23:printf("rd ");
        break;
    default:
        printf("th ");
        break;
    }
    switch (month)
    {
    case 1: printf("January, ");
        break;
    case 2: printf("February, ");
        break;
    case 3: printf("March, ");
        break;
    case 4: printf("April, ");
        break;
    case 5: printf("May, ");
        break;
    case 6: printf("June, ");
        break;
    case 7: printf("July, ");
        break;
    case 8: printf("August, ");
        break;
    case 9: printf("September, ");
        break;
    case 10: printf("October, ");
        break;
    case 11: printf("November, ");
        break;
    case 12: printf("December, ");
        break;
    default:
        printf("Invalid Input ");
        break;
    }
    printf("%d", year);
}

int leap_year(int year)
{
    if ((year % 400 == 0) || ((year % 4 == 0) && (year % 100 != 0)))
    {
        return 1;
    }
    else
    {
        return 0;
    }
}

int days_in_month(int month, int year)
{
    int leapyear = leap_year(year);
    if (leapyear == 1 && month == 2){
         return 29; }
    else if (month == 2){
         return 28; }
    else if (month == 4|| month == 6|| month == 9|| month == 11){
         return 30;}
    else
    { return 31;  }
}

int main()
{
    int date, month, year,day;
    printf("Enter date:\n");
    scanf("%d", &date);
    printf("Enter month:\n");
    scanf("%d", &month); 
    printf("Enter year:\n");
    scanf("%d", &year);
    printf("Enter the number of days to add:\n");
    scanf("%d", &day);

    while (day > 0)
    {
        date++;
        if (date > days_in_month(month, year))
        {
            date = 1;
            month++;
        }
        if (month > 12)
        {
            month = 1;
            year++;
        }
        day--;
    }

    printf("New date is: ");
    new_date(date, month, year);

    return 0;
}

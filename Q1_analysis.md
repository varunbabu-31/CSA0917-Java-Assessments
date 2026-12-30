# Q1 – Problem Analysis and Object Identification

Entities: Patient (abstract), WalkInPatient, AppointmentPatient, EmergencyPatient, Doctor, Appointment, Bill.
Rules: Unique sequential daily token, no double-booked doctor slot, Priority 1=Emergency, 2=Senior (age>=60), 3=Appointment, 4=Walk-in.

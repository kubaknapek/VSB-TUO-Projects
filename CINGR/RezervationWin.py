import customtkinter as ctk
from PIL import Image
from tkcalendar import Calendar
from seznam import TIMESLOTS, CONF
from tkinter import messagebox


class formAttribute(ctk.CTkFrame):
    def __init__(self, master, label_text, placeholder, entry_width):
        super().__init__(master, fg_color="transparent")
        
  
        self.label = ctk.CTkLabel(self, text=label_text, font=ctk.CTkFont(size=12), text_color="white")
        self.label.pack(anchor="w")
        
     
        self.entry = ctk.CTkEntry(self, placeholder_text=placeholder, width=entry_width)
        self.entry.pack(pady=(0, 5), anchor="w")

    def get_value(self):
        """Vrátí text zadaný uživatelem"""
        return self.entry.get()

class reservation_window(ctk.CTkFrame):
    def __init__(self, master, db_file, on_success_callback, on_back_callback):
      
        super().__init__(master, fg_color="transparent")
        
        self.db_file = db_file
        self.on_success = on_success_callback
        self.on_back = on_back_callback
        self.selected_table_num = None 
        self.table_buttons = {}    
        
        
        self.header_container = ctk.CTkFrame(self, corner_radius=20, border_width=2, border_color="white", fg_color=("#2B2B2B", "#1A1A1A"))
        self.header_container.pack(pady=(10, 5))
        
        self.header = ctk.CTkLabel(self.header_container, text="Create reservation", font=ctk.CTkFont(size=32, weight="bold"), text_color="white")
        self.header.pack(padx=20, pady=10)

        self.main_container = ctk.CTkFrame(self, fg_color=("#2B2B2B", "#1A1A1A"), corner_radius=20, border_width=2, border_color="white")
        self.main_container.pack(pady=10, padx=40)

        self.creare_form(self.main_container)     
        self.create_calendar(self.main_container) 

      
        self.create_map()

    
        self.submit_btn = ctk.CTkButton(self, text=" RESERVATION", 
                                        fg_color="#28a745", hover_color="#218838",
                                        font=ctk.CTkFont(size=20, weight="bold"),
                                        height=50, width=400, command=self.handle_submit)
        self.submit_btn.pack(pady=15)
        self.on_back = on_back_callback
        self.back_btn = ctk.CTkButton(self, text="BACK", command=self.on_back)
        self.back_btn.place(relx=0.02, rely=0.98, anchor="sw")
    def creare_form(self, master):
        """Vytvoří pole pro jméno, email, telefon a výběr času"""
        self.form_container = ctk.CTkFrame(master, fg_color="transparent")
        self.form_container.pack(side="left", anchor="n", pady=20, padx=(40, 20))

      
        self.name_row = ctk.CTkFrame(self.form_container, fg_color="transparent")
        self.name_row.pack(anchor="w", padx=20, pady=(5, 5))
        
        self.name_field = formAttribute(self.name_row, "Name", "Albert", 155)
        self.name_field.pack(side="left", padx=(0, 10))
        
        self.surname_field = formAttribute(self.name_row, "Surname", "Scott", 155)
        self.surname_field.pack(side="left")

       
        self.email_field = formAttribute(self.form_container, "Email", "albert@vsb.cz", 320)
        self.email_field.pack(anchor="w", padx=20, pady=2)

        self.phone_field = formAttribute(self.form_container, "Phone", "+420...", 320)
        self.phone_field.pack(anchor="w", padx=20, pady=2)
        
      
        self.time_label = ctk.CTkLabel(self.form_container, text="Select Time Slot", font=ctk.CTkFont(size=12))
        self.time_label.pack(anchor="w", padx=20)
        
       
        self.time_picker = ctk.CTkOptionMenu(self.form_container, values=TIMESLOTS, width=320, command=self.refresh_map_event)
        self.time_picker.pack(anchor="w", padx=20, pady=(2, 10))

        self.slider_label = ctk.CTkLabel(self.form_container, text="Number of People: 2", font=ctk.CTkFont(size=12))
        self.slider_label.pack(anchor="w", padx=20)

        self.people_slider = ctk.CTkSlider(self.form_container, from_=1, to=30, number_of_steps=9, command=self.update_slider_label ,width=320)
        self.people_slider.set(2)
        self.people_slider.pack(anchor="w", padx=20, pady=(2, 10))


    def update_slider_label(self, value):
        self.slider_label.configure(text=f"Number of People: {int(value)}")  
    def create_calendar(self, master):
        """Vytvoří kalendář a propojí ho s aktualizací mapy"""
        self.cal_container = ctk.CTkFrame(master, fg_color="transparent")
        self.cal_container.pack(side="left", anchor="n", pady=20, padx=(20, 40))
        
        self.cal = Calendar(self.cal_container, selectmode='day', font="Arial 10")
        self.cal.pack(pady=5, padx=10)

        self.date_display = ctk.CTkLabel(self.cal_container, text="Selected Date: None")
        self.date_display.pack(pady=(5, 10))
        
     
        self.cal.bind("<<CalendarSelected>>", self.refresh_map_event)

    def refresh_map_event(self, event=None):
        """Pomocná funkce, která se volá při jakékoli změně času nebo data"""
        self.date_display.configure(text=f"Selected Date: {self.cal.get_date()}")
        self.refresh_map()

    def create_map(self):
        
        """Vykreslí plochu restaurace a stoly podle konfigurace v seznam.py"""
        self.map_container = ctk.CTkFrame(self, fg_color=("#2B2B2B", "#1A1A1A"), corner_radius=20, border_width=2, border_color="white", width=800, height=380)
        self.map_container.pack(pady=5, padx=40)
        self.map_container.pack_propagate(False)

      
        self.bar = ctk.CTkLabel(self.map_container, text="BAR", fg_color="#8B4513", text_color="white", width=70, height=250, font=ctk.CTkFont(size=24, weight="bold"), corner_radius=5)
        self.bar.place(x=20, y=60)
        self.label = ctk.CTkLabel(self.map_container, text="Select a Table: ", font=ctk.CTkFont(size=12), text_color="white")
        self.label.pack(pady=(10, 5),anchor="nw", padx=20)
        
        for num, x, y, w, h, rad in CONF:
            btn = ctk.CTkButton(self.map_container, text=num, width=w, height=h, corner_radius=rad, font=("Arial", 16, "bold"),
                                command=lambda n=num: self.select_table(n))
            btn.place(x=x, y=y-20 if y > 100 else y) 
            self.table_buttons[num] = btn
        
        self.refresh_map() 

    def refresh_map(self):
        """Přečte soubor s rezervacemi a obarví stoly (červená = obsazeno, zelená = volno)"""
        status = self.load_table_statuses()
        self.selected_table_num = None     
        
        for num, btn in self.table_buttons.items():
            is_occ = status.get(num, 0)
            color = "#FF0000" if is_occ == 1 else "#5A7D5A" 
            state = "disabled" if is_occ == 1 else "normal"  
            btn.configure(fg_color=color, state=state)

    def select_table(self, num):
        """Zpracuje kliknutí na volný stůl (obarví ho modře)"""
   
        for t_id, btn in self.table_buttons.items():
            if btn.cget("state") == "normal":
                btn.configure(fg_color="#5A7D5A")
        
        
        self.selected_table_num = num
        self.table_buttons[num].configure(fg_color="#1F6AA5")

    def load_table_statuses(self):
        """Prohledá txt soubor a zjistí, které stoly jsou pro daný den a čas zabrané"""
        occupancy = {str(i): 0 for i in range(1, 9)}
        d = self.cal.get_date()
        t = self.time_picker.get()
        try:
            with open(self.db_file, "r", encoding="utf-8") as f:
                for line in f:
                    p = line.strip().split(",")
                   
                    if len(p) >= 7 and p[5] == d and p[6] == t:
                        occupancy[p[7]] = 1 
        except FileNotFoundError: pass
        return occupancy

    def handle_submit(self):
        """Zkontroluje, zda je vybrán stůl a vyplněna pole, uloží data a přepne scénu"""
        
      
        error = False
        standard_border = ["#979da2", "#565b5e"]
        
        self.name_field.entry.configure(border_color=standard_border)
        self.surname_field.entry.configure(border_color=standard_border)
        self.email_field.entry.configure(border_color=standard_border)
        self.phone_field.entry.configure(border_color=standard_border)
        self.main_container.configure(border_color="white")
        self.map_container.configure(border_color="white")
        self.date_display.configure(text_color="white")
       

        if self.name_field.get_value().strip() == "":
            self.name_field.entry.configure(border_color="red")
            self.main_container.configure(border_color="red")
            error = True

        if self.surname_field.get_value().strip() == "":
            self.surname_field.entry.configure(border_color="red")
            self.main_container.configure(border_color="red")
            error = True

        if self.email_field.get_value().strip() == "":
            self.email_field.entry.configure(border_color="red")
            self.main_container.configure(border_color="red")
            error = True

        if self.phone_field.get_value().strip() == "":
            self.phone_field.entry.configure(border_color="red")
            self.main_container.configure(border_color="red")
            error = True

        if self.date_display.cget("text") == "Selected Date: None":
            self.date_display.configure(text_color="red")
            self.main_container.configure(border_color="red")
            error = True

        if self.selected_table_num is None:
            self.map_container.configure(border_color="red")
            error = True
        
        if error:
            print("Chyba v odesílání: Vyplňte všechna pole a vyberte stůl.")
            return 

   
        self.submit_reservation() 
        self.on_success()         

    def submit_reservation(self):
     
        data = [
            self.name_field.get_value(),
            self.surname_field.get_value(),
            self.email_field.get_value(),
            self.phone_field.get_value(),
            str(int(self.people_slider.get())),
            self.cal.get_date(),
            self.time_picker.get(),
            str(self.selected_table_num)
        ]
        with open(self.db_file, "a", encoding="utf-8") as f:
            f.write(",".join(data) + "\n")
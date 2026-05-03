import customtkinter as ctk

class info_window(ctk.CTkFrame):
    def __init__(self, master, go_to_reservation):
     
        super().__init__(master, fg_color="transparent")
        
        self.go_to_reservation = go_to_reservation 

      
        self.header_container = ctk.CTkFrame(self, corner_radius=20, border_width=2, 
                                             border_color="white", fg_color=("#2B2B2B", "#1A1A1A"))
        self.header_container.pack(pady=(20, 10), padx=40)
        
        self.header = ctk.CTkLabel(self.header_container, 
                                   text="Welcome to the KNA0060s PUB System", 
                                   font=ctk.CTkFont(size=32, weight="bold"), 
                                   text_color="white")
        self.header.pack(padx=40, pady=15)

    
        self.info_container = ctk.CTkFrame(self, fg_color=("#2B2B2B", "#1A1A1A"), 
                                           corner_radius=20, border_width=2, border_color="white")
        self.info_container.pack(pady=10, padx=40, fill="x") 

        info_text = ("This is a simple reservation system for our PUB. "
                     "You can create a reservation by filling out the form and selecting "
                     "a table on the map. After submitting, you will see a confirmation "
                     "screen with your reservation details. If you need to make changes, "
                     "you can go back to edit or cancel your reservation entirely.")
        
    
        self.info_label = ctk.CTkLabel(self.info_container, text=info_text, 
                                       font=ctk.CTkFont(size=20), 
                                       justify="center", 
                                       wraplength=800)   
        self.info_label.pack(padx=60, pady=40)

  
        self.continue_btn = ctk.CTkButton(self, text="CONTINUE TO RESERVATION", 
                                          fg_color="#28a745", hover_color="#218838",
                                          font=ctk.CTkFont(size=22, weight="bold"),
                                          height=60, width=500, 
                                          command=self.go_to_reservation)
        self.continue_btn.pack(pady=(30, 20))